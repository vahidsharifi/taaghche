package defpackage;

import defpackage.aa0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xz<S, T> extends uz<T> {
    public final tz0<S> d;

    /* JADX WARN: Multi-variable type inference failed */
    public xz(tz0<? extends S> tz0Var, qa0 qa0Var, int i, gs gsVar) {
        super(qa0Var, i, gsVar);
        this.d = tz0Var;
    }

    @Override // defpackage.uz, defpackage.tz0
    public final Object collect(vz0<? super T> vz0Var, x90<? super jq3> x90Var) {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        if (this.b == -3) {
            qa0 context = x90Var.getContext();
            qa0 qa0VarPlus = context.plus(this.a);
            if (kb.a(qa0VarPlus, context)) {
                Object objJ = j(vz0Var, x90Var);
                return objJ == ya0Var ? objJ : jq3.a;
            }
            aa0.a aVar = aa0.a.a;
            if (kb.a(qa0VarPlus.get(aVar), context.get(aVar))) {
                qa0 context2 = x90Var.getContext();
                if (!(vz0Var instanceof v73 ? true : vz0Var instanceof v92)) {
                    vz0Var = new fq3(vz0Var, context2);
                }
                Object objM = l.m(qa0VarPlus, vz0Var, tk3.b(qa0VarPlus), new wz(this, null), x90Var);
                if (objM != ya0Var) {
                    objM = jq3.a;
                }
                return objM == ya0Var ? objM : jq3.a;
            }
        }
        Object objCollect = super.collect(vz0Var, x90Var);
        return objCollect == ya0Var ? objCollect : jq3.a;
    }

    @Override // defpackage.uz
    public final Object e(zk2<? super T> zk2Var, x90<? super jq3> x90Var) {
        Object objJ = j(new v73(zk2Var), x90Var);
        return objJ == ya0.COROUTINE_SUSPENDED ? objJ : jq3.a;
    }

    public abstract Object j(vz0<? super T> vz0Var, x90<? super jq3> x90Var);

    @Override // defpackage.uz
    public final String toString() {
        return this.d + " -> " + super.toString();
    }
}
