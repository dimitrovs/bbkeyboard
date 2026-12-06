package com.blackberry.inputmethod.keyboard;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InlineSuggestion;
import android.view.inputmethod.InlineSuggestionsRequest;
import android.view.inputmethod.InlineSuggestionsResponse;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.inline.InlinePresentationSpec;
import androidx.autofill.inline.UiVersions;
import androidx.autofill.inline.common.ImageViewStyle;
import androidx.autofill.inline.common.TextViewStyle;
import androidx.autofill.inline.common.ViewStyle;
import androidx.autofill.inline.v1.InlineSuggestionUi;
import com.blackberry.keyboard.R;
import java.util.Collections;
import java.util.List;

/**
 * Not in the original app: the bar above the keys that shows inline autofill suggestions, i.e. the
 * entries offered by the autofill service the user chose in the system settings (a password manager
 * such as KeePassDX). Android 11 and later only. It takes the place of the bar the original app had
 * for BlackBerry Password Keeper.
 *
 * The keyboard never sees what a suggestion contains: the system draws each chip in a view of its
 * own and fills the fields itself when one is tapped.
 */
@TargetApi(30)
public final class InlineAutofillBar {
    private static final String TAG = "InlineAutofillBar";
    private static final int MAX_SUGGESTIONS = 6;
    private static final int CHIP_HEIGHT_DP = 36;
    private static final int CHIP_MIN_WIDTH_DP = 48;
    private static final int CHIP_MAX_WIDTH_DP = 260;
    private static final int CHIP_SPACING_DP = 6;

    private final Context mContext;
    private final View mBar;
    private final LinearLayout mChips;
    // Chips are inflated asynchronously; a chip that arrives after a newer response is dropped.
    private int mGeneration;

    public InlineAutofillBar(Context context, View inputView) {
        this.mContext = context;
        this.mBar = inputView.findViewById(R.id.autofill_bar_view);
        this.mChips = (LinearLayout) inputView.findViewById(R.id.autofill_bar_chips);
    }

    private static int dp(Context context, int value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }

    /** Describes to the system how the chips should look; called when a field can be autofilled. */
    public static InlineSuggestionsRequest createRequest(Context context) {
        ViewStyle chipStyle = new ViewStyle.Builder()
                .setBackground(Icon.createWithResource(context, R.drawable.inline_autofill_chip_background))
                .setPadding(dp(context, 12), 0, dp(context, 12), 0)
                .build();
        InlineSuggestionUi.Style style = InlineSuggestionUi.newStyleBuilder()
                .setChipStyle(chipStyle)
                .setSingleIconChipStyle(chipStyle)
                .setStartIconStyle(new ImageViewStyle.Builder().setLayoutMargin(0, 0, dp(context, 6), 0).build())
                .setTitleStyle(new TextViewStyle.Builder().setTextColor(0xffffffff).setTextSize(14.0f).build())
                .setSubtitleStyle(new TextViewStyle.Builder().setLayoutMargin(dp(context, 6), 0, 0, 0).setTextColor(0xb3ffffff).setTextSize(12.0f).build())
                .setEndIconStyle(new ImageViewStyle.Builder().setLayoutMargin(dp(context, 6), 0, 0, 0).build())
                .build();
        Bundle styles = UiVersions.newStylesBuilder().addStyle(style).build();
        int height = dp(context, CHIP_HEIGHT_DP);
        InlinePresentationSpec spec = new InlinePresentationSpec.Builder(
                new Size(dp(context, CHIP_MIN_WIDTH_DP), height), new Size(dp(context, CHIP_MAX_WIDTH_DP), height))
                .setStyle(styles)
                .build();
        // One spec is enough: the system reuses the last one for every further suggestion.
        return new InlineSuggestionsRequest.Builder(Collections.singletonList(spec))
                .setMaxSuggestionCount(MAX_SUGGESTIONS)
                .build();
    }

    /** Shows the suggestions of a response, or hides the bar when it has none. */
    public boolean show(InlineSuggestionsResponse response) {
        if (this.mBar == null || this.mChips == null) {
            return false;
        }
        List<InlineSuggestion> suggestions = response.getInlineSuggestions();
        final int generation = ++this.mGeneration;
        this.mChips.removeAllViews();
        if (suggestions.isEmpty()) {
            this.mBar.setVisibility(View.GONE);
            return true;
        }
        this.mBar.setVisibility(View.VISIBLE);
        this.mBar.scrollTo(0, 0);
        Size size = new Size(ViewGroup.LayoutParams.WRAP_CONTENT, dp(this.mContext, CHIP_HEIGHT_DP));
        final int spacing = dp(this.mContext, CHIP_SPACING_DP);
        for (InlineSuggestion suggestion : suggestions) {
            // Chips are drawn asynchronously and may arrive in any order, so each gets its place
            // in the row first.
            final FrameLayout slot = new FrameLayout(this.mContext);
            this.mChips.addView(slot, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            try {
                suggestion.inflate(this.mContext, size, this.mContext.getMainExecutor(), view -> {
                    if (view == null || generation != this.mGeneration) {
                        return;
                    }
                    // The view arrives with the size the system measured for the chip; keep it.
                    ViewGroup.LayoutParams measured = view.getLayoutParams();
                    FrameLayout.LayoutParams params = measured != null
                            ? new FrameLayout.LayoutParams(measured.width, measured.height)
                            : new FrameLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    params.setMarginEnd(spacing);
                    slot.addView(view, params);
                });
            } catch (RuntimeException e) {
                Log.w(TAG, "Could not show an inline suggestion", e);
            }
        }
        return true;
    }

    /** Removes the chips and hides the bar, e.g. when the keyboard is hidden. */
    public void clear() {
        if (this.mBar == null || this.mChips == null) {
            return;
        }
        this.mGeneration++;
        this.mChips.removeAllViews();
        this.mBar.setVisibility(View.GONE);
    }

    /** Height the bar currently takes above the keys, in pixels. */
    public int getVisibleHeight() {
        return (this.mBar != null && this.mBar.getVisibility() == View.VISIBLE) ? this.mBar.getHeight() : 0;
    }
}
