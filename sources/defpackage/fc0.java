package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public final class fc0 extends ae3 {

    public class a extends rs2 {
        @Override // defpackage.yd3
        public final ValueAnimator d() {
            float[] fArr = {0.0f, 0.35f, 0.7f, 1.0f};
            zd3 zd3Var = new zd3(this);
            Float fValueOf = Float.valueOf(1.0f);
            zd3Var.d(fArr, yd3.E, new Float[]{fValueOf, Float.valueOf(0.0f), fValueOf, fValueOf});
            zd3Var.c = 1300L;
            zd3Var.b(fArr);
            return zd3Var.a();
        }
    }

    @Override // defpackage.ae3
    public final yd3[] l() {
        int[] iArr = {200, 300, 400, 100, 200, 300, 0, 100, 200};
        a[] aVarArr = new a[9];
        for (int i = 0; i < 9; i++) {
            aVarArr[i] = new a();
            aVarArr[i].f = iArr[i];
        }
        return aVarArr;
    }

    @Override // defpackage.ae3, defpackage.yd3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iWidth = (int) (rectA.width() * 0.33f);
        int iHeight = (int) (rectA.height() * 0.33f);
        for (int i = 0; i < j(); i++) {
            int i2 = ((i % 3) * iWidth) + rectA.left;
            int i3 = ((i / 3) * iHeight) + rectA.top;
            i(i).f(i2, i3, i2 + iWidth, i3 + iHeight);
        }
    }
}
