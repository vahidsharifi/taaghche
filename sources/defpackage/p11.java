package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes3.dex */
public final class p11 extends ae3 {

    public class a extends rs2 {
        public a() {
            setAlpha(0);
            this.g = -180;
        }

        @Override // defpackage.yd3
        public final ValueAnimator d() {
            float[] fArr = {0.0f, 0.1f, 0.25f, 0.75f, 0.9f, 1.0f};
            zd3 zd3Var = new zd3(this);
            zd3Var.e(fArr, yd3.F, new Integer[]{0, 0, 255, 255, 0, 0});
            zd3Var.e(fArr, yd3.y, new Integer[]{-180, -180, 0, 0, 0, 0});
            zd3Var.e(fArr, yd3.A, new Integer[]{0, 0, 0, 0, 180, 180});
            zd3Var.c = 2400L;
            zd3Var.b = new LinearInterpolator();
            return zd3Var.a();
        }
    }

    @Override // defpackage.ae3
    public final void h(Canvas canvas) {
        Rect rectA = a(getBounds());
        for (int i = 0; i < j(); i++) {
            int iSave = canvas.save();
            canvas.rotate((i * 90) + 45, rectA.centerX(), rectA.centerY());
            i(i).draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // defpackage.ae3
    public final yd3[] l() {
        a[] aVarArr = new a[4];
        for (int i = 0; i < 4; i++) {
            aVarArr[i] = new a();
            if (Build.VERSION.SDK_INT >= 24) {
                aVarArr[i].f = i * 300;
            } else {
                aVarArr[i].f = (i * 300) - 1200;
            }
        }
        return aVarArr;
    }

    @Override // defpackage.ae3, defpackage.yd3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iMin = Math.min(rectA.width(), rectA.height()) / 2;
        int i = rectA.left + iMin + 1;
        int i2 = rectA.top + iMin + 1;
        for (int i3 = 0; i3 < j(); i3++) {
            yd3 yd3VarI = i(i3);
            yd3VarI.f(rectA.left, rectA.top, i, i2);
            Rect rect2 = yd3VarI.p;
            yd3VarI.d = rect2.right;
            yd3VarI.e = rect2.bottom;
        }
    }
}
