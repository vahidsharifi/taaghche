package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0338dn {

    @NonNull
    private final ReentrantLock a;

    @NonNull
    private final C0363en b;

    public C0338dn(@NonNull Context context, @NonNull String str) {
        this(new ReentrantLock(), new C0363en(context, str));
    }

    public void a() {
        this.a.lock();
        this.b.a();
    }

    public void b() {
        this.b.b();
        this.a.unlock();
    }

    public void c() {
        this.b.c();
        this.a.unlock();
    }

    @VisibleForTesting
    public C0338dn(@NonNull ReentrantLock reentrantLock, @NonNull C0363en c0363en) {
        this.a = reentrantLock;
        this.b = c0363en;
    }
}
