package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ja3 extends l0<ha3<?>> {
    public long a = -1;
    public x90<? super jq3> b;

    @Override // defpackage.l0
    public final boolean a(ha3<?> ha3Var) {
        ha3<?> ha3Var2 = ha3Var;
        if (this.a >= 0) {
            return false;
        }
        long j = ha3Var2.i;
        if (j < ha3Var2.j) {
            ha3Var2.j = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.l0
    public final x90[] b(ha3<?> ha3Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ha3Var.v(j);
    }
}
