package defpackage;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class ts2 implements r90 {
    public final String a;
    public final z7<PointF, PointF> b;
    public final q7 c;
    public final l7 d;
    public final boolean e;

    public ts2(String str, z7<PointF, PointF> z7Var, q7 q7Var, l7 l7Var, boolean z) {
        this.a = str;
        this.b = z7Var;
        this.c = q7Var;
        this.d = l7Var;
        this.e = z;
    }

    @Override // defpackage.r90
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new ss2(kx1Var, gjVar, this);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("RectangleShape{position=");
        sbA.append(this.b);
        sbA.append(", size=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }
}
