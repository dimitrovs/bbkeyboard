package com.blackberry.basl;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class BASLSharedPreferences {
    private static final long DEFAULT_HEADER_STATE = 0;
    private static final long DEFAULT_LAST_PROCESSED_ID = 0;
    private static final long DEFAULT_LAST_PROCESSED_TIMESTAMP = 0;
    private static final String LAST_PROCESSED_ID = "com.blackberry.basl.last_processed_id";
    private static final String LAST_PROCESSED_PROFILE = "com.blackberry.basl.last_processed_profile";
    private static final String LAST_PROCESSED_TIMESTAMP = "com.blackberry.basl.last_processed_timestamp";
    private static final String NOT_DOWNLOADED_ID_SET = "com.blackberry.basl.not_downloaded_ids";
    private static final String BASL_SHARED_PREFERENCE = BASLSharedPreferences.class.getPackage().getName() + "_preferences";
    private static final String DEFAULT_LAST_PROCESSED_PROFILE = HubMessage.Profile.PRIMARY.getStringValue();

    @VisibleForTesting
    static final Set<String> DEFAULT_UNPROCESSED_ID_SET = new HashSet();

    @VisibleForTesting
    static final HubMessageHeader DEFAULT_HEADER = new HubMessageHeader(0, HubMessage.Profile.PRIMARY, 0, 0);
    private static final Object HEADER_LOCK = new Object();
    private static final Object UNPROCESSED_IDS_LOCK = new Object();

    private BASLSharedPreferences() {
    }

    static void setLastProcessedHeader(Context context, HubMessageHeader hubMessageHeader) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(hubMessageHeader);
        synchronized (HEADER_LOCK) {
            SharedPreferences.Editor editorEdit = getSharedPreferences(context).edit();
            editorEdit.putLong(LAST_PROCESSED_TIMESTAMP, hubMessageHeader.getTimestamp());
            editorEdit.putLong(LAST_PROCESSED_ID, hubMessageHeader.getHubMessageID().getID());
            editorEdit.putString(LAST_PROCESSED_PROFILE, hubMessageHeader.getHubMessageID().getProfile().getStringValue());
            editorEdit.commit();
        }
    }

    static HubMessageHeader getLastProcessedHeader(Context context) {
        HubMessageHeader hubMessageHeader;
        Preconditions.checkNotNull(context);
        synchronized (HEADER_LOCK) {
            hubMessageHeader = new HubMessageHeader(new HubMessageID(getSharedPreferences(context).getLong(LAST_PROCESSED_ID, 0L), HubMessage.Profile.fromStringValue(getSharedPreferences(context).getString(LAST_PROCESSED_PROFILE, DEFAULT_LAST_PROCESSED_PROFILE))), getSharedPreferences(context).getLong(LAST_PROCESSED_TIMESTAMP, 0L), 0L);
        }
        return hubMessageHeader;
    }

    static Set<String> getNotDownloadedMessageIds(Context context) {
        Set<String> stringSet;
        Preconditions.checkNotNull(context);
        synchronized (UNPROCESSED_IDS_LOCK) {
            stringSet = getSharedPreferences(context).getStringSet(NOT_DOWNLOADED_ID_SET, DEFAULT_UNPROCESSED_ID_SET);
        }
        return stringSet;
    }

    static void setNotDownloadedMessageIds(Context context, Set<String> set) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(set);
        synchronized (UNPROCESSED_IDS_LOCK) {
            SharedPreferences.Editor editorEdit = getSharedPreferences(context).edit();
            if (set.isEmpty()) {
                editorEdit.remove(NOT_DOWNLOADED_ID_SET);
                editorEdit.commit();
                editorEdit.putStringSet(NOT_DOWNLOADED_ID_SET, DEFAULT_UNPROCESSED_ID_SET);
            } else {
                editorEdit.putStringSet(NOT_DOWNLOADED_ID_SET, set);
            }
            editorEdit.commit();
        }
    }

    private static SharedPreferences getSharedPreferences(Context context) {
        return context.getSharedPreferences(BASL_SHARED_PREFERENCE, 0);
    }
}
