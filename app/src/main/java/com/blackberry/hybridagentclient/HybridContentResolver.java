package com.blackberry.hybridagentclient;

import java.io.FileNotFoundException;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWrapper;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.blackberry.hybridagentclient.d */
/* JADX INFO: loaded from: classes.dex */
public class HybridContentResolver {

    /* JADX INFO: renamed from: a */
    private static final Uri f3029a = Uri.parse("content://hybridclientcontentprovide1");

    /* JADX INFO: renamed from: a */
    public static CrossProfileState m3729a(int i, Context context, int i2) {
        try {
            Bundle bundle = new Bundle(1);
            bundle.putInt("com.blackberry.hybridagent.callingApplication.uid", i2);
            return (CrossProfileState) context.getContentResolver().call(C0607b.m3708a(Uri.EMPTY, i, i2), "com.blackberry.HybridAgent.getCrossProfileState", Integer.toString(i), bundle).getSerializable("com.blackberry.HybridAgent.getCrossProfileState.result");
        } catch (IllegalArgumentException | IllegalStateException | NullPointerException e) {
            Log.e("HybridContentResolver", "getCrossProfileState error", e);
            return CrossProfileState.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Cursor m3728a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, Context context, int i) {
        return m3727a(uri, strArr, str, strArr2, str2, C0607b.m3707a(context), context, i);
    }

    /* JADX INFO: renamed from: a */
    public static Cursor m3727a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, int i, Context context, int i2) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(C0607b.m3708a(uri, i, i2), strArr, str, strArr2, str2);
            if (cursorQuery == null) {
                Log.e("HybridContentResolver", "Hybrid Agent returned a null cursor.");
                return null;
            }
            cursorQuery.getCount();
            Bundle bundle = new Bundle();
            bundle.putString("com.blackberry.HybridAgent.getInnerCursorKey", "com.blackberry.HybridAgent.getInnerCursorValue");
            Parcelable parcelable = cursorQuery.respond(bundle).getParcelable("cursor");
            Class<?> cls = Class.forName("android.database.BulkCursorDescriptor");
            Cursor cursor = (Cursor) Class.forName("android.database.BulkCursorToCursorAdaptor").newInstance();
            cursor.getClass().getMethod("initialize", cls).invoke(cursor, parcelable);
            return new a(cursor, cursorQuery);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalStateException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            Log.e("HybridContentResolver", "contentResolver.query() error: ", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3732a(ContentObserver contentObserver, Uri uri, boolean z, Context context, int i) {
        m3731a(contentObserver, uri, z, C0607b.m3707a(context), context, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m3731a(ContentObserver contentObserver, Uri uri, boolean z, int i, Context context, int i2) {
        try {
            Object objInvoke = contentObserver.getClass().getMethod("getContentObserver", new Class[0]).invoke(contentObserver, new Object[0]);
            Class<?> cls = Class.forName("android.database.IContentObserver");
            Bundle bundle = new Bundle(5);
            bundle.putBinder("com.blackberry.hybridagent.remoteContentObserver.iContentObserver", (IBinder) cls.cast(objInvoke));
            bundle.putString("com.blackberry.hybridagent.remoteContentObserver.uri", uri.toString());
            bundle.putBoolean("com.blackberry.hybridagent.remoteContentObserver.notifyForDecedents", z);
            bundle.putInt("com.blackberry.hybridagent.remoteContentObserver.uid", i);
            bundle.putInt("com.blackberry.hybridagent.callingApplication.uid", i2);
            context.getContentResolver().call(f3029a, "com.blackberry.hybridagent.remoteContentObserver.method", Integer.toString(i), bundle);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3730a(ContentObserver contentObserver, Context context, int i) {
        context.getContentResolver().unregisterContentObserver(contentObserver);
    }

    /* JADX INFO: renamed from: a */
    public static AssetFileDescriptor m3726a(Context context, Uri uri, String str, Bundle bundle, int i, int i2) throws FileNotFoundException {
        return context.getContentResolver().openTypedAssetFileDescriptor(C0607b.m3708a(uri, i, i2), str, bundle);
    }

    /* JADX INFO: renamed from: com.blackberry.hybridagentclient.d$a */
    private static class a extends CursorWrapper {

        /* JADX INFO: renamed from: a */
        private Cursor f3030a;

        public a(Cursor cursor, Cursor cursor2) {
            super(cursor);
            this.f3030a = cursor2;
        }

        @Override // android.database.CursorWrapper, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f3030a.close();
        }

        @Override // android.database.CursorWrapper, android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f3030a.registerContentObserver(contentObserver);
        }

        @Override // android.database.CursorWrapper, android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f3030a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.CursorWrapper, android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f3030a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.CursorWrapper, android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f3030a.unregisterDataSetObserver(dataSetObserver);
        }

        @Override // android.database.CursorWrapper, android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f3030a.setNotificationUri(contentResolver, uri);
        }
    }
}
