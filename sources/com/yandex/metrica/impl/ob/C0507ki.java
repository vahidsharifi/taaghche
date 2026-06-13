package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0507ki {

    @NonNull
    private final Pm a;
    private final long b;
    private long c;
    private long d;
    private long e;

    @VisibleForTesting
    public C0507ki(@NonNull Rm rm, @NonNull Pm pm) {
        this.b = ((Qm) rm).a();
        this.a = pm;
    }

    public void a() {
        this.c = this.a.b(this.b, TimeUnit.MILLISECONDS);
    }

    public void b() {
        this.d = this.a.b(this.b, TimeUnit.MILLISECONDS);
    }

    public void c() {
        this.e = this.a.b(this.b, TimeUnit.MILLISECONDS);
    }

    public long d() {
        return this.c;
    }

    public long e() {
        return this.d;
    }

    public long f() {
        return this.e;
    }
}
