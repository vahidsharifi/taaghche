package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class qz<T> extends uz<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(qz.class, "consumed");
    private volatile /* synthetic */ int consumed;
    public final cs2<T> d;
    public final boolean e;

    public qz(cs2 cs2Var, boolean z) {
        super(yp0.a, -3, gs.SUSPEND);
        this.d = cs2Var;
        this.e = z;
        this.consumed = 0;
    }

    @Override // defpackage.uz, defpackage.tz0
    public final Object collect(vz0<? super T> vz0Var, x90<? super jq3> x90Var) {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        if (this.b != -3) {
            Object objCollect = super.collect(vz0Var, x90Var);
            return objCollect == ya0Var ? objCollect : jq3.a;
        }
        j();
        Object objA = yz0.a(vz0Var, this.d, this.e, x90Var);
        return objA == ya0Var ? objA : jq3.a;
    }

    @Override // defpackage.uz
    public final String d() {
        StringBuilder sbA = p12.a("channel=");
        sbA.append(this.d);
        return sbA.toString();
    }

    @Override // defpackage.uz
    public final Object e(zk2<? super T> zk2Var, x90<? super jq3> x90Var) {
        Object objA = yz0.a(new v73(zk2Var), this.d, this.e, x90Var);
        return objA == ya0.COROUTINE_SUSPENDED ? objA : jq3.a;
    }

    @Override // defpackage.uz
    public final uz<T> f(qa0 qa0Var, int i, gs gsVar) {
        return new qz(this.d, this.e, qa0Var, i, gsVar);
    }

    @Override // defpackage.uz
    public final tz0<T> h() {
        return new qz(this.d, this.e);
    }

    @Override // defpackage.uz
    public final cs2<T> i(xa0 xa0Var) {
        j();
        return this.b == -3 ? this.d : super.i(xa0Var);
    }

    public final void j() {
        if (this.e) {
            if (!(f.getAndSet(this, 1) == 0)) {
                throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qz(cs2<? extends T> cs2Var, boolean z, qa0 qa0Var, int i, gs gsVar) {
        super(qa0Var, i, gsVar);
        this.d = cs2Var;
        this.e = z;
        this.consumed = 0;
    }
}
