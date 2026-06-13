package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.animation.LinearInterpolator;
import com.google.android.exoplayer2.ExoPlayer;

/* JADX INFO: loaded from: classes3.dex */
public final class f00 extends ae3 {

    public class a extends g30 {
        public a() {
            g(0.0f);
        }

        @Override // defpackage.yd3
        public final ValueAnimator d() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            zd3 zd3Var = new zd3(this);
            Float fValueOf = Float.valueOf(0.0f);
            zd3Var.d(fArr, yd3.E, new Float[]{fValueOf, Float.valueOf(1.0f), fValueOf});
            zd3Var.c = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
            zd3Var.b(fArr);
            return zd3Var.a();
        }
    }

    @Override // defpackage.ae3, defpackage.yd3
    public final ValueAnimator d() {
        zd3 zd3Var = new zd3(this);
        zd3Var.e(new float[]{0.0f, 1.0f}, yd3.z, new Integer[]{0, 360});
        zd3Var.c = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        zd3Var.b = new LinearInterpolator();
        return zd3Var.a();
    }

    @Override // defpackage.ae3
    public final void k(yd3... yd3VarArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            yd3VarArr[1].f = 1000;
        } else {
            yd3VarArr[1].f = -1000;
        }
    }

    @Override // defpackage.ae3
    public final yd3[] l() {
        return new yd3[]{new a(), new a()};
    }

    @Override // defpackage.ae3, defpackage.yd3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iWidth = (int) (rectA.width() * 0.6f);
        yd3 yd3VarI = i(0);
        int i = rectA.right;
        int i2 = rectA.top;
        yd3VarI.f(i - iWidth, i2, i, i2 + iWidth);
        yd3 yd3VarI2 = i(1);
        int i3 = rectA.right;
        int i4 = rectA.bottom;
        yd3VarI2.f(i3 - iWidth, i4 - iWidth, i3, i4);
    }
}
