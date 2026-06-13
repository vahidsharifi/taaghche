package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public final class yk3 extends ae3 {

    public class a extends g30 {
        public a() {
            g(0.0f);
        }

        @Override // defpackage.yd3
        public final ValueAnimator d() {
            float[] fArr = {0.0f, 0.4f, 0.8f, 1.0f};
            zd3 zd3Var = new zd3(this);
            Float fValueOf = Float.valueOf(0.0f);
            zd3Var.d(fArr, yd3.E, new Float[]{fValueOf, Float.valueOf(1.0f), fValueOf, fValueOf});
            zd3Var.c = 1400L;
            zd3Var.b(fArr);
            return zd3Var.a();
        }
    }

    @Override // defpackage.ae3
    public final void k(yd3... yd3VarArr) {
        yd3VarArr[1].f = 160;
        yd3VarArr[2].f = 320;
    }

    @Override // defpackage.ae3
    public final yd3[] l() {
        return new yd3[]{new a(), new a(), new a()};
    }

    @Override // defpackage.ae3, defpackage.yd3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iWidth = rectA.width() / 8;
        int iCenterY = rectA.centerY() - iWidth;
        int iCenterY2 = rectA.centerY() + iWidth;
        for (int i = 0; i < j(); i++) {
            int iWidth2 = ((rectA.width() * i) / 3) + rectA.left;
            i(i).f(iWidth2, iCenterY, (iWidth * 2) + iWidth2, iCenterY2);
        }
    }
}
