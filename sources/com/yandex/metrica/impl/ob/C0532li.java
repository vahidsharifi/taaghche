package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0532li {
    private long a;
    private long b;

    @NonNull
    private final Rm c;

    @NonNull
    private final Pm d;

    public C0532li() {
        this(new Qm(), new Pm());
    }

    public synchronized double a() {
        return this.d.b(this.b, TimeUnit.MILLISECONDS);
    }

    public synchronized double b() {
        return this.d.b(this.a, TimeUnit.MILLISECONDS);
    }

    public synchronized void c() {
        this.b = this.c.a();
    }

    public synchronized void d() {
        this.a = this.c.a();
    }

    public synchronized void e() {
        this.b = 0L;
    }

    @VisibleForTesting
    public C0532li(@NonNull Rm rm, @NonNull Pm pm) {
        this.c = rm;
        this.d = pm;
    }
}
