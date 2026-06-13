package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rw0 extends tj1 {
    public final /* synthetic */ qw0 b;

    public rw0(qw0 qw0Var) {
        this.b = qw0Var;
    }

    @Override // defpackage.tj1
    public final void c(String str) {
        qw0 qw0Var = this.b;
        qw0Var.r = str;
        if (qw0Var.isAdded()) {
            this.b.R2();
        }
    }

    @Override // defpackage.tj1
    public final void f(pk0 pk0Var) {
        if (!this.b.isAdded()) {
            this.b.s = pk0Var;
            return;
        }
        qw0 qw0Var = this.b;
        int i = qw0.D;
        qw0Var.P2(pk0Var);
    }
}
