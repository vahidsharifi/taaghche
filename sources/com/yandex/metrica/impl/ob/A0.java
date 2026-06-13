package com.yandex.metrica.impl.ob;

import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class A0 {

    @NonNull
    private final Context a;

    @NonNull
    private final b b;

    public static class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }
    }

    public static class b {
    }

    public A0(@NonNull Context context) {
        this(context, new b());
    }

    @NonNull
    public a a() {
        long j;
        long totalBytes = 0;
        if (!U2.a(26)) {
            if (U2.a(18)) {
                try {
                    this.b.getClass();
                    StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                    long blockSizeLong = statFs.getBlockSizeLong();
                    return new a((statFs.getBlockCountLong() * blockSizeLong) / 1024, (statFs.getAvailableBlocksLong() * blockSizeLong) / 1024);
                } catch (Throwable unused) {
                    return new a(0L, 0L);
                }
            }
            try {
                this.b.getClass();
                StatFs statFs2 = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                long blockSize = statFs2.getBlockSize();
                return new a((((long) statFs2.getBlockCount()) * blockSize) / 1024, (((long) statFs2.getAvailableBlocks()) * blockSize) / 1024);
            } catch (Throwable unused2) {
                return new a(0L, 0L);
            }
        }
        StorageStatsManager storageStatsManager = (StorageStatsManager) this.a.getSystemService("storagestats");
        StorageManager storageManager = (StorageManager) this.a.getSystemService("storage");
        if (storageManager == null || storageStatsManager == null) {
            j = 0;
        } else {
            Iterator<StorageVolume> it = storageManager.getStorageVolumes().iterator();
            long freeBytes = 0;
            while (it.hasNext()) {
                try {
                    String uuid = it.next().getUuid();
                    UUID uuidFromString = uuid == null ? StorageManager.UUID_DEFAULT : UUID.fromString(uuid);
                    totalBytes += storageStatsManager.getTotalBytes(uuidFromString);
                    freeBytes += storageStatsManager.getFreeBytes(uuidFromString);
                } catch (Throwable unused3) {
                }
            }
            long j2 = totalBytes;
            totalBytes = freeBytes;
            j = j2;
        }
        return new a(j / 1024, totalBytes / 1024);
    }

    @VisibleForTesting
    public A0(@NonNull Context context, @NonNull b bVar) {
        this.a = context;
        this.b = bVar;
    }
}
