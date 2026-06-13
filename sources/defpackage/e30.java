package defpackage;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class e30 implements r90 {
    public final String a;
    public final z7<PointF, PointF> b;
    public final q7 c;
    public final boolean d;
    public final boolean e;

    public e30(String str, z7<PointF, PointF> z7Var, q7 q7Var, boolean z, boolean z2) {
        this.a = str;
        this.b = z7Var;
        this.c = q7Var;
        this.d = z;
        this.e = z2;
    }

    @Override // defpackage.r90
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new qp0(kx1Var, gjVar, this);
    }
}
