package com.blackberry.nuanceshim;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.google.common.hash.Hashing;
import com.google.common.hash.HashingInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.blackberry.nuanceshim.a */
/* JADX INFO: loaded from: classes.dex */
public class C1134a {

    /* JADX INFO: renamed from: a */
    private Context f6750a;

    /* JADX INFO: renamed from: b */
    private C1136c f6751b;

    /* JADX INFO: renamed from: c */
    private C1135b f6752c;

    /* JADX INFO: renamed from: d */
    private double f6753d;

    /* JADX INFO: renamed from: e */
    private long f6754e;

    /* JADX INFO: renamed from: f */
    private DownloadManager f6755f;

    /* JADX INFO: renamed from: g */
    private a f6756g;

    /* JADX INFO: renamed from: com.blackberry.nuanceshim.a$c */
    public interface c {

        /* JADX INFO: renamed from: com.blackberry.nuanceshim.a$c$a */
        public enum a {
            SUCCESS,
            FAILED_SHA_VALIDATION,
            FAILED_INSTALLATION,
            FAILED_IO_EXCEPTION,
            FAILED_DOWNLOAD,
            FAILED_INSUFFICIENT_SPACE
        }

        /* JADX INFO: renamed from: a */
        void mo7736a(String str, a aVar);
    }

    /* JADX INFO: renamed from: com.blackberry.nuanceshim.a$b */
    private class b {

        /* JADX INFO: renamed from: a */
        public int f6759a;

        /* JADX INFO: renamed from: b */
        public int f6760b;

        /* JADX INFO: renamed from: c */
        public int f6761c;

        /* JADX INFO: renamed from: d */
        public String f6762d;

        private b() {
            this.f6759a = -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Set<String> m7959a(Context context) {
        String[] list;
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = new File(context.getNoBackupFilesDir().getPath() + File.separator + NuanceSDK.DYNAMIC_MODEL_ABSTRACT_DIR).listFiles();
        if (fileArrListFiles == null) {
            return hashSet;
        }
        for (File file : fileArrListFiles) {
            if (file.isDirectory() && (list = file.list(new FilenameFilter() { // from class: com.blackberry.nuanceshim.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    return str.endsWith(".ldb") || str.equals("version.txt");
                }
            })) != null && list.length >= 2) {
                hashSet.add(file.getName());
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public static void m7960a(Context context, String str) {
        Log.i("NuanceShim", "Removing unsupported locale " + str);
        File fileM7966b = m7966b(context, str);
        if (fileM7966b.exists()) {
            m7961a(fileM7966b);
        }
    }

    public C1134a(Context context, Locale locale, C1136c c1136c) {
        this(context, locale.getLanguage(), locale.getCountry(), c1136c);
    }

    public C1134a(Context context, String str, String str2, C1136c c1136c) {
        this.f6753d = -1.0d;
        this.f6754e = -1L;
        this.f6751b = c1136c;
        this.f6752c = c1136c.m7990a(str, str2);
        this.f6750a = context;
        C1135b c1135b = this.f6752c;
        if (c1135b == null || !c1135b.m7986a()) {
            return;
        }
        this.f6753d = this.f6752c.mVersion;
    }

    /* JADX INFO: renamed from: a */
    public String m7974a() {
        if (!m7978c()) {
            return null;
        }
        if (this.f6752c.mCountry == null) {
            return this.f6752c.mLanguage;
        }
        return this.f6752c.mLanguage + "_" + this.f6752c.mCountry;
    }

    /* JADX INFO: renamed from: b */
    public Locale m7977b() {
        if (!m7978c()) {
            return null;
        }
        if (this.f6752c.mCountry == null) {
            return new Locale(this.f6752c.mLanguage);
        }
        return new Locale(this.f6752c.mLanguage, this.f6752c.mCountry);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7975a(Locale locale) {
        C1135b c1135bM7990a = this.f6751b.m7990a(locale.getLanguage(), locale.getCountry());
        C1135b c1135b = this.f6752c;
        if (c1135bM7990a == c1135b) {
            return true;
        }
        return c1135bM7990a != null && c1135b != null && Objects.equals(c1135bM7990a.mLanguage, this.f6752c.mLanguage) && Objects.equals(c1135bM7990a.mCountry, this.f6752c.mCountry);
    }

    /* JADX INFO: renamed from: b */
    public static File m7966b(Context context, String str) {
        return new File(context.getNoBackupFilesDir().getPath() + File.separator + NuanceSDK.DYNAMIC_MODEL_ABSTRACT_DIR + File.separator + str);
    }

    /* JADX INFO: renamed from: j */
    private File m7971j() {
        return m7966b(this.f6750a, m7974a());
    }

    /* JADX INFO: renamed from: c */
    public boolean m7978c() {
        return this.f6752c != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m7979d() {
        return m7978c() && this.f6752c.m7986a();
    }

    /* JADX INFO: renamed from: e */
    public boolean m7980e() {
        if (!m7978c()) {
            return false;
        }
        if (this.f6753d > -1.0d || this.f6752c.m7986a()) {
            return true;
        }
        File fileM7971j = m7971j();
        if (fileM7971j.isDirectory()) {
            try {
                FileReader fileReader = new FileReader(fileM7971j + File.separator + "version.txt");
                Throwable th = null;
                try {
                    char[] cArr = new char[8];
                    int i = fileReader.read(cArr, 0, cArr.length);
                    while (i > 0) {
                        int i2 = i - 1;
                        if (Character.isDigit(cArr[i2])) {
                            break;
                        }
                        i = i2;
                    }
                    this.f6753d = Double.parseDouble(new String(cArr, 0, i));
                    fileReader.close();
                    return true;
                } catch (Throwable th2) {
                    if (0 != 0) {
                        try {
                            fileReader.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    } else {
                        fileReader.close();
                    }
                    throw th2;
                }
            } catch (IOException | IndexOutOfBoundsException | NumberFormatException e) {
                Log.w("NuanceShim", "Error reading version file for language " + m7974a(), e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public double m7981f() {
        if (this.f6753d < 0.0d) {
            m7980e();
        }
        return this.f6753d;
    }

    /* JADX INFO: renamed from: g */
    public boolean m7982g() {
        if (!m7978c() || m7980e()) {
            return m7978c() && this.f6752c.mVersion > this.f6753d;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m7961a(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                m7961a(file2);
            }
        }
        file.delete();
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m7983h() {
        if (m7980e() && !m7979d()) {
            Log.i("NuanceShim", "Removing locale " + m7974a());
            m7984i();
            File fileM7971j = m7971j();
            if (fileM7971j.exists()) {
                m7961a(fileM7971j);
            }
            return;
        }
        Log.w("NuanceShim", "Can't remove uninstalled or preinstalled locale " + m7974a());
    }

    /* JADX INFO: renamed from: k */
    private String m7972k() {
        return this.f6750a.getPackageName() + ":" + m7974a();
    }

    /* JADX INFO: renamed from: a */
    private void m7962a(InputStream inputStream, File file) throws IOException {
        ZipInputStream zipInputStream = null;
        try {
            file.mkdirs();
            byte[] bArr = new byte[NuanceSDK.MAX_CONTEXT_LENGTH];
            zipInputStream = new ZipInputStream(inputStream);
            ZipEntry nextEntry;
            while ((nextEntry = zipInputStream.getNextEntry()) != null) {
                File file2 = new File(file.getAbsolutePath(), nextEntry.getName());
                if (nextEntry.isDirectory()) {
                    Log.i("NuanceShim", nextEntry.getName() + " is a directory");
                    file2.mkdirs();
                } else {
                    if (!file2.getParentFile().exists()) {
                        Log.i("NuanceShim", file2.getParent() + " does not exist, creating");
                        file2.getParentFile().mkdirs();
                    }
                    Log.i("NuanceShim", "Copying " + nextEntry.getName() + " to " + file.getAbsolutePath());
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    for (int i = zipInputStream.read(bArr); i != -1; i = zipInputStream.read(bArr)) {
                        fileOutputStream.write(bArr, 0, i);
                    }
                    zipInputStream.closeEntry();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                }
            }
        } finally {
            if (zipInputStream != null) {
                zipInputStream.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m7964a(InputStream inputStream) {
        File fileM7971j = m7971j();
        try {
            m7962a(inputStream, fileM7971j);
            return true;
        } catch (IOException e) {
            Log.e("NuanceShim", "Failed to unpack archive at " + fileM7971j, e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m7976a(boolean z, boolean z2, c cVar) {
        if (!m7982g()) {
            Log.i("NuanceShim", "No update available for locale " + m7974a());
            return false;
        }
        if (this.f6752c.m7986a()) {
            Log.i("NuanceShim", "No action needed to update preinstalled locale " + m7974a());
            return false;
        }
        if (this.f6755f == null) {
            this.f6755f = (DownloadManager) this.f6750a.getSystemService("download");
        }
        this.f6756g = new a(cVar);
        this.f6750a.registerReceiver(this.f6756g, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        b bVarM7973l = m7973l();
        if (bVarM7973l != null) {
            Log.d("NuanceShim", "Found existing download record with status: " + bVarM7973l.f6760b + " reason: " + bVarM7973l.f6761c);
            if (bVarM7973l.f6760b != 16 && bVarM7973l.f6760b != 8) {
                Log.i("NuanceShim", "Download in progress for locale " + m7974a());
                this.f6754e = (long) bVarM7973l.f6759a;
                return true;
            }
            Log.w("NuanceShim", "Removing previously completed download " + bVarM7973l.f6759a);
            this.f6755f.remove((long) bVarM7973l.f6759a);
        }
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(this.f6751b.f6780a + File.separator + this.f6752c.mPath));
        request.setDescription(m7972k());
        int i = 2;
        request.setNotificationVisibility(2);
        request.setVisibleInDownloadsUi(false);
        if (!z2) {
            i = 0;
        }
        if (z) {
            i |= 1;
        }
        if (i == 0) {
            Log.w("NuanceShim", "No download networks allowed");
            return false;
        }
        request.setAllowedNetworkTypes(i);
        this.f6754e = this.f6755f.enqueue(request);
        Log.i("NuanceShim", "Download requested " + this.f6754e);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.blackberry.nuanceshim.a$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
    /* JADX INFO: renamed from: l */
    public b m7973l() {
        DownloadManager.Query query = new DownloadManager.Query();
        long j = this.f6754e;
        if (j != -1) {
            query.setFilterById(j);
        }
        try (Cursor cursorQuery = this.f6755f.query(query)) {
            int columnIndex = cursorQuery.getColumnIndex("description");
            int columnIndex2 = cursorQuery.getColumnIndex("_id");
            int columnIndex3 = cursorQuery.getColumnIndex("status");
            int columnIndex4 = cursorQuery.getColumnIndex("reason");
            int columnIndex5 = cursorQuery.getColumnIndex("local_uri");
            String strM7972k = m7972k();
            while (cursorQuery.moveToNext()) {
                if (cursorQuery.getString(columnIndex).equals(strM7972k)) {
                    b bVar = new b();
                    bVar.f6759a = cursorQuery.getInt(columnIndex2);
                    bVar.f6760b = cursorQuery.getInt(columnIndex3);
                    if (bVar.f6760b == 16 || bVar.f6760b == 4) {
                        bVar.f6761c = cursorQuery.getInt(columnIndex4);
                    }
                    if (bVar.f6760b == 8) {
                        bVar.f6762d = cursorQuery.getString(columnIndex5);
                    }
                    this.f6754e = bVar.f6759a;
                    return bVar;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public synchronized boolean m7984i() {
        b bVarM7973l;
        if (this.f6755f == null) {
            this.f6755f = (DownloadManager) this.f6750a.getSystemService("download");
        }
        bVarM7973l = m7973l();
        if (bVarM7973l != null) {
            this.f6755f.remove(bVarM7973l.f6759a);
            Log.i("NuanceShim", "Download cancelled " + bVarM7973l.f6759a);
        }
        this.f6754e = -1L;
        return bVarM7973l != null;
    }

    /* JADX INFO: renamed from: com.blackberry.nuanceshim.a$a */
    private class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        c f6757a;

        a(c cVar) {
            this.f6757a = cVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (C1134a.this) {
                long longExtra = intent.getLongExtra("extra_download_id", -1L);
                if (longExtra != C1134a.this.f6754e) {
                    return;
                }
                try {
                    C1134a.this.f6750a.unregisterReceiver(C1134a.this.f6756g);
                    Log.i("NuanceShim", "Download completed " + longExtra);
                    b bVarM7973l = C1134a.this.m7973l();
                    if (bVarM7973l == null || bVarM7973l.f6760b != 8) {
                        if (bVarM7973l == null || bVarM7973l.f6761c != 1006) {
                            if (bVarM7973l != null) {
                                Log.w("NuanceShim", "Download failed, status " + bVarM7973l.f6760b + ", reason " + bVarM7973l.f6761c);
                            } else {
                                Log.w("NuanceShim", "Download failed.  Download could not be found.");
                            }
                            this.f6757a.mo7736a(C1134a.this.m7974a(), c.a.FAILED_DOWNLOAD);
                        } else {
                            this.f6757a.mo7736a(C1134a.this.m7974a(), c.a.FAILED_INSUFFICIENT_SPACE);
                        }
                        C1134a.this.f6755f.remove(longExtra);
                        return;
                    }
                    c.a aVar = c.a.SUCCESS;
                    Uri downloadedFile = Uri.parse(bVarM7973l.f6762d);
                    try (InputStream installStream = C1134a.this.f6750a.getContentResolver().openInputStream(downloadedFile);
                         InputStream hashSource = C1134a.this.f6750a.getContentResolver().openInputStream(downloadedFile);
                         HashingInputStream hashingInputStream = new HashingInputStream(Hashing.sha256(), hashSource)) {
                        int iAvailable = hashingInputStream.available();
                        hashingInputStream.read(new byte[iAvailable], 0, iAvailable);
                        if (!hashingInputStream.hash().toString().equals(C1134a.this.f6752c.mSha265)) {
                            Log.w("NuanceShim", "SHA validation failed for language " + C1134a.this.m7974a());
                            aVar = c.a.FAILED_SHA_VALIDATION;
                        } else if (!C1134a.this.m7964a(installStream)) {
                            Log.w("NuanceShim", "Installation failed for language " + C1134a.this.m7974a());
                            aVar = c.a.FAILED_INSTALLATION;
                        }
                    } catch (IOException e) {
                        Log.w("NuanceShim", "IO Exception processing LDB download", e);
                        aVar = c.a.FAILED_IO_EXCEPTION;
                    } finally {
                        C1134a.this.f6755f.remove(longExtra);
                        this.f6757a.mo7736a(C1134a.this.m7974a(), aVar);
                    }
                } catch (IllegalArgumentException unused) {
                    Log.w("NuanceShim", "Extraneous DOWNLOAD_COMPLETE for request " + longExtra);
                }
            }
        }
    }
}
