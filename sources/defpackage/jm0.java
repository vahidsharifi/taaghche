package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import com.google.android.exoplayer2.ExoPlayer;

/* JADX INFO: loaded from: classes3.dex */
public final class jm0 extends ae3 {

    public class a extends g30 {
        public a() {
            setAlpha(153);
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
}
