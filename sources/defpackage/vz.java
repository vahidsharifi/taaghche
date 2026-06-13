package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class vz<T> extends uz<T> {
    public final m41<zk2<? super T>, x90<? super jq3>, Object> d;

    /* JADX WARN: Multi-variable type inference failed */
    public vz(m41<? super zk2<? super T>, ? super x90<? super jq3>, ? extends Object> m41Var, qa0 qa0Var, int i, gs gsVar) {
        super(qa0Var, i, gsVar);
        this.d = m41Var;
    }

    @Override // defpackage.uz
    public final String toString() {
        StringBuilder sbA = p12.a("block[");
        sbA.append(this.d);
        sbA.append("] -> ");
        sbA.append(super.toString());
        return sbA.toString();
    }
}
