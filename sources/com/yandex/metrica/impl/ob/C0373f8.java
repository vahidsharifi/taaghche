package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0373f8 {

    @NonNull
    private final Context a;

    @Nullable
    private final File b;

    @NonNull
    private final L0 c;

    public C0373f8(@NonNull Context context, @Nullable File file) {
        this(context, file, new L0());
    }

    @Nullable
    @SuppressLint({"SetWorldReadable"})
    public String a(@NonNull String str, @NonNull String str2) {
        ZipFile zipFile;
        String str3 = this.a.getApplicationInfo().sourceDir;
        File fileB = this.c.b(this.b, str2);
        if (fileB == null) {
            return null;
        }
        if (fileB.exists()) {
            return fileB.getAbsolutePath();
        }
        En enA = En.a(this.a, "crpad_ext");
        try {
            enA.a();
            if (fileB.exists()) {
                String absolutePath = fileB.getAbsolutePath();
                enA.b();
                return absolutePath;
            }
            zipFile = new ZipFile(str3);
            try {
                ZipEntry entry = zipFile.getEntry(str);
                if (entry == null) {
                    throw new RuntimeException("Cannot find ZipEntry" + str);
                }
                InputStream inputStream = zipFile.getInputStream(entry);
                FileOutputStream fileOutputStream = new FileOutputStream(fileB);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = inputStream.read(bArr, 0, 4096);
                    if (-1 == i) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                if (!fileB.setReadable(true, false)) {
                    enA.b();
                    try {
                        zipFile.close();
                    } catch (IOException unused) {
                    }
                    return null;
                }
                if (!fileB.setExecutable(true, false)) {
                    enA.b();
                    try {
                        zipFile.close();
                    } catch (IOException unused2) {
                    }
                    return null;
                }
                String absolutePath2 = fileB.getAbsolutePath();
                enA.b();
                try {
                    zipFile.close();
                } catch (IOException unused3) {
                }
                return absolutePath2;
            } catch (Throwable unused4) {
                enA.b();
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException unused5) {
                    }
                }
                return null;
            }
        } catch (Throwable unused6) {
            zipFile = null;
        }
    }

    @VisibleForTesting
    public C0373f8(@NonNull Context context, @Nullable File file, @NonNull L0 l0) {
        this.a = context;
        this.b = file;
        this.c = l0;
    }
}
