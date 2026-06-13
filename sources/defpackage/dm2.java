package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes3.dex */
public final class dm2 extends g30 {
    public dm2() {
        g(0.0f);
    }

    @Override // defpackage.yd3
    public final ValueAnimator d() {
        float[] fArr = {0.0f, 1.0f};
        zd3 zd3Var = new zd3(this);
        zd3Var.d(fArr, yd3.E, new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f)});
        zd3Var.e(fArr, yd3.F, new Integer[]{255, 0});
        zd3Var.c = 1000L;
        zd3Var.b(fArr);
        return zd3Var.a();
    }
}
