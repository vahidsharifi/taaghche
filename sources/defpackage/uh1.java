package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import defpackage.bk;

/* JADX INFO: loaded from: classes2.dex */
public final class uh1<S extends bk> extends yn0 {
    public bo0<S> l;
    public th1<ObjectAnimator> m;

    public uh1(@NonNull Context context, @NonNull bk bkVar, @NonNull bo0<S> bo0Var, @NonNull th1<ObjectAnimator> th1Var) {
        super(context, bkVar);
        this.l = bo0Var;
        bo0Var.b = this;
        this.m = th1Var;
        th1Var.a = this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        bo0<S> bo0Var = this.l;
        float fB = b();
        bo0Var.a.a();
        bo0Var.a(canvas, fB);
        this.l.c(canvas, this.i);
        int i = 0;
        while (true) {
            th1<ObjectAnimator> th1Var = this.m;
            int[] iArr = th1Var.c;
            if (i >= iArr.length) {
                canvas.restore();
                return;
            }
            bo0<S> bo0Var2 = this.l;
            Paint paint = this.i;
            float[] fArr = th1Var.b;
            int i2 = i * 2;
            bo0Var2.b(canvas, paint, fArr[i2], fArr[i2 + 1], iArr[i]);
            i++;
        }
    }

    @Override // defpackage.yn0
    public final boolean g(boolean z, boolean z2, boolean z3) {
        boolean zG = super.g(z, z2, z3);
        if (!isRunning()) {
            this.m.a();
        }
        float fA = this.c.a(this.a.getContentResolver());
        if (z && (z3 || (Build.VERSION.SDK_INT <= 21 && fA > 0.0f))) {
            this.m.e();
        }
        return zG;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.l.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.l.e();
    }
}
