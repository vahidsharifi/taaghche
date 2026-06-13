package defpackage;

import defpackage.aa0;

/* JADX INFO: loaded from: classes3.dex */
public final class gq3<T> extends m23<T> {
    public ThreadLocal<qe2<qa0, Object>> d;

    /* JADX WARN: Illegal instructions before constructor call */
    public gq3(qa0 qa0Var, x90<? super T> x90Var) {
        hq3 hq3Var = hq3.a;
        super(qa0Var.get(hq3Var) == null ? qa0Var.plus(hq3Var) : qa0Var, x90Var);
        this.d = new ThreadLocal<>();
        if (x90Var.getContext().get(aa0.a.a) instanceof ta0) {
            return;
        }
        Object objC = tk3.c(qa0Var, null);
        tk3.a(qa0Var, objC);
        this.d.set(new qe2<>(qa0Var, objC));
    }

    @Override // defpackage.m23, defpackage.o
    public final void Z(Object obj) {
        qe2<qa0, Object> qe2Var = this.d.get();
        if (qe2Var != null) {
            tk3.a(qe2Var.a, qe2Var.b);
            this.d.set(null);
        }
        Object objH = l.h(obj);
        x90<T> x90Var = this.c;
        qa0 context = x90Var.getContext();
        Object objC = tk3.c(context, null);
        gq3<?> gq3VarD = objC != tk3.a ? sa0.d(x90Var, context, objC) : null;
        try {
            this.c.resumeWith(objH);
        } finally {
            if (gq3VarD == null || gq3VarD.e0()) {
                tk3.a(context, objC);
            }
        }
    }

    public final boolean e0() {
        if (this.d.get() == null) {
            return false;
        }
        this.d.set(null);
        return true;
    }
}
