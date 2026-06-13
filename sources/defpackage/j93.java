package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class j93 {
    public final w93[] a = new w93[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final w93 e = new w93();
    public final float[] f = new float[2];
    public final float[] g = new float[2];

    public j93() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new w93();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }
}
