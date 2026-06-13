package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class e02 extends fp0 {
    public final float b;

    public e02(float f) {
        this.b = f - 0.001f;
    }

    @Override // defpackage.fp0
    public final void t(float f, float f2, float f3, @NonNull u93 u93Var) {
        double d = this.b;
        double dSqrt = Math.sqrt(2.0d);
        Double.isNaN(d);
        Double.isNaN(d);
        float f4 = (float) ((dSqrt * d) / 2.0d);
        float fSqrt = (float) Math.sqrt(Math.pow(this.b, 2.0d) - Math.pow(f4, 2.0d));
        double d2 = this.b;
        double dSqrt2 = Math.sqrt(2.0d);
        Double.isNaN(d2);
        Double.isNaN(d2);
        double d3 = dSqrt2 * d2;
        double d4 = this.b;
        Double.isNaN(d4);
        Double.isNaN(d4);
        u93Var.f(f2 - f4, ((float) (-(d3 - d4))) + fSqrt);
        double d5 = this.b;
        double dSqrt3 = Math.sqrt(2.0d);
        Double.isNaN(d5);
        Double.isNaN(d5);
        double d6 = dSqrt3 * d5;
        double d7 = this.b;
        Double.isNaN(d7);
        Double.isNaN(d7);
        u93Var.e(f2, (float) (-(d6 - d7)));
        double d8 = this.b;
        double dSqrt4 = Math.sqrt(2.0d);
        Double.isNaN(d8);
        Double.isNaN(d8);
        double d9 = dSqrt4 * d8;
        double d10 = this.b;
        Double.isNaN(d10);
        Double.isNaN(d10);
        u93Var.e(f2 + f4, ((float) (-(d9 - d10))) + fSqrt);
    }
}
