package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import defpackage.th3;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.en, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0363en {

    @NonNull
    private final Context a;

    @NonNull
    private final String b;

    @NonNull
    private final L0 c;
    private File d;
    private FileLock e;
    private RandomAccessFile f;
    private FileChannel g;
    private int h;

    public C0363en(@NonNull Context context, @NonNull String str) {
        this(context, str, new L0());
    }

    public synchronized void a() {
        File fileB = this.c.b(this.a.getFilesDir(), this.b);
        this.d = fileB;
        if (fileB == null) {
            throw new IllegalStateException("Cannot create lock file");
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.d, "rw");
        this.f = randomAccessFile;
        FileChannel channel = randomAccessFile.getChannel();
        this.g = channel;
        if (this.h == 0) {
            this.e = channel.lock();
        }
        this.h++;
    }

    public synchronized void b() {
        File file = this.d;
        if (file != null) {
            file.getAbsolutePath();
        }
        int i = this.h - 1;
        this.h = i;
        if (i == 0) {
            V0.a(this.e);
        }
        U2.a((Closeable) this.f);
        U2.a((Closeable) this.g);
        this.f = null;
        this.e = null;
        this.g = null;
    }

    public synchronized void c() {
        b();
        File file = this.d;
        if (file != null) {
            file.delete();
        }
    }

    @VisibleForTesting
    public C0363en(@NonNull Context context, @NonNull String str, @NonNull L0 l0) {
        this.h = 0;
        this.a = context;
        this.b = th3.a(str, ".lock");
        this.c = l0;
    }
}
