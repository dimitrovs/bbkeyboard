package com.blackberry.basl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.blackberry.profile.C1142d;
import com.blackberry.profile.C1144f;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class HubContentFetcher {
    private static final String HEADER_ID_SELECTION = "_id = ";
    protected static final String HEADER_SELECTION = "(state & 16) = 16 AND timestamp > ";
    private static final String MESSAGE_BODY_SELECTION = "message_id = ";
    private static final String SQL_GET_LAST_ROW = "_id DESC LIMIT 1";
    private static final String SQL_LIMIT_HEADER_ROWS = "_id ASC LIMIT ";
    private static final String TAG = "HubContentFetcher";
    private static final String[] HEADER_PROJECTION = {"_id", MessageContract.MessageColumns.TIMESTAMP, MessageContract.MessageColumns.STATE};
    private static final String[] MESSAGE_BODY_PROJECTION = {MessageContract.MessageBodyColumns.MESSAGE_ID, MessageContract.MessageBodyColumns.MESSAGE_BODY_URI, MessageContract.MessageBodyColumns.TYPE};

    private static boolean isPlainText(int i) {
        return i == 1;
    }

    private HubContentFetcher() {
    }

    protected static List<HubMessage> fetchContentForHeaders(Context context, List<HubMessageHeader> list, int i) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(list);
        ArrayList arrayList = new ArrayList();
        Iterator<HubMessageHeader> it = list.iterator();
        while (it.hasNext()) {
            HubMessage hubMessageFetchContentForHeader = fetchContentForHeader(context, it.next(), i);
            if (hubMessageFetchContentForHeader != null) {
                arrayList.add(hubMessageFetchContentForHeader);
            }
        }
        return arrayList;
    }

    protected static HubMessage fetchContentForHeader(Context context, HubMessageHeader hubMessageHeader, int i) {
        byte[] contentFromUri;
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(hubMessageHeader);
        Cursor messageCursorWithId = getMessageCursorWithId(context, hubMessageHeader.getHubMessageID());
        HubMessage hubMessage = null;
        try {
            if (messageCursorWithId != null) {
                if (messageCursorWithId.getCount() == 1) {
                    messageCursorWithId.moveToFirst();
                    if (messageCursorWithId.getLong(0) == hubMessageHeader.getHubMessageID().getID()) {
                        String string = messageCursorWithId.getString(1);
                        if (string != null) {
                            if (Uri.parse(string) != null) {
                                try {
                                    contentFromUri = FileUtils.readContentFromUri(context, Uri.parse(string));
                                } catch (IOException e) {
                                    LogUtil.m3605w(TAG, "Failed to read InputStream from Hub: " + e.getMessage());
                                    contentFromUri = null;
                                }
                                if (contentFromUri != null) {
                                    if (contentFromUri.length <= i) {
                                        hubMessage = new HubMessage(hubMessageHeader, contentFromUri, isPlainText(messageCursorWithId.getInt(2)));
                                    } else {
                                        LogUtil.m3605w(TAG, "Discarding message " + hubMessageHeader + ": content too big");
                                    }
                                } else {
                                    LogUtil.m3605w(TAG, "Discarding message " + hubMessageHeader + ": content null");
                                }
                            } else {
                                LogUtil.m3605w(TAG, "Discarding message " + hubMessageHeader + ": parsed uri is null");
                            }
                        } else {
                            LogUtil.m3605w(TAG, "Discarding message " + hubMessageHeader + ": could not find content uri");
                        }
                    }
                } else {
                    LogUtil.m3605w(TAG, "More than one message content returned for the given id");
                }
            } else {
                LogUtil.m3605w(TAG, "No message was found for the given id");
            }
        } finally {
            if (messageCursorWithId != null) {
                messageCursorWithId.close();
            }
        }
        return hubMessage;
    }

    protected static List<HubMessageHeader> fetchHeadersFromDate(Context context, long j, int i) {
        ArrayList arrayList = new ArrayList();
        C1144f[] accessibleProfiles = getAccessibleProfiles(context);
        int length = accessibleProfiles.length;
        int i2 = 0;
        int i3 = 0;
        while (i3 < length) {
            C1144f c1144f = accessibleProfiles[i3];
            Cursor messageHeaderCursorFromDate = getMessageHeaderCursorFromDate(context, c1144f, j, i);
            if (messageHeaderCursorFromDate != null) {
                try {
                    try {
                        HubMessage.Profile profile = C1142d.m8016c(context, c1144f) ? HubMessage.Profile.MANAGED : HubMessage.Profile.PRIMARY;
                        while (messageHeaderCursorFromDate.moveToNext()) {
                            arrayList.add(new HubMessageHeader(messageHeaderCursorFromDate.getLong(i2), profile, messageHeaderCursorFromDate.getLong(1), messageHeaderCursorFromDate.getLong(2)));
                            i2 = 0;
                        }
                    } catch (Exception e) {
                        LogUtil.m3603e(TAG, e.getMessage());
                    }
                    messageHeaderCursorFromDate.close();
                } catch (Throwable th) {
                    messageHeaderCursorFromDate.close();
                    throw th;
                }
            }
            i3++;
            i2 = 0;
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.blackberry.basl.HubContentFetcher.1
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                return Long.compare(((HubMessageHeader) obj).getTimestamp(), ((HubMessageHeader) obj2).getTimestamp());
            }
        });
        return arrayList.size() > i ? arrayList.subList(0, i) : arrayList;
    }

    protected static boolean hasMoreRecentMessage(Context context, long j) {
        Cursor[] cursorArrQueryProfileManager = queryProfileManager(context, MessageContract.Message.CONTENT_URI, HEADER_PROJECTION, HEADER_SELECTION + j, null, SQL_GET_LAST_ROW);
        boolean z = false;
        if (cursorArrQueryProfileManager != null) {
            for (Cursor cursor : cursorArrQueryProfileManager) {
                if (cursor != null) {
                    try {
                        try {
                            if (cursor.getCount() == 1) {
                                cursor.close();
                                z = true;
                                break;
                            }
                        } catch (Exception e) {
                            LogUtil.m3603e(TAG, e.getMessage());
                        }
                        cursor.close();
                    } catch (Throwable th) {
                        cursor.close();
                        throw th;
                    }
                }
            }
        }
        if (z) {
            LogUtil.m3602d(TAG, "One or more messages available from the Hub");
        } else {
            LogUtil.m3602d(TAG, "No new message available from the Hub");
        }
        return z;
    }

    protected static HubMessageHeader getHeaderForId(Context context, HubMessageID hubMessageID) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(hubMessageID);
        Preconditions.checkArgument(hubMessageID.getID() >= 0);
        HubMessageHeader hubMessageHeader = null;
        Cursor headerCursorWithId = getHeaderCursorWithId(context, hubMessageID);
        if (headerCursorWithId != null) {
            try {
                if (headerCursorWithId.getCount() == 1) {
                    headerCursorWithId.moveToFirst();
                    hubMessageHeader = new HubMessageHeader(headerCursorWithId.getLong(0), hubMessageID.getProfile(), headerCursorWithId.getLong(1), headerCursorWithId.getLong(2));
                } else {
                    LogUtil.m3602d(TAG, "Could not find header with given ID - it may have been deleted or an error occurred");
                }
            } finally {
                if (headerCursorWithId != null) {
                    headerCursorWithId.close();
                }
            }
        }
        return hubMessageHeader;
    }

    private static Cursor getMessageHeaderCursorFromDate(Context context, C1144f c1144f, long j, int i) {
        return queryProfileManager(context, c1144f, MessageContract.Message.CONTENT_URI, HEADER_PROJECTION, HEADER_SELECTION + j, null, SQL_LIMIT_HEADER_ROWS + i);
    }

    private static Cursor getHeaderCursorWithId(Context context, HubMessageID hubMessageID) {
        return queryProfileManager(context, getProfileValueFromMessage(context, hubMessageID), MessageContract.Message.CONTENT_URI, HEADER_PROJECTION, HEADER_ID_SELECTION + hubMessageID.getID(), null, null);
    }

    private static Cursor getMessageCursorWithId(Context context, HubMessageID hubMessageID) {
        return queryProfileManager(context, getProfileValueFromMessage(context, hubMessageID), MessageContract.MessageBody.CONTENT_URI, MESSAGE_BODY_PROJECTION, MESSAGE_BODY_SELECTION + hubMessageID.getID(), null, null);
    }

    private static C1144f[] getAccessibleProfiles(Context context) {
        return C1142d.m8017c(context);
    }

    private static C1144f getProfileValueFromMessage(Context context, HubMessageID hubMessageID) {
        if (hubMessageID.getProfile() == HubMessage.Profile.PRIMARY) {
            return C1142d.m8020e(context);
        }
        if (hubMessageID.getProfile() == HubMessage.Profile.MANAGED) {
            for (C1144f c1144f : C1142d.m8015b(context)) {
                if (C1142d.m8016c(context, c1144f)) {
                    return c1144f;
                }
            }
        }
        return null;
    }

    private static Cursor[] queryProfileManager(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            return C1142d.m8010a(context, uri, strArr, str, strArr2, str2);
        } catch (IllegalArgumentException e) {
            LogUtil.m3603e(TAG, e.getMessage());
            return null;
        } catch (NullPointerException e2) {
            LogUtil.m3603e(TAG, e2.getMessage());
            return null;
        } catch (SecurityException e3) {
            LogUtil.m3603e(TAG, e3.getMessage());
            return null;
        } catch (RuntimeException e4) {
            LogUtil.m3603e(TAG, e4.getMessage());
            return null;
        }
    }

    private static Cursor queryProfileManager(Context context, C1144f c1144f, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            return C1142d.m8000a(context, c1144f, uri, strArr, str, strArr2, str2);
        } catch (IllegalArgumentException e) {
            LogUtil.m3603e(TAG, e.getMessage());
            return null;
        } catch (NullPointerException e2) {
            LogUtil.m3603e(TAG, e2.getMessage());
            return null;
        } catch (SecurityException e3) {
            LogUtil.m3603e(TAG, e3.getMessage());
            return null;
        } catch (RuntimeException e4) {
            LogUtil.m3603e(TAG, e4.getMessage());
            return null;
        }
    }
}
