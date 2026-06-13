package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class pl1 extends vm1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(pl1.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;
    public final y31<Throwable, jq3> e;

    /* JADX WARN: Multi-variable type inference failed */
    public pl1(y31<? super Throwable, jq3> y31Var) {
        this.e = y31Var;
    }

    @Override // defpackage.y31
    public final /* bridge */ /* synthetic */ jq3 invoke(Throwable th) {
        r(th);
        return jq3.a;
    }

    @Override // defpackage.w60
    public final void r(Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
