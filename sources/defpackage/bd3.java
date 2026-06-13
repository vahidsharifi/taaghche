package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class bd3 extends gj {
    public final Path A;
    public final hp1 B;

    @Nullable
    public ej<ColorFilter, ColorFilter> C;
    public final RectF x;
    public final ap1 y;
    public final float[] z;

    public bd3(kx1 kx1Var, hp1 hp1Var) {
        super(kx1Var, hp1Var);
        this.x = new RectF();
        ap1 ap1Var = new ap1();
        this.y = ap1Var;
        this.z = new float[8];
        this.A = new Path();
        this.B = hp1Var;
        ap1Var.setAlpha(0);
        ap1Var.setStyle(Paint.Style.FILL);
        ap1Var.setColor(hp1Var.l);
    }

    @Override // defpackage.gj, defpackage.ao0
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        RectF rectF2 = this.x;
        hp1 hp1Var = this.B;
        rectF2.set(0.0f, 0.0f, hp1Var.j, hp1Var.k);
        this.m.mapRect(this.x);
        rectF.set(this.x);
    }

    @Override // defpackage.gj, defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        super.e(t, ux1Var);
        if (t == px1.C) {
            if (ux1Var == null) {
                this.C = null;
            } else {
                this.C = new bt3(ux1Var, null);
            }
        }
    }

    @Override // defpackage.gj
    public final void j(Canvas canvas, Matrix matrix, int i) {
        int iAlpha = Color.alpha(this.B.l);
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((((iAlpha / 255.0f) * (this.v.j == null ? 100 : r1.f().intValue())) / 100.0f) * (i / 255.0f) * 255.0f);
        this.y.setAlpha(iIntValue);
        ej<ColorFilter, ColorFilter> ejVar = this.C;
        if (ejVar != null) {
            this.y.setColorFilter(ejVar.f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.z;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            hp1 hp1Var = this.B;
            float f = hp1Var.j;
            fArr[2] = f;
            fArr[3] = 0.0f;
            fArr[4] = f;
            float f2 = hp1Var.k;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = f2;
            matrix.mapPoints(fArr);
            this.A.reset();
            Path path = this.A;
            float[] fArr2 = this.z;
            path.moveTo(fArr2[0], fArr2[1]);
            Path path2 = this.A;
            float[] fArr3 = this.z;
            path2.lineTo(fArr3[2], fArr3[3]);
            Path path3 = this.A;
            float[] fArr4 = this.z;
            path3.lineTo(fArr4[4], fArr4[5]);
            Path path4 = this.A;
            float[] fArr5 = this.z;
            path4.lineTo(fArr5[6], fArr5[7]);
            Path path5 = this.A;
            float[] fArr6 = this.z;
            path5.lineTo(fArr6[0], fArr6[1]);
            this.A.close();
            canvas.drawPath(this.A, this.y);
        }
    }
}
