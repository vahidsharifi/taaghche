package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class xv3 extends ae3 {

    public class a extends rs2 {
        public int J;

        public a(int i) {
            this.J = i;
        }

        @Override // defpackage.yd3
        public final ValueAnimator d() {
            float[] fArr = {0.0f, 0.25f, 0.5f, 0.51f, 0.75f, 1.0f};
            zd3 zd3Var = new zd3(this);
            zd3Var.e(fArr, yd3.z, new Integer[]{0, -90, -179, -180, -270, -360});
            Float fValueOf = Float.valueOf(0.0f);
            Float fValueOf2 = Float.valueOf(0.75f);
            zd3Var.d(fArr, yd3.B, new Float[]{fValueOf, fValueOf2, fValueOf2, fValueOf2, fValueOf, fValueOf});
            zd3Var.d(fArr, yd3.C, new Float[]{fValueOf, fValueOf, fValueOf2, fValueOf2, fValueOf2, fValueOf});
            Float fValueOf3 = Float.valueOf(1.0f);
            Float fValueOf4 = Float.valueOf(0.5f);
            zd3Var.d(fArr, yd3.E, new Float[]{fValueOf3, fValueOf4, fValueOf3, fValueOf3, fValueOf4, fValueOf3});
            zd3Var.c = 1800L;
            zd3Var.b(fArr);
            if (Build.VERSION.SDK_INT >= 24) {
                int i = this.J;
                zd3Var.d = i >= 0 ? i : 0;
            }
            return zd3Var.a();
        }
    }

    @Override // defpackage.ae3
    public final void k(yd3... yd3VarArr) {
        if (Build.VERSION.SDK_INT < 24) {
            yd3VarArr[1].f = -900;
        }
    }

    @Override // defpackage.ae3
    public final yd3[] l() {
        return new yd3[]{new a(0), new a(3)};
    }

    @Override // defpackage.ae3, defpackage.yd3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Rect rectA = a(rect);
        super.onBoundsChange(rectA);
        for (int i = 0; i < j(); i++) {
            yd3 yd3VarI = i(i);
            int i2 = rectA.left;
            yd3VarI.f(i2, rectA.top, (rectA.width() / 4) + i2, (rectA.height() / 4) + rectA.top);
        }
    }
}
