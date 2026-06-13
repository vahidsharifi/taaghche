package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ae3 extends yd3 {
    public yd3[] G;
    public int H;

    public ae3() {
        yd3[] yd3VarArrL = l();
        this.G = yd3VarArrL;
        if (yd3VarArrL != null) {
            for (yd3 yd3Var : yd3VarArrL) {
                yd3Var.setCallback(this);
            }
        }
        k(this.G);
    }

    @Override // defpackage.yd3
    public final void b(Canvas canvas) {
    }

    @Override // defpackage.yd3
    public final int c() {
        return this.H;
    }

    @Override // defpackage.yd3
    public ValueAnimator d() {
        return null;
    }

    @Override // defpackage.yd3, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        h(canvas);
    }

    @Override // defpackage.yd3
    public final void e(int i) {
        this.H = i;
        for (int i2 = 0; i2 < j(); i2++) {
            i(i2).e(i);
        }
    }

    public void h(Canvas canvas) {
        yd3[] yd3VarArr = this.G;
        if (yd3VarArr != null) {
            for (yd3 yd3Var : yd3VarArr) {
                int iSave = canvas.save();
                yd3Var.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
    }

    public final yd3 i(int i) {
        yd3[] yd3VarArr = this.G;
        if (yd3VarArr == null) {
            return null;
        }
        return yd3VarArr[i];
    }

    @Override // defpackage.yd3, android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return l.g(this.G) || super.isRunning();
    }

    public final int j() {
        yd3[] yd3VarArr = this.G;
        if (yd3VarArr == null) {
            return 0;
        }
        return yd3VarArr.length;
    }

    public void k(yd3... yd3VarArr) {
    }

    public abstract yd3[] l();

    @Override // defpackage.yd3, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        for (yd3 yd3Var : this.G) {
            yd3Var.setBounds(rect);
        }
    }

    @Override // defpackage.yd3, android.graphics.drawable.Animatable
    public final void start() {
        super.start();
        l.i(this.G);
    }

    @Override // defpackage.yd3, android.graphics.drawable.Animatable
    public final void stop() {
        super.stop();
        l.j(this.G);
    }
}
