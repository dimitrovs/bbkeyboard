package com.blackberry.inputmethod.contenttransfer;

import android.app.IntentService;
import android.content.Intent;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.p051b.C0624a;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ContentReceiverService extends IntentService {

    /* JADX INFO: renamed from: a */
    private static final String f3186a = "ContentReceiverService";

    /* JADX INFO: renamed from: b */
    private ResultReceiver f3187b;

    public ContentReceiverService() {
        super(f3186a);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        C0861ab.m5532c(f3186a, "Service started!");
        try {
            this.f3187b = (ResultReceiver) intent.getParcelableExtra("receiver");
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
            try {
                parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(intent.getData(), "r");
            } catch (FileNotFoundException e) {
                C0861ab.m5531b(f3186a, e, "File not found");
                this.f3187b.send(-1, Bundle.EMPTY);
            }
            this.f3187b.send(1, Bundle.EMPTY);
            Bundle bundleM3934a = m3934a(parcelFileDescriptorOpenFileDescriptor);
            if (bundleM3934a.equals(Bundle.EMPTY)) {
                this.f3187b.send(-1, Bundle.EMPTY);
            } else {
                this.f3187b.send(0, bundleM3934a);
            }
        } catch (Exception e2) {
            C0861ab.m5531b(f3186a, e2, "Can't retrieve result receiver, word substitution transfer failed.");
        }
    }

    /* JADX INFO: renamed from: a */
    private Bundle m3934a(ParcelFileDescriptor parcelFileDescriptor) {
        Bundle bundle = Bundle.EMPTY;
        if (parcelFileDescriptor != null) {
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                bundle = m3935a(new String(bArr, "UTF-8"));
            } catch (IOException e) {
                Log.i(f3186a, "IO exception: " + e.getMessage());
                this.f3187b.send(-1, Bundle.EMPTY);
            } finally {
                try {
                    fileInputStream.close();
                } catch (IOException e) {
                    Log.i(f3186a, "IO exception: " + e.getMessage());
                }
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    private Bundle m3935a(String str) {
        Bundle bundle = Bundle.EMPTY;
        if (TextUtils.isEmpty(str)) {
            return bundle;
        }
        C0624a c0624aM3831b = C0624a.m3831b();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("keyboardSubstitutions");
            int length = jSONArray.length();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                c0624aM3831b.m3855a(jSONArray2.getString(0), jSONArray2.getString(1), jSONArray2.getBoolean(2));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("word_substitutions_count", length);
            return bundle2;
        } catch (JSONException e) {
            Log.e(f3186a, "Failed to sync keyboard substitutions.", e);
            return Bundle.EMPTY;
        }
    }
}
