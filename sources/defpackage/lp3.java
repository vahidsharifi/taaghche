package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lp3 implements ip3 {
    public final /* synthetic */ rp3 a;
    public final /* synthetic */ hp3 b;

    public lp3(rp3 rp3Var, hp3 hp3Var) {
        this.a = rp3Var;
        this.b = hp3Var;
    }

    @Override // defpackage.ip3
    public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
        if (rp3Var.equals(this.a)) {
            return this.b;
        }
        return null;
    }
}
