package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d93 {
    public static final int[] g = new int[3];
    public static final float[] h = {0.0f, 0.5f, 1.0f};
    public static final int[] i = new int[4];
    public static final float[] j = {0.0f, 0.0f, 0.5f, 1.0f};
    public final Paint a;
    public final Paint b;
    public int c;
    public int d;
    public int e;
    public final Path f = new Path();

    public d93() {
        a(ViewCompat.MEASURED_STATE_MASK);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        new Paint().setColor(this.c);
        this.b = new Paint(paint);
    }

    public final void a(int i2) {
        this.c = ColorUtils.setAlphaComponent(i2, 68);
        this.d = ColorUtils.setAlphaComponent(i2, 20);
        this.e = ColorUtils.setAlphaComponent(i2, 0);
    }
}
