package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.getkeepsafe.relinker.MissingLibraryException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class xo2 {
    public final Set<String> a;
    public final vo2 b;
    public final uo2 c;

    public xo2() {
        ii3 ii3Var = new ii3();
        oa0 oa0Var = new oa0();
        this.a = new HashSet();
        this.b = ii3Var;
        this.c = oa0Var;
    }

    public final File a(Context context, String str, String str2) {
        String strA = ((ii3) this.b).a(str);
        return ky0.j(str2) ? new File(context.getDir("lib", 0), strA) : new File(context.getDir("lib", 0), ze.d(strA, ".", str2));
    }

    public final void b(Context context, String str) throws Throwable {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (ky0.j("realm-jni")) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        d("Beginning load of %s...", "realm-jni");
        c(context, "realm-jni", str);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    public final void c(Context context, String str, String str2) throws Throwable {
        ZipFile zipFile;
        int i;
        ZipFile zipFile2;
        String str3;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        int i2 = 1;
        char c = 0;
        if (this.a.contains(str)) {
            d("%s already loaded previously!", str);
            return;
        }
        try {
            ((ii3) this.b).getClass();
            System.loadLibrary(str);
            this.a.add(str);
            d("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            d("Loading the library normally failed: %s", Log.getStackTraceString(e));
            d("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileA = a(context, str, str2);
            if (!fileA.exists()) {
                File dir = context.getDir("lib", 0);
                File fileA2 = a(context, str, str2);
                File[] fileArrListFiles = dir.listFiles(new wo2(((ii3) this.b).a(str)));
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (!file.getAbsolutePath().equals(fileA2.getAbsolutePath())) {
                            file.delete();
                        }
                    }
                }
                uo2 uo2Var = this.c;
                String[] strArrB = ((ii3) this.b).b();
                String strA = ((ii3) this.b).a(str);
                oa0 oa0Var = (oa0) uo2Var;
                oa0Var.getClass();
                try {
                    ApplicationInfo applicationInfo = context.getApplicationInfo();
                    int i3 = 0;
                    while (true) {
                        int i4 = i3 + 1;
                        i = 5;
                        if (i3 >= 5) {
                            zipFile2 = null;
                            break;
                        } else {
                            try {
                                zipFile2 = new ZipFile(new File(applicationInfo.sourceDir), 1);
                                break;
                            } catch (IOException unused) {
                                i3 = i4;
                            }
                        }
                    }
                    if (zipFile2 != null) {
                        int i5 = 0;
                        while (true) {
                            int i6 = i5 + 1;
                            if (i5 < i) {
                                try {
                                    int length = strArrB.length;
                                    int i7 = 0;
                                    ZipEntry entry = null;
                                    String str4 = null;
                                    while (true) {
                                        if (i7 >= length) {
                                            str3 = str4;
                                            break;
                                        }
                                        str3 = "lib" + File.separatorChar + strArrB[i7] + File.separatorChar + strA;
                                        entry = zipFile2.getEntry(str3);
                                        if (entry != null) {
                                            break;
                                        }
                                        i7++;
                                        str4 = str3;
                                    }
                                    if (str3 != null) {
                                        Object[] objArr = new Object[i2];
                                        objArr[c] = str3;
                                        d("Looking for %s in APK...", objArr);
                                    }
                                    if (entry == null) {
                                        if (str3 == null) {
                                            throw new MissingLibraryException(strA);
                                        }
                                        throw new MissingLibraryException(str3);
                                    }
                                    Object[] objArr2 = new Object[i2];
                                    objArr2[c] = str3;
                                    d("Found %s! Extracting...", objArr2);
                                    try {
                                        if (fileA.exists() || fileA.createNewFile()) {
                                            try {
                                                inputStream = zipFile2.getInputStream(entry);
                                                try {
                                                    fileOutputStream2 = new FileOutputStream(fileA);
                                                    try {
                                                        try {
                                                            byte[] bArr = new byte[4096];
                                                            long j = 0;
                                                            while (true) {
                                                                int i8 = inputStream.read(bArr);
                                                                if (i8 == -1) {
                                                                    break;
                                                                }
                                                                fileOutputStream2.write(bArr, 0, i8);
                                                                j += (long) i8;
                                                            }
                                                            fileOutputStream2.flush();
                                                            fileOutputStream2.getFD().sync();
                                                            if (j == fileA.length()) {
                                                                oa0Var.d(inputStream);
                                                                oa0Var.d(fileOutputStream2);
                                                                fileA.setReadable(true, false);
                                                                fileA.setExecutable(true, false);
                                                                fileA.setWritable(true);
                                                                break;
                                                            }
                                                        } catch (FileNotFoundException | IOException unused2) {
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        fileOutputStream = fileOutputStream2;
                                                        oa0Var.d(inputStream);
                                                        oa0Var.d(fileOutputStream);
                                                        throw th;
                                                    }
                                                } catch (FileNotFoundException | IOException unused3) {
                                                    fileOutputStream2 = null;
                                                    oa0Var.d(inputStream);
                                                    oa0Var.d(fileOutputStream2);
                                                    i5 = i6;
                                                    i2 = 1;
                                                    c = 0;
                                                    i = 5;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    fileOutputStream = null;
                                                    oa0Var.d(inputStream);
                                                    oa0Var.d(fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException | IOException unused4) {
                                                inputStream = null;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                inputStream = null;
                                            }
                                            oa0Var.d(inputStream);
                                            oa0Var.d(fileOutputStream2);
                                        }
                                    } catch (IOException unused5) {
                                    }
                                    i5 = i6;
                                    i2 = 1;
                                    c = 0;
                                    i = 5;
                                } catch (Throwable th4) {
                                    th = th4;
                                    zipFile = zipFile2;
                                    if (zipFile != null) {
                                        try {
                                            zipFile.close();
                                        } catch (IOException unused6) {
                                        }
                                    }
                                    throw th;
                                }
                            }
                        }
                    } else if (zipFile2 != null) {
                    }
                    try {
                        zipFile2.close();
                        break;
                    } catch (IOException unused7) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    zipFile = null;
                }
            }
            vo2 vo2Var = this.b;
            String absolutePath = fileA.getAbsolutePath();
            ((ii3) vo2Var).getClass();
            System.load(absolutePath);
            this.a.add(str);
            d("%s (%s) was re-linked!", str, str2);
        }
    }

    public final void d(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }
}
