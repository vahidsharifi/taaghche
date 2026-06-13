package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class ex0 extends d30 {

    public class a extends g30 {
        public a() {
            setAlpha(0);
        }

        @Override // defpackage.yd3
        public final ValueAnimator d() {
            float[] fArr = {0.0f, 0.39f, 0.4f, 1.0f};
            zd3 zd3Var = new zd3(this);
            zd3Var.e(fArr, yd3.F, new Integer[]{0, 0, 255, 0});
            zd3Var.c = 1200L;
            zd3Var.b(fArr);
            return zd3Var.a();
        }
    }

    @Override // defpackage.ae3
    public final yd3[] l() {
        a[] aVarArr = new a[12];
        for (int i = 0; i < 12; i++) {
            aVarArr[i] = new a();
            if (Build.VERSION.SDK_INT >= 24) {
                aVarArr[i].f = i * 100;
            } else {
                aVarArr[i].f = (i * 100) - 1200;
            }
        }
        return aVarArr;
    }
}
