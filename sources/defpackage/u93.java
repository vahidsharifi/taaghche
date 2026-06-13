package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class u93 {

    @Deprecated
    public float a;

    @Deprecated
    public float b;

    @Deprecated
    public float c;

    @Deprecated
    public float d;

    @Deprecated
    public float e;

    @Deprecated
    public float f;
    public final List<f> g = new ArrayList();
    public final List<g> h = new ArrayList();

    public class a extends g {
        public final /* synthetic */ List b;
        public final /* synthetic */ Matrix c;

        public a(List list, Matrix matrix) {
            this.b = list;
            this.c = matrix;
        }

        @Override // u93.g
        public final void a(Matrix matrix, c93 c93Var, int i, Canvas canvas) {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.c, c93Var, i, canvas);
            }
        }
    }

    public static class b extends g {
        public final d b;

        public b(d dVar) {
            this.b = dVar;
        }

        @Override // u93.g
        public final void a(Matrix matrix, @NonNull c93 c93Var, int i, @NonNull Canvas canvas) {
            d dVar = this.b;
            float f = dVar.f;
            float f2 = dVar.g;
            d dVar2 = this.b;
            RectF rectF = new RectF(dVar2.b, dVar2.c, dVar2.d, dVar2.e);
            boolean z = f2 < 0.0f;
            Path path = c93Var.g;
            if (z) {
                int[] iArr = c93.k;
                iArr[0] = 0;
                iArr[1] = c93Var.f;
                iArr[2] = c93Var.e;
                iArr[3] = c93Var.d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f, f2);
                path.close();
                float f3 = -i;
                rectF.inset(f3, f3);
                int[] iArr2 = c93.k;
                iArr2[0] = 0;
                iArr2[1] = c93Var.d;
                iArr2[2] = c93Var.e;
                iArr2[3] = c93Var.f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f4 = 1.0f - (i / fWidth);
            float[] fArr = c93.l;
            fArr[1] = f4;
            fArr[2] = ((1.0f - f4) / 2.0f) + f4;
            c93Var.b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, c93.k, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF.height() / rectF.width());
            if (!z) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, c93Var.h);
            }
            canvas.drawArc(rectF, f, f2, true, c93Var.b);
            canvas.restore();
        }
    }

    public static class c extends g {
        public final e b;
        public final float c;
        public final float d;

        public c(e eVar, float f, float f2) {
            this.b = eVar;
            this.c = f;
            this.d = f2;
        }

        @Override // u93.g
        public final void a(Matrix matrix, @NonNull c93 c93Var, int i, @NonNull Canvas canvas) {
            e eVar = this.b;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(eVar.c - this.d, eVar.b - this.c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.c, this.d);
            matrix2.preRotate(b());
            c93Var.getClass();
            rectF.bottom += i;
            rectF.offset(0.0f, -i);
            int[] iArr = c93.i;
            iArr[0] = c93Var.f;
            iArr[1] = c93Var.e;
            iArr[2] = c93Var.d;
            Paint paint = c93Var.c;
            float f = rectF.left;
            paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, c93.j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, c93Var.c);
            canvas.restore();
        }

        public final float b() {
            e eVar = this.b;
            return (float) Math.toDegrees(Math.atan((eVar.c - this.d) / (eVar.b - this.c)));
        }
    }

    public static class d extends f {
        public static final RectF h = new RectF();

        @Deprecated
        public float b;

        @Deprecated
        public float c;

        @Deprecated
        public float d;

        @Deprecated
        public float e;

        @Deprecated
        public float f;

        @Deprecated
        public float g;

        public d(float f, float f2, float f3, float f4) {
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
        }

        @Override // u93.f
        public final void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = h;
            rectF.set(this.b, this.c, this.d, this.e);
            path.arcTo(rectF, this.f, this.g, false);
            path.transform(matrix);
        }
    }

    public static class e extends f {
        public float b;
        public float c;

        @Override // u93.f
        public final void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.b, this.c);
            path.transform(matrix);
        }
    }

    public static abstract class f {
        public final Matrix a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class g {
        public static final Matrix a = new Matrix();

        public abstract void a(Matrix matrix, c93 c93Var, int i, Canvas canvas);
    }

    public u93() {
        f(0.0f, 0.0f);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        d dVar = new d(f2, f3, f4, f5);
        dVar.f = f6;
        dVar.g = f7;
        this.g.add(dVar);
        b bVar = new b(dVar);
        float f8 = f6 + f7;
        boolean z = f7 < 0.0f;
        if (z) {
            f6 = (f6 + 180.0f) % 360.0f;
        }
        float f9 = z ? (180.0f + f8) % 360.0f : f8;
        b(f6);
        this.h.add(bVar);
        this.e = f9;
        double d2 = f8;
        this.c = (((f4 - f2) / 2.0f) * ((float) Math.cos(Math.toRadians(d2)))) + ((f2 + f4) * 0.5f);
        this.d = (((f5 - f3) / 2.0f) * ((float) Math.sin(Math.toRadians(d2)))) + ((f3 + f5) * 0.5f);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void b(float f2) {
        float f3 = this.e;
        if (f3 == f2) {
            return;
        }
        float f4 = ((f2 - f3) + 360.0f) % 360.0f;
        if (f4 > 180.0f) {
            return;
        }
        float f5 = this.c;
        float f6 = this.d;
        d dVar = new d(f5, f6, f5, f6);
        dVar.f = this.e;
        dVar.g = f4;
        this.h.add(new b(dVar));
        this.e = f2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<u93$f>] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<u93$f>] */
    public final void c(Matrix matrix, Path path) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            ((f) this.g.get(i)).a(matrix, path);
        }
    }

    @NonNull
    public final g d(Matrix matrix) {
        b(this.f);
        return new a(new ArrayList(this.h), new Matrix(matrix));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void e(float f2, float f3) {
        e eVar = new e();
        eVar.b = f2;
        eVar.c = f3;
        this.g.add(eVar);
        c cVar = new c(eVar, this.c, this.d);
        float fB = cVar.b() + 270.0f;
        float fB2 = cVar.b() + 270.0f;
        b(fB);
        this.h.add(cVar);
        this.e = fB2;
        this.c = f2;
        this.d = f3;
    }

    public final void f(float f2, float f3) {
        g(f2, f3, 270.0f, 0.0f);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<u93$f>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList, java.util.List<u93$g>] */
    public final void g(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.b = f3;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = (f4 + f5) % 360.0f;
        this.g.clear();
        this.h.clear();
    }
}
