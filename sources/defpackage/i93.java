package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import defpackage.z02;
import java.util.BitSet;

/* JADX INFO: loaded from: classes2.dex */
public final class i93 {
    public final u93[] a = new u93[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final u93 g = new u93();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public boolean l = true;

    public static class a {
        public static final i93 a = new i93();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface b {
    }

    public i93() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new u93();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void a(g93 g93Var, float f, RectF rectF, b bVar, @NonNull Path path) {
        int i;
        path.rewind();
        this.e.rewind();
        this.f.rewind();
        this.f.addRect(rectF, Path.Direction.CW);
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                break;
            }
            na0 na0Var = i2 != 1 ? i2 != 2 ? i2 != 3 ? g93Var.f : g93Var.e : g93Var.h : g93Var.g;
            oa0 oa0Var = i2 != 1 ? i2 != 2 ? i2 != 3 ? g93Var.b : g93Var.a : g93Var.d : g93Var.c;
            u93 u93Var = this.a[i2];
            oa0Var.getClass();
            oa0Var.h(u93Var, f, na0Var.a(rectF));
            int i3 = i2 + 1;
            float f2 = i3 * 90;
            this.b[i2].reset();
            PointF pointF = this.d;
            if (i2 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i2 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i2 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            Matrix matrix = this.b[i2];
            PointF pointF2 = this.d;
            matrix.setTranslate(pointF2.x, pointF2.y);
            this.b[i2].preRotate(f2);
            float[] fArr = this.h;
            u93[] u93VarArr = this.a;
            fArr[0] = u93VarArr[i2].c;
            fArr[1] = u93VarArr[i2].d;
            this.b[i2].mapPoints(fArr);
            this.c[i2].reset();
            Matrix matrix2 = this.c[i2];
            float[] fArr2 = this.h;
            matrix2.setTranslate(fArr2[0], fArr2[1]);
            this.c[i2].preRotate(f2);
            i2 = i3;
        }
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            float[] fArr3 = this.h;
            u93[] u93VarArr2 = this.a;
            fArr3[0] = u93VarArr2[i4].a;
            fArr3[1] = u93VarArr2[i4].b;
            this.b[i4].mapPoints(fArr3);
            if (i4 == 0) {
                float[] fArr4 = this.h;
                path.moveTo(fArr4[0], fArr4[1]);
            } else {
                float[] fArr5 = this.h;
                path.lineTo(fArr5[0], fArr5[1]);
            }
            this.a[i4].c(this.b[i4], path);
            if (bVar != null) {
                u93 u93Var2 = this.a[i4];
                Matrix matrix3 = this.b[i4];
                z02.a aVar = (z02.a) bVar;
                BitSet bitSet = z02.this.d;
                u93Var2.getClass();
                bitSet.set(i4, false);
                z02.this.b[i4] = u93Var2.d(matrix3);
            }
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            float[] fArr6 = this.h;
            u93[] u93VarArr3 = this.a;
            fArr6[0] = u93VarArr3[i4].c;
            fArr6[1] = u93VarArr3[i4].d;
            this.b[i4].mapPoints(fArr6);
            float[] fArr7 = this.i;
            u93[] u93VarArr4 = this.a;
            fArr7[0] = u93VarArr4[i6].a;
            fArr7[1] = u93VarArr4[i6].b;
            this.b[i6].mapPoints(fArr7);
            float f3 = this.h[0];
            float[] fArr8 = this.i;
            float fMax = Math.max(((float) Math.hypot(f3 - fArr8[0], r10[1] - fArr8[1])) - 0.001f, 0.0f);
            float[] fArr9 = this.h;
            u93[] u93VarArr5 = this.a;
            fArr9[0] = u93VarArr5[i4].c;
            fArr9[1] = u93VarArr5[i4].d;
            this.b[i4].mapPoints(fArr9);
            float fAbs = (i4 == 1 || i4 == 3) ? Math.abs(rectF.centerX() - this.h[0]) : Math.abs(rectF.centerY() - this.h[1]);
            this.g.f(0.0f, 0.0f);
            fp0 fp0Var = i4 != 1 ? i4 != 2 ? i4 != 3 ? g93Var.j : g93Var.i : g93Var.l : g93Var.k;
            fp0Var.t(fMax, fAbs, f, this.g);
            this.j.reset();
            this.g.c(this.c[i4], this.j);
            if (this.l && Build.VERSION.SDK_INT >= 19 && (fp0Var.r() || c(this.j, i4) || c(this.j, i6))) {
                Path path2 = this.j;
                path2.op(path2, this.f, Path.Op.DIFFERENCE);
                float[] fArr10 = this.h;
                u93 u93Var3 = this.g;
                fArr10[0] = u93Var3.a;
                fArr10[1] = u93Var3.b;
                this.c[i4].mapPoints(fArr10);
                Path path3 = this.e;
                float[] fArr11 = this.h;
                path3.moveTo(fArr11[0], fArr11[1]);
                this.g.c(this.c[i4], this.e);
            } else {
                this.g.c(this.c[i4], path);
            }
            if (bVar != null) {
                u93 u93Var4 = this.g;
                Matrix matrix4 = this.c[i4];
                z02.a aVar2 = (z02.a) bVar;
                u93Var4.getClass();
                z02.this.d.set(i4 + 4, false);
                z02.this.c[i4] = u93Var4.d(matrix4);
            }
            i4 = i5;
        }
        path.close();
        this.e.close();
        if (Build.VERSION.SDK_INT < 19 || this.e.isEmpty()) {
            return;
        }
        path.op(this.e, Path.Op.UNION);
    }

    public final void b(g93 g93Var, float f, RectF rectF, @NonNull Path path) {
        a(g93Var, f, rectF, null, path);
    }

    @RequiresApi(19)
    public final boolean c(Path path, int i) {
        this.k.reset();
        this.a[i].c(this.b[i], this.k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.k.computeBounds(rectF, true);
        path.op(this.k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
