package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class L0 {
    @Nullable
    public File a(@Nullable File file, @NonNull String str) {
        if (file == null) {
            return null;
        }
        return b(file.getAbsoluteFile(), str);
    }

    @Nullable
    public File b(@NonNull Context context) {
        return a(context, "YandexMetricaNativeCrashes");
    }

    @Nullable
    public File a(@NonNull Context context) {
        File parentFile;
        if (U2.a(24)) {
            parentFile = context.getDataDir();
        } else {
            File filesDir = context.getFilesDir();
            parentFile = filesDir == null ? null : filesDir.getParentFile();
        }
        if (parentFile == null) {
            return null;
        }
        File file = new File(parentFile, "lib");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Nullable
    public File b(@Nullable File file, @NonNull String str) {
        if (file == null) {
            return null;
        }
        return new File(file, str);
    }

    @Nullable
    public String b(@NonNull Context context, @NonNull String str) {
        File filesDir;
        if (U2.a(21)) {
            filesDir = context.getNoBackupFilesDir();
        } else {
            filesDir = context.getFilesDir();
        }
        if (filesDir == null) {
            return null;
        }
        return filesDir.getAbsolutePath() + "/" + str;
    }

    @Nullable
    public File a(@NonNull Context context, @NonNull String str) {
        File filesDir;
        if (U2.a(21)) {
            filesDir = context.getNoBackupFilesDir();
        } else {
            filesDir = context.getFilesDir();
        }
        if (filesDir == null) {
            return null;
        }
        return new File(filesDir, str);
    }
}
