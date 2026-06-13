package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rc0 extends pa0 {
    public rc0(float f) {
        super(f);
    }

    @Override // defpackage.pa0
    public final void c(float f, w93 w93Var) {
        w93Var.d(this.a * f, 180.0f, 90.0f);
        double d = 90.0f;
        w93Var.c(Math.round(Math.sin(Math.toRadians(d))) * this.a * f, Math.round(Math.cos(Math.toRadians(d))) * this.a * f);
    }
}
