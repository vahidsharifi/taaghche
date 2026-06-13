package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class w01 implements x90<jq3> {
    public final /* synthetic */ qa0 a;
    public final /* synthetic */ z01 b;

    public w01(qa0 qa0Var, z01 z01Var) {
        this.a = qa0Var;
        this.b = z01Var;
    }

    @Override // defpackage.x90
    public final qa0 getContext() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x90
    public final void resumeWith(Object obj) throws Throwable {
        x90<jq3> uj1Var;
        z01 z01Var = this.b;
        x01 x01Var = new x01(z01Var);
        try {
            kb.f(z01Var, "completion");
            if (x01Var instanceof zi) {
                uj1Var = ((zi) x01Var).create(z01Var);
            } else {
                qa0 qa0Var = z01Var.b;
                uj1Var = qa0Var == yp0.a ? new uj1(z01Var, x01Var) : new vj1(z01Var, qa0Var, x01Var);
            }
            da.r(je0.t(uj1Var), jq3.a, null);
        } catch (Throwable th) {
            fp0.q(z01Var, th);
            throw null;
        }
    }
}
