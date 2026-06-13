package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class em2 extends ry2 {
    public em2() {
        g(0.0f);
    }

    @Override // defpackage.yd3
    public final ValueAnimator d() {
        float[] fArr = {0.0f, 0.7f, 1.0f};
        zd3 zd3Var = new zd3(this);
        Float fValueOf = Float.valueOf(1.0f);
        zd3Var.d(fArr, yd3.E, new Float[]{Float.valueOf(0.0f), fValueOf, fValueOf});
        zd3Var.e(fArr, yd3.F, new Integer[]{255, 178, 0});
        zd3Var.c = 1000L;
        go1 go1Var = new go1(Build.VERSION.SDK_INT >= 21 ? pf2.a(0.21f, 0.53f, 0.56f, 0.8f) : new qf2(0.21f, 0.53f, 0.56f, 0.8f), new float[0]);
        go1Var.b = fArr;
        zd3Var.b = go1Var;
        return zd3Var.a();
    }
}
