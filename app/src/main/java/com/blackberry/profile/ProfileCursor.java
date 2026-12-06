package com.blackberry.profile;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObservable;
import android.database.ContentObserver;
import android.database.CrossProcessCursorWrapper;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.blackberry.profile.c */
/* JADX INFO: loaded from: classes.dex */
public class ProfileCursor extends CrossProcessCursorWrapper {

    /* JADX INFO: renamed from: a */
    private final ContentObservable f6790a;

    /* JADX INFO: renamed from: b */
    private final ContentObserver f6791b;

    /* JADX INFO: renamed from: c */
    private final ContentObserver f6792c;

    /* JADX INFO: renamed from: d */
    private final Object f6793d;

    /* JADX INFO: renamed from: e */
    private Context f6794e;

    /* JADX INFO: renamed from: f */
    private C1144f f6795f;

    /* JADX INFO: renamed from: g */
    private C1144f[] f6796g;

    /* JADX INFO: renamed from: h */
    private Uri f6797h;

    public ProfileCursor(Context context, Cursor cursor, C1144f c1144f) {
        super(cursor);
        this.f6790a = new ContentObservable();
        this.f6791b = new a(this);
        this.f6792c = new a(this);
        this.f6793d = new Object();
        this.f6794e = null;
        this.f6795f = null;
        this.f6796g = null;
        this.f6797h = null;
        this.f6794e = context;
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(cursor);
        this.f6795f = c1144f;
        Preconditions.checkNotNull(c1144f);
        m7994a();
    }

    /* JADX INFO: renamed from: a */
    private void m7994a() {
        try {
            Uri notificationUri = getWrappedCursor().getNotificationUri();
            this.f6797h = notificationUri;
            if (notificationUri != null) {
                m7995a(this.f6797h);
            }
        } catch (NoSuchMethodError e) {
            Log.e("ProfileCursor", "Problem retrieving notification uri for cursor", e);
        }
        this.f6794e.getContentResolver().registerContentObserver(Uri.parse("content://com.blackberry.infrastructure.NOTIFY_CONTENT_CHANGED"), true, this.f6791b);
    }

    @Override // android.database.CursorWrapper, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        this.f6790a.unregisterAll();
        m7998b();
    }

    /* JADX INFO: renamed from: b */
    private void m7998b() {
        synchronized (this.f6793d) {
            if (this.f6796g != null) {
                for (C1144f c1144f : this.f6796g) {
                    C1142d.m8003a(this.f6794e, c1144f.f6833a, this.f6792c);
                }
            }
            this.f6794e.getContentResolver().unregisterContentObserver(this.f6791b);
            if (this.f6797h != null) {
                this.f6797h = null;
            }
        }
    }

    @Override // android.database.CursorWrapper, android.database.Cursor
    public void deactivate() {
        super.deactivate();
        m7998b();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        m7998b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m7997a(boolean z) {
        synchronized (this.f6793d) {
            this.f6790a.dispatchChange(z, this.f6797h);
        }
    }

    @Override // android.database.CursorWrapper, android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        super.registerContentObserver(contentObserver);
        this.f6790a.registerObserver(contentObserver);
    }

    @Override // android.database.CursorWrapper, android.database.Cursor
    public Bundle respond(Bundle bundle) {
        Bundle bundleRespond;
        boolean zContainsKey = bundle.containsKey("com.blackberry.extras.profile.id");
        if ((bundle.size() == 1 && zContainsKey && this.f6795f != null) || (bundleRespond = super.respond(bundle)) == Bundle.EMPTY) {
            bundleRespond = new Bundle();
        }
        if (zContainsKey && (this.f6795f != null || !bundleRespond.containsKey("com.blackberry.extras.profile.id"))) {
            C1144f c1144fM8001a = this.f6795f;
            if (c1144fM8001a == null) {
                c1144fM8001a = C1142d.m8001a(this.f6794e);
            }
            bundleRespond.putLong("com.blackberry.extras.profile.id", c1144fM8001a.f6833a);
        }
        return bundleRespond;
    }

    @Override // android.database.CursorWrapper, android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        super.setNotificationUri(contentResolver, uri);
        try {
            m7995a(uri);
        } catch (NoSuchMethodError e) {
            Log.e("ProfileCursor", "Problem updating the notification uri", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7995a(Uri uri) {
        synchronized (this.f6793d) {
            if (this.f6796g != null && (uri == null || this.f6797h != uri)) {
                m7998b();
            }
            if (this.f6795f == null) {
                this.f6796g = C1142d.m8017c(this.f6794e);
            } else {
                this.f6796g = new C1144f[]{this.f6795f};
            }
            this.f6797h = uri;
            if (uri != null) {
                for (C1144f c1144f : this.f6796g) {
                    C1142d.m8004a(this.f6794e, c1144f.f6833a, uri, true, this.f6792c);
                }
            }
        }
    }

    @Override // android.database.CursorWrapper, android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        super.unregisterContentObserver(contentObserver);
        this.f6790a.unregisterObserver(contentObserver);
    }

    /* JADX INFO: renamed from: com.blackberry.profile.c$a */
    private static class a extends ContentObserver {

        /* JADX INFO: renamed from: a */
        private final WeakReference<ProfileCursor> f6798a;

        public a(ProfileCursor profileCursor) {
            super(null);
            this.f6798a = new WeakReference<>(profileCursor);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            ProfileCursor profileCursor = this.f6798a.get();
            if (profileCursor != null) {
                profileCursor.m7997a(false);
            }
        }
    }
}
