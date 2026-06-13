package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import defpackage.tx3;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class w42 implements Closeable {
    public final File a;
    public final long b;
    public final File c;
    public final RandomAccessFile d;
    public final FileChannel e;
    public final FileLock f;

    public static class a extends File {
        public long a;

        public a(File file, String str) {
            super(file, str);
            this.a = -1L;
        }
    }

    public w42(File file, File file2) throws Throwable {
        file.getPath();
        file2.getPath();
        this.a = file;
        this.c = file2;
        this.b = g(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.d = randomAccessFile;
        try {
            try {
                FileChannel channel = randomAccessFile.getChannel();
                this.e = channel;
                try {
                    file3.getPath();
                    this.f = channel.lock();
                    file3.getPath();
                } catch (IOException e) {
                    e = e;
                    try {
                        this.e.close();
                    } catch (IOException unused) {
                    }
                    throw e;
                } catch (Error e2) {
                    e = e2;
                    this.e.close();
                    throw e;
                } catch (RuntimeException e3) {
                    e = e3;
                    this.e.close();
                    throw e;
                }
            } catch (IOException e4) {
                e = e4;
                try {
                    this.d.close();
                } catch (IOException unused2) {
                }
                throw e;
            }
        } catch (Error e5) {
            e = e5;
            this.d.close();
            throw e;
        } catch (RuntimeException e6) {
            e = e6;
            this.d.close();
            throw e;
        }
    }

    public static void I(Context context, String str, long j, long j2, List<a> list) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("multidex.version", 4).edit();
        editorEdit.putLong(str + CrashlyticsController.FIREBASE_TIMESTAMP, j);
        editorEdit.putLong(h0.a(new StringBuilder(), str, "crc"), j2);
        editorEdit.putInt(str + "dex.number", list.size() + 1);
        int i = 2;
        for (a aVar : list) {
            editorEdit.putLong(str + "dex.crc." + i, aVar.a);
            editorEdit.putLong(str + "dex.time." + i, aVar.lastModified());
            i++;
        }
        editorEdit.commit();
    }

    public static void a(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile(th3.a("tmp-", str), ".zip", file.getParentFile());
        fileCreateTempFile.getPath();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int i = inputStream.read(bArr); i != -1; i = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                file.getPath();
                if (fileCreateTempFile.renameTo(file)) {
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            fileCreateTempFile.delete();
        }
    }

    public static long b(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    public static long g(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            tx3.a aVarA = tx3.a(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j = aVarA.b;
            randomAccessFile.seek(aVarA.a);
            byte[] bArr = new byte[16384];
            int i = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j));
            while (i != -1) {
                crc32.update(bArr, 0, i);
                j -= (long) i;
                if (j == 0) {
                    break;
                }
                i = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j));
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            return value == -1 ? value - 1 : value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public final List<a> E() {
        String str = this.a.getName() + ".classes";
        File[] fileArrListFiles = this.c.listFiles(new v42());
        if (fileArrListFiles == null) {
            this.c.getPath();
        } else {
            for (File file : fileArrListFiles) {
                file.getPath();
                file.length();
                if (file.delete()) {
                    file.getPath();
                } else {
                    file.getPath();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.a);
        int i = 2;
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            while (entry != null) {
                a aVar = new a(this.c, str + i + ".zip");
                arrayList.add(aVar);
                aVar.toString();
                int i2 = 0;
                boolean z = false;
                while (i2 < 3 && !z) {
                    i2++;
                    a(zipFile, entry, aVar, str);
                    try {
                        aVar.a = g(aVar);
                        z = true;
                    } catch (IOException unused) {
                        aVar.getAbsolutePath();
                        z = false;
                    }
                    aVar.getAbsolutePath();
                    aVar.length();
                    if (!z) {
                        aVar.delete();
                        if (aVar.exists()) {
                            aVar.getPath();
                        }
                    }
                }
                if (!z) {
                    throw new IOException("Could not create zip file " + aVar.getAbsolutePath() + " for secondary dex (" + i + ")");
                }
                i++;
                entry = zipFile.getEntry("classes" + i + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException unused2) {
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                zipFile.close();
            } catch (IOException unused3) {
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.release();
        this.e.close();
        this.d.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<? extends java.io.File> x(android.content.Context r15, java.lang.String r16, boolean r17) {
        /*
            r14 = this;
            r0 = r14
            r2 = r16
            java.io.File r1 = r0.a
            r1.getPath()
            java.nio.channels.FileLock r1 = r0.f
            boolean r1 = r1.isValid()
            if (r1 == 0) goto L8e
            if (r17 != 0) goto L75
            java.io.File r1 = r0.a
            long r3 = r0.b
            r5 = 4
            java.lang.String r6 = "multidex.version"
            r7 = r15
            android.content.SharedPreferences r5 = r15.getSharedPreferences(r6, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            java.lang.String r8 = "timestamp"
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r8 = -1
            long r10 = r5.getLong(r6, r8)
            long r12 = b(r1)
            int r1 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r1 != 0) goto L59
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            java.lang.String r6 = "crc"
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            long r5 = r5.getLong(r1, r8)
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 == 0) goto L57
            goto L59
        L57:
            r1 = 0
            goto L5a
        L59:
            r1 = 1
        L5a:
            if (r1 != 0) goto L76
            java.util.List r1 = r14.y(r15, r16)     // Catch: java.io.IOException -> L61
            goto L8a
        L61:
            java.util.List r8 = r14.E()
            java.io.File r1 = r0.a
            long r3 = b(r1)
            long r5 = r0.b
            r1 = r15
            r2 = r16
            r7 = r8
            I(r1, r2, r3, r5, r7)
            goto L89
        L75:
            r7 = r15
        L76:
            java.util.List r8 = r14.E()
            java.io.File r1 = r0.a
            long r3 = b(r1)
            long r5 = r0.b
            r1 = r15
            r2 = r16
            r7 = r8
            I(r1, r2, r3, r5, r7)
        L89:
            r1 = r8
        L8a:
            r1.size()
            return r1
        L8e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "MultiDexExtractor was closed"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w42.x(android.content.Context, java.lang.String, boolean):java.util.List");
    }

    public final List<a> y(Context context, String str) throws IOException {
        String str2 = this.a.getName() + ".classes";
        SharedPreferences sharedPreferences = context.getSharedPreferences("multidex.version", 4);
        int i = sharedPreferences.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i + (-1));
        int i2 = 2;
        while (i2 <= i) {
            a aVar = new a(this.c, it1.a(str2, i2, ".zip"));
            if (!aVar.isFile()) {
                StringBuilder sbA = p12.a("Missing extracted secondary dex file '");
                sbA.append(aVar.getPath());
                sbA.append("'");
                throw new IOException(sbA.toString());
            }
            aVar.a = g(aVar);
            long j = sharedPreferences.getLong(str + "dex.crc." + i2, -1L);
            long j2 = sharedPreferences.getLong(str + "dex.time." + i2, -1L);
            long jLastModified = aVar.lastModified();
            if (j2 == jLastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences2 = sharedPreferences;
                if (j == aVar.a) {
                    arrayList.add(aVar);
                    i2++;
                    sharedPreferences = sharedPreferences2;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + aVar + " (key \"" + str + "\"), expected modification time: " + j2 + ", modification time: " + jLastModified + ", expected crc: " + j + ", file crc: " + aVar.a);
        }
        return arrayList;
    }
}
