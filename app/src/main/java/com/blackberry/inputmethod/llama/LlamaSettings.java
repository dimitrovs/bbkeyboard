package com.blackberry.inputmethod.llama;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.preference.EditTextPreference;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.text.format.Formatter;
import android.widget.Toast;
import com.blackberry.inputmethod.core.settings.SeekBarDialogPreference;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.keyboard.R;
import java.io.File;

/**
 * Not in the original app: the "Prediction engine" part of Settings, Prediction and correction.
 * Chooses between Nuance XT9 and the llama.cpp engine, downloads, shows and deletes the language
 * model the latter needs, and sets how readily it corrects a typed word.
 */
public final class LlamaSettings {
    private static final String KEY_MODEL = "pref_llama_model";

    private final PreferenceFragment mFragment;
    private final ListPreference mEngine;
    private final Preference mModel;
    private final EditTextPreference mUrl;
    private final SeekBarDialogPreference mCorrection;
    private final ListPreference mProcessor;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Runnable mUpdate = this::update;
    private final Runnable mPostUpdate = () -> this.mHandler.post(this.mUpdate);

    public LlamaSettings(PreferenceFragment fragment) {
        this.mFragment = fragment;
        this.mEngine = (ListPreference) fragment.findPreference(LlamaModel.PREF_ENGINE);
        this.mModel = fragment.findPreference(KEY_MODEL);
        this.mUrl = (EditTextPreference) fragment.findPreference(LlamaModel.PREF_MODEL_URL);
        if (this.mModel != null) {
            this.mModel.setOnPreferenceClickListener(preference -> {
                onModelClicked();
                return true;
            });
        }
        if (this.mUrl != null) {
            this.mUrl.setOnPreferenceChangeListener((preference, value) -> onUrlEntered(String.valueOf(value)));
        }
        this.mProcessor = (ListPreference) fragment.findPreference(LlamaEngine.PREF_PROCESSOR);
        if (this.mProcessor != null) {
            // Only what this device and this build of the app can try is offered.
            Activity activity = fragment.getActivity();
            String[] values = {LlamaEngine.PROCESSOR_CPU, LlamaEngine.PROCESSOR_GPU, LlamaEngine.PROCESSOR_NPU};
            int[] names = {R.string.llama_processor_cpu, R.string.llama_processor_gpu, R.string.llama_processor_npu};
            java.util.ArrayList<CharSequence> entries = new java.util.ArrayList<>();
            java.util.ArrayList<CharSequence> entryValues = new java.util.ArrayList<>();
            for (int i = 0; i < values.length; i++) {
                if (LlamaEngine.isProcessorSupported(activity, values[i])) {
                    entries.add(activity.getString(names[i]));
                    entryValues.add(values[i]);
                }
            }
            this.mProcessor.setEntries(entries.toArray(new CharSequence[0]));
            this.mProcessor.setEntryValues(entryValues.toArray(new CharSequence[0]));
            if (this.mProcessor.getEntry() == null) {
                this.mProcessor.setValue(LlamaEngine.PROCESSOR_CPU);
            }
            this.mProcessor.setOnPreferenceChangeListener((preference, value) -> {
                if (String.valueOf(value).equals(this.mProcessor.getValue())) {
                    LlamaEngine.getInstance().retryProcessor();
                }
                return true;
            });
        }
        this.mCorrection = (SeekBarDialogPreference) fragment.findPreference(LlamaEngine.PREF_CORRECTION_LEVEL);
        if (this.mCorrection != null) {
            this.mCorrection.setInterface(new SeekBarDialogPreference.ValueProxy() {
                @Override
                public String getValueText(int level) {
                    int text = level < LlamaEngine.DEFAULT_CORRECTION_LEVEL ? R.string.llama_correction_cautious
                            : level < LlamaEngine.MAX_CORRECTION_LEVEL ? R.string.llama_correction_balanced
                            : R.string.llama_correction_eager;
                    return fragment.getResources().getString(text, level);
                }

                @Override
                public void writeValue(int level, String key) {
                    prefs().edit().putInt(key, level).apply();
                }

                @Override
                public void writeDefaultValue(String key) {
                    prefs().edit().remove(key).apply();
                }

                @Override  // the current value
                public int mo4918b(String key) {
                    return LlamaEngine.getCorrectionLevel(prefs());
                }

                @Override  // the default value
                public int mo4920c(String key) {
                    return LlamaEngine.DEFAULT_CORRECTION_LEVEL;
                }

                @Override
                public void feedbackValue(int level) {
                }
            });
        }
    }

    public void onResume() {
        LlamaModelDownloader.getInstance().addListener(this.mUpdate);
        LlamaEngine.getInstance().setStatusListener(this.mPostUpdate);
        LlamaEngine.getInstance().onModelChanged();  // does nothing if all is as it should be
        update();
    }

    public void onPause() {
        LlamaModelDownloader.getInstance().removeListener(this.mUpdate);
        LlamaEngine.getInstance().setStatusListener(null);
    }

    public void onSharedPreferenceChanged(String key) {
        if (LlamaModel.PREF_ENGINE.equals(key) || LlamaModel.PREF_MODEL_URL.equals(key) || LlamaEngine.PREF_PROCESSOR.equals(key)) {
            update();
        }
    }

    /** For the swipe settings screen: its switches do nothing while the llama.cpp engine is chosen. */
    public static void disableSwipeSwitches(PreferenceFragment fragment, String... keys) {
        if (!LlamaModel.isLlamaSelected(fragment.getPreferenceManager().getSharedPreferences())) {
            return;
        }
        for (String key : keys) {
            Preference preference = fragment.findPreference(key);
            if (preference != null) {
                preference.setEnabled(false);
                preference.setSummary(R.string.llama_swipe_unavailable);
            }
        }
    }

    private SharedPreferences prefs() {
        return this.mFragment.getPreferenceManager().getSharedPreferences();
    }

    private String size(long bytes) {
        return Formatter.formatShortFileSize(this.mFragment.getActivity(), bytes);
    }

    private void update() {
        Activity activity = this.mFragment.getActivity();
        if (activity == null || this.mEngine == null || this.mModel == null || this.mUrl == null) {
            return;
        }
        LlamaEngine.Status status = LlamaEngine.getInstance().getStatus();
        boolean available = status != LlamaEngine.Status.UNAVAILABLE;
        boolean selected = LlamaModel.isLlamaSelected(prefs());
        LlamaModelDownloader downloader = LlamaModelDownloader.getInstance();

        this.mEngine.setEnabled(available);
        this.mEngine.setSummary(available ? this.mEngine.getEntry() : activity.getString(R.string.llama_unavailable));
        this.mModel.setEnabled(available && selected);
        this.mUrl.setEnabled(available && selected && !downloader.isRunning());
        if (this.mCorrection != null) {
            this.mCorrection.setEnabled(available && selected);
        }
        if (this.mProcessor != null) {
            boolean choice = this.mProcessor.getEntries().length > 1;
            boolean cpu = LlamaEngine.PROCESSOR_CPU.equals(this.mProcessor.getValue());
            String note = !choice ? activity.getString(R.string.llama_processor_no_choice)
                    : cpu ? activity.getString(R.string.llama_processor_summary)
                    : LlamaEngine.getInstance().hasProcessorFailed() ? activity.getString(R.string.llama_processor_failed)
                    : status == LlamaEngine.Status.READY && LlamaEngine.getInstance().getDevice().isEmpty() ? activity.getString(R.string.llama_processor_none)
                    : activity.getString(R.string.llama_processor_summary);
            this.mProcessor.setEnabled(available && selected && choice);
            this.mProcessor.setSummary(this.mProcessor.getEntry() + "\n" + note);
        }
        // "Predictions on the keys" is only offered while typing by swiping is off, which it is
        // with the llama.cpp engine.
        Preference onKeyPredictions = this.mFragment.findPreference("on_key_predictions");
        if (onKeyPredictions != null) {
            onKeyPredictions.setEnabled(!Settings.m5009d(prefs(), activity.getResources()));
        }
        String url = LlamaModel.getUrl(prefs());
        this.mUrl.setSummary(url);
        this.mUrl.setText(url);

        String summary;
        File model = LlamaModel.file(activity);
        if (downloader.getState() == LlamaModelDownloader.State.DOWNLOADING) {
            long done = downloader.getDone();
            long total = downloader.getTotal();
            summary = total > 0
                    ? activity.getString(R.string.llama_model_downloading, (int) (done * 100 / total), size(done), size(total))
                    : activity.getString(R.string.llama_model_downloading_unknown, size(done));
        } else if (downloader.getState() == LlamaModelDownloader.State.VERIFYING) {
            summary = activity.getString(R.string.llama_model_verifying);
        } else if (downloader.getState() == LlamaModelDownloader.State.FAILED) {
            summary = activity.getString(R.string.llama_model_failed, downloader.getError());
        } else if (model.isFile()) {
            String state;
            if (status == LlamaEngine.Status.READY) {
                String device = LlamaEngine.getInstance().getDevice();
                int ms = LlamaEngine.getInstance().getAverageListMs();
                state = (device.isEmpty() ? activity.getString(R.string.llama_status_ready) : activity.getString(R.string.llama_status_ready_gpu, device))
                        + (ms < 0 ? "" : " " + activity.getString(R.string.llama_status_speed, ms));
            } else if (status == LlamaEngine.Status.FAILED) {
                state = activity.getString(R.string.llama_status_failed, LlamaEngine.getInstance().getLoadError());
            } else if (status == LlamaEngine.Status.OFF) {
                state = activity.getString(R.string.llama_status_off);
            } else {
                state = activity.getString(R.string.llama_status_loading);
            }
            summary = activity.getString(R.string.llama_model_installed, LlamaModel.displayName(LlamaModel.installedSource(activity)), size(model.length()), state);
        } else if (LlamaModel.partSize(activity) > 0) {
            summary = activity.getString(R.string.llama_model_part, size(LlamaModel.partSize(activity)));
        } else {
            summary = activity.getString(R.string.llama_model_none);
        }
        this.mModel.setSummary(summary);
    }

    private boolean onUrlEntered(String value) {
        String url = value.trim();
        if (url.isEmpty()) {
            // Back to the default model.
            prefs().edit().remove(LlamaModel.PREF_MODEL_URL).apply();
            update();
            return false;
        }
        if (!LlamaModelDownloader.isAcceptableUrl(url)) {
            Toast.makeText(this.mFragment.getActivity(), R.string.llama_model_url_invalid, Toast.LENGTH_LONG).show();
            return false;
        }
        return true;
    }

    private void onModelClicked() {
        final Activity activity = this.mFragment.getActivity();
        if (activity == null) {
            return;
        }
        final LlamaModelDownloader downloader = LlamaModelDownloader.getInstance();
        final String url = LlamaModel.getUrl(prefs());
        AlertDialog.Builder dialog = new AlertDialog.Builder(activity).setTitle(R.string.llama_model_title);
        if (downloader.isRunning()) {
            dialog.setMessage(R.string.llama_stop_message)
                    .setPositiveButton(R.string.llama_stop, (d, which) -> downloader.cancel())
                    .setNegativeButton(R.string.llama_continue, null);
        } else if (LlamaModel.isInstalled(activity)) {
            String source = LlamaModel.installedSource(activity);
            dialog.setMessage(activity.getString(R.string.llama_installed_message, LlamaModel.displayName(source), size(LlamaModel.file(activity).length()), source))
                    .setPositiveButton(R.string.llama_close, null)
                    .setNegativeButton(R.string.llama_delete, (d, which) -> {
                        LlamaModel.delete(activity);
                        LlamaEngine.getInstance().onModelChanged();
                        update();
                    });
            if (!url.equals(source)) {
                dialog.setNeutralButton(R.string.llama_replace, (d, which) -> downloader.start(activity, url));
            }
        } else {
            String sizeNote = activity.getString(LlamaModel.DEFAULT_URL.equals(url) ? R.string.llama_download_size_default : R.string.llama_download_size_unknown);
            dialog.setMessage(activity.getString(R.string.llama_download_message, url, sizeNote))
                    .setPositiveButton(R.string.llama_download, (d, which) -> downloader.start(activity, url))
                    .setNegativeButton(android.R.string.cancel, null);
        }
        dialog.show();
    }
}
