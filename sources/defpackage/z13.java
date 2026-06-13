package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class z13 extends ta0 implements hj0 {
    public static final /* synthetic */ int b = 0;
    public final v13 a;

    public z13(v13 v13Var) {
        this.a = v13Var;
    }

    @Override // defpackage.hj0
    public final void b(long j, tu<? super jq3> tuVar) {
        c03.b(tuVar, this.a.scheduleDirect(new jl0(tuVar, this, 2), j, TimeUnit.MILLISECONDS));
    }

    @Override // defpackage.ta0
    public final void dispatch(qa0 qa0Var, Runnable runnable) {
        this.a.scheduleDirect(runnable);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z13) && ((z13) obj).a == this.a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.a);
    }

    @Override // defpackage.ta0
    public final String toString() {
        return this.a.toString();
    }
}
