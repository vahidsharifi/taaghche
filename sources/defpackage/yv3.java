package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class yv3 extends ae3 {

    public class a extends rs2 {
        public a() {
            this.c = 0.4f;
        }

        @Override // defpackage.yd3
        public final ValueAnimator d() {
            float[] fArr = {0.0f, 0.2f, 0.4f, 1.0f};
            zd3 zd3Var = new zd3(this);
            Float fValueOf = Float.valueOf(0.4f);
            zd3Var.d(fArr, yd3.D, new Float[]{fValueOf, Float.valueOf(1.0f), fValueOf, fValueOf});
            zd3Var.c = 1200L;
            zd3Var.b(fArr);
            return zd3Var.a();
        }
    }

    @Override // defpackage.ae3
    public final yd3[] l() {
        a[] aVarArr = new a[5];
        for (int i = 0; i < 5; i++) {
            aVarArr[i] = new a();
            if (Build.VERSION.SDK_INT >= 24) {
                aVarArr[i].f = (i * 100) + 600;
            } else {
                aVarArr[i].f = (i * 100) - 1200;
            }
        }
        return aVarArr;
    }

    @Override // defpackage.ae3, defpackage.yd3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iWidth = rectA.width() / j();
        int iWidth2 = ((rectA.width() / 5) * 3) / 5;
        for (int i = 0; i < j(); i++) {
            yd3 yd3VarI = i(i);
            int i2 = (iWidth / 5) + (i * iWidth) + rectA.left;
            yd3VarI.f(i2, rectA.top, i2 + iWidth2, rectA.bottom);
        }
    }
}
