package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class yk2<E> extends rz<E> implements zk2<E> {
    public yk2(qa0 qa0Var, pz<E> pzVar) {
        super(qa0Var, pzVar);
    }

    @Override // defpackage.o
    public final void b0(Throwable th, boolean z) {
        if (this.c.close(th) || z) {
            return;
        }
        y53.g(this.b, th);
    }

    @Override // defpackage.o
    public final void c0(jq3 jq3Var) {
        this.c.close(null);
    }

    @Override // defpackage.zk2
    public final w63 getChannel() {
        return this;
    }

    @Override // defpackage.o, defpackage.an1, defpackage.um1
    public final boolean isActive() {
        return super.isActive();
    }
}
