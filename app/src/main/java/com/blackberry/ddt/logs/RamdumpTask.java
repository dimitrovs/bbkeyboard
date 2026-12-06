package com.blackberry.ddt.logs;

import android.os.FileUtils;
import android.os.Process;
import com.blackberry.ddt.config.ConfigConstants;
import com.blackberry.util.C1146b;
import com.blackberry.util.C1147c;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.DigestInputStream;
import java.security.InvalidParameterException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class RamdumpTask extends Capturer<ArrayList<String>> {

    /* JADX INFO: renamed from: a */
    private static final String f2947a = "com.blackberry.ddt.logs.RamdumpTask";

    /* JADX INFO: renamed from: b */
    private String f2948b;

    /* JADX INFO: renamed from: c */
    private String f2949c;

    /* JADX INFO: renamed from: d */
    private ArrayList<String> f2950d;

    public RamdumpTask(String str) {
        super(str);
        this.f2948b = "sys_fullramdump";
        this.f2949c = "tar";
        this.f2950d = new ArrayList<>();
    }

    @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
    public void run() {
        C1146b.m8050a(f2947a, "run task for " + this.schema);
        InputStream inputStream = null;
        FileOutputStream fileOutputStream = null;
        try {
            if (this.args == null) {
                throw new InvalidParameterException("Invalid ramdump file argument");
            }
            File file = new File(this.args);
            if (!file.exists() || !file.isFile()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Ramdump ");
                sb.append(file.exists() ? "is not a file" : "does not exist");
                sb.append(": ");
                sb.append(file.getAbsolutePath());
                throw new IOException(sb.toString());
            }
            if (!(this.additionalInfo instanceof String)) {
                throw new InvalidParameterException("Invalid parentGeid");
            }
            String str = (String) this.additionalInfo;
            if (str.isEmpty()) {
                throw new InvalidParameterException("Empty parentGeid");
            }
            String strM8058a = C1147c.m8058a(this.userDefinedFileName, file.getName());
            int iLastIndexOf = strM8058a.lastIndexOf(46);
            if (iLastIndexOf > 0 && strM8058a.length() > 2 && iLastIndexOf < strM8058a.length() - 1) {
                this.f2948b = strM8058a.substring(0, iLastIndexOf);
                this.f2949c = strM8058a.substring(iLastIndexOf + 1);
            } else {
                C1146b.m8052b(f2947a, "Invalid file name: " + strM8058a);
            }
            long length = file.length();
            if (length <= 104857600) {
                C1146b.m8056d(f2947a, "Ramdump size: " + length + " but chunk requested: 104857600");
                this.f2950d.add(file.getAbsolutePath());
                setResult(this.f2950d);
                return;
            }
            int chunkCount = m3646a(length, 104857600L);
            if (chunkCount > 50) {
                throw new IOException("Too many chunks requested: " + chunkCount + " Max: 50");
            }
            File file2 = new File(ConfigConstants.DEFAULT_RAMDUMP_FOLDER + str);
            if (!file2.mkdir()) {
                throw new IOException("Ramdump dir already exists?: " + file2.getAbsolutePath());
            }
            if (m3647a(file2, 488, "shell") != 0) {
                C1146b.m8052b(f2947a, "Ramdump dir could not be made to have shell group access: " + file2.getAbsolutePath());
            }
            MessageDigest messageDigest;
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException e) {
                C1146b.m8052b(f2947a, e.toString());
                messageDigest = null;
            }
            inputStream = m3648a(new FileInputStream(file), messageDigest);
            byte[] bArr = new byte[8192];
            long writtenInChunk = 0;
            int chunkIndex = 0;
            int read;
            while ((read = inputStream.read(bArr)) >= 0) {
                if (fileOutputStream == null) {
                    fileOutputStream = new FileOutputStream(m3649a(chunkIndex, chunkCount, file2));
                    chunkIndex++;
                }
                long total = writtenInChunk + read;
                if (total >= 104857600) {
                    int head = (int) (104857600 - writtenInChunk);
                    fileOutputStream.write(bArr, 0, head);
                    int tail = read - head;
                    m3651a(fileOutputStream);
                    fileOutputStream = null;
                    if (tail != 0) {
                        fileOutputStream = new FileOutputStream(m3649a(chunkIndex, chunkCount, file2));
                        chunkIndex++;
                        fileOutputStream.write(bArr, head, tail);
                    }
                    writtenInChunk = tail;
                } else {
                    fileOutputStream.write(bArr, 0, read);
                    writtenInChunk = total;
                }
            }
            this.f2950d.add(m3650a(file2, messageDigest.digest()));
            C1146b.m8050a(f2947a, "Ramdump chunking complete - total chunks: " + chunkIndex);
            setResult(this.f2950d);
        } catch (Exception e) {
            C1146b.m8053b(f2947a, "Ramdump task failed: ", e);
            setResult(null);
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    C1146b.m8052b(f2947a, e.getMessage());
                }
            }
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e) {
                    C1146b.m8052b(f2947a, e.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static synchronized InputStream m3648a(FileInputStream fileInputStream, MessageDigest messageDigest) {
        DigestInputStream digestInputStream = null;
        if (fileInputStream == null) {
            return null;
        }
        try {
            digestInputStream = new DigestInputStream(fileInputStream, messageDigest);
        } catch (Exception e) {
            C1146b.m8052b(f2947a, e.toString());
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    C1146b.m8052b(f2947a, e2.toString());
                }
            }
        }
        return digestInputStream;
    }

    /* JADX INFO: renamed from: a */
    private static String m3650a(File file, byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        if (!file.exists() || !file.isDirectory()) {
            throw new IOException("getChecksumFile: Invalid directory: " + file.getAbsolutePath());
        }
        File file2 = new File(file.getAbsolutePath() + File.separatorChar + "checksum");
        BufferedOutputStream bufferedOutputStream = null;
        try {
            if (!file2.exists() && !file2.createNewFile()) {
                throw new IOException("Checksum file already exists: " + file2.getAbsolutePath());
            }
            if (m3647a(file2, 416, "shell") != 0) {
                C1146b.m8052b(f2947a, "Ramdump checksum file could not be made to have shell group access");
            }
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
            bufferedOutputStream.write(bArr);
        } finally {
            if (bufferedOutputStream != null) {
                try {
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                } catch (IOException e) {
                    C1146b.m8052b(f2947a, e.toString());
                }
            }
        }
        C1146b.m8050a(f2947a, "Checksum file created: " + file2.getAbsolutePath());
        return file2.getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    private synchronized String m3649a(int i, int i2, File file) throws IOException {
        if (i > 50) {
            throw new IOException("Max number of file chunks reached: 50");
        }
        if (!file.exists() || !file.isDirectory()) {
            throw new IOException("createNewFile: Invalid directory: " + file.getAbsolutePath());
        }
        File file2 = new File(file.getAbsolutePath() + File.separatorChar + this.f2948b + "-" + i + "of" + i2 + "." + this.f2949c);
        if (!file2.exists() && !file2.createNewFile()) {
            throw new IOException("Chunk file already exists: " + file2.getAbsolutePath());
        }
        if (m3647a(file2, 416, "shell") != 0) {
            C1146b.m8052b(f2947a, "Ramdump new chunk file could not be made to have shell group access: " + file2.getAbsolutePath());
        }
        this.f2950d.add(file2.getAbsolutePath());
        C1146b.m8050a(f2947a, "New ramdump chunk created: " + file2.getAbsolutePath());
        return file2.getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    private int m3646a(long j, long j2) {
        while (true) {
            long j3 = j % j2;
            if (j3 == 0) {
                return (int) (j / j2);
            }
            j += j2 - j3;
        }
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m3651a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.flush();
                outputStream.close();
            } catch (IOException e) {
                C1146b.m8052b(f2947a, e.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m3647a(File file, int i, String str) {
        if (file == null || !file.exists() || str == null || str.isEmpty()) {
            C1146b.m8052b(f2947a, "Invalid file or uid");
            return -1;
        }
        return FileUtils.setPermissions(file, i, -1, Process.getGidForName(str));
    }
}
