package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.th3;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes2.dex */
public final class En {
    private static final HashMap<String, En> g = new HashMap<>();

    @NonNull
    private final String a;
    private FileLock b;
    private FileChannel c;

    @Nullable
    private final File d;
    private RandomAccessFile e;
    private Semaphore f = new Semaphore(1, true);

    private En(@NonNull Context context, @NonNull String str) {
        String strA = th3.a(str, ".lock");
        this.a = strA;
        File cacheDir = context.getCacheDir();
        File file = cacheDir == null ? null : new File(cacheDir, "appmetrica_locks");
        if (file != null) {
            file.mkdirs();
        }
        this.d = file != null ? new File(file, strA) : null;
    }

    public static synchronized En a(@NonNull Context context, @NonNull String str) {
        En en;
        HashMap<String, En> map = g;
        en = map.get(str);
        if (en == null) {
            en = new En(context, str);
            map.put(str, en);
        }
        return en;
    }

    public synchronized void b() {
        this.f.release();
        if (this.f.availablePermits() > 0) {
            V0.a(this.b);
            U2.a((Closeable) this.c);
            U2.a((Closeable) this.e);
            this.c = null;
            this.e = null;
        }
    }

    public synchronized void a() {
        this.f.acquire();
        if (this.d != null) {
            if (this.c == null) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.d, "rw");
                this.e = randomAccessFile;
                this.c = randomAccessFile.getChannel();
            }
            this.b = this.c.lock();
        } else {
            throw new IllegalStateException("Lock file is null");
        }
    }
}
