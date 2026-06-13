package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class l21 extends ll3 {
    public ll3 e;

    public l21(ll3 ll3Var) {
        if (ll3Var == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.e = ll3Var;
    }

    @Override // defpackage.ll3
    public final ll3 a() {
        return this.e.a();
    }

    @Override // defpackage.ll3
    public final ll3 b() {
        return this.e.b();
    }

    @Override // defpackage.ll3
    public final long c() {
        return this.e.c();
    }

    @Override // defpackage.ll3
    public final ll3 d(long j) {
        return this.e.d(j);
    }

    @Override // defpackage.ll3
    public final boolean e() {
        return this.e.e();
    }

    @Override // defpackage.ll3
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // defpackage.ll3
    public final ll3 g(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return this.e.g(j);
    }
}
