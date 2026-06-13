package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public final class iz2 extends rs2 {
    @Override // defpackage.yd3
    public final ValueAnimator d() {
        float[] fArr = {0.0f, 0.5f, 1.0f};
        zd3 zd3Var = new zd3(this);
        zd3Var.e(fArr, yd3.y, new Integer[]{0, -180, -180});
        zd3Var.e(fArr, yd3.A, new Integer[]{0, 0, -180});
        zd3Var.c = 1200L;
        zd3Var.b(fArr);
        return zd3Var.a();
    }

    @Override // defpackage.yd3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Rect rectA = a(rect);
        f(rectA.left, rectA.top, rectA.right, rectA.bottom);
    }
}
