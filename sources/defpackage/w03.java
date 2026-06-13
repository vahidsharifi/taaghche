package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.util.Base64;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.pt;
import defpackage.v03;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public final class w03 {
    public static HashSet<String> k;
    public Canvas a;
    public v03.a b;
    public boolean c;
    public v03 d;
    public g e;
    public Stack<g> f;
    public Stack<v03.h0> g;
    public Stack<Matrix> h;
    public Stack<Canvas> i;
    public Stack<Bitmap> j;

    public class a implements v03.v {
        public float b;
        public float c;
        public boolean h;
        public List<b> a = new ArrayList();
        public b d = null;
        public boolean e = false;
        public boolean f = true;
        public int g = -1;

        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<w03$b>] */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList, java.util.List<w03$b>] */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList, java.util.List<w03$b>] */
        public a(v03.u uVar) {
            if (uVar == null) {
                return;
            }
            uVar.h(this);
            if (this.h) {
                this.d.b((b) this.a.get(this.g));
                this.a.set(this.g, this.d);
                this.h = false;
            }
            b bVar = this.d;
            if (bVar != null) {
                this.a.add(bVar);
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<w03$b>] */
        @Override // v03.v
        public final void a(float f, float f2, float f3, float f4) {
            this.d.a(f, f2);
            this.a.add(this.d);
            this.d = new b(f3, f4, f3 - f, f4 - f2);
            this.h = false;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<w03$b>] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<w03$b>] */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<w03$b>] */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList, java.util.List<w03$b>] */
        @Override // v03.v
        public final void b(float f, float f2) {
            if (this.h) {
                this.d.b((b) this.a.get(this.g));
                this.a.set(this.g, this.d);
                this.h = false;
            }
            b bVar = this.d;
            if (bVar != null) {
                this.a.add(bVar);
            }
            this.b = f;
            this.c = f2;
            this.d = new b(f, f2, 0.0f, 0.0f);
            this.g = this.a.size();
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList, java.util.List<w03$b>] */
        @Override // v03.v
        public final void c(float f, float f2, float f3, float f4, float f5, float f6) {
            if (this.f || this.e) {
                this.d.a(f, f2);
                this.a.add(this.d);
                this.e = false;
            }
            this.d = new b(f5, f6, f5 - f3, f6 - f4);
            this.h = false;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<w03$b>] */
        @Override // v03.v
        public final void close() {
            this.a.add(this.d);
            e(this.b, this.c);
            this.h = true;
        }

        @Override // v03.v
        public final void d(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            this.e = true;
            this.f = false;
            b bVar = this.d;
            w03.a(bVar.a, bVar.b, f, f2, f3, z, z2, f4, f5, this);
            this.f = true;
            this.h = false;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<w03$b>] */
        @Override // v03.v
        public final void e(float f, float f2) {
            this.d.a(f, f2);
            this.a.add(this.d);
            b bVar = this.d;
            this.d = new b(f, f2, f - bVar.a, f2 - bVar.b);
            this.h = false;
        }
    }

    public class b {
        public float a;
        public float b;
        public float c;
        public float d;

        public b(float f, float f2, float f3, float f4) {
            this.c = 0.0f;
            this.d = 0.0f;
            this.a = f;
            this.b = f2;
            double dSqrt = Math.sqrt((f4 * f4) + (f3 * f3));
            if (dSqrt != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double d = f3;
                Double.isNaN(d);
                Double.isNaN(d);
                this.c = (float) (d / dSqrt);
                double d2 = f4;
                Double.isNaN(d2);
                Double.isNaN(d2);
                this.d = (float) (d2 / dSqrt);
            }
        }

        public final void a(float f, float f2) {
            float f3 = f - this.a;
            float f4 = f2 - this.b;
            double dSqrt = Math.sqrt((f4 * f4) + (f3 * f3));
            if (dSqrt != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                float f5 = this.c;
                double d = f3;
                Double.isNaN(d);
                this.c = f5 + ((float) (d / dSqrt));
                float f6 = this.d;
                double d2 = f4;
                Double.isNaN(d2);
                this.d = f6 + ((float) (d2 / dSqrt));
            }
        }

        public final void b(b bVar) {
            this.c += bVar.c;
            this.d += bVar.d;
        }

        public final String toString() {
            StringBuilder sbA = p12.a("(");
            sbA.append(this.a);
            sbA.append(",");
            sbA.append(this.b);
            sbA.append(" ");
            sbA.append(this.c);
            sbA.append(",");
            sbA.append(this.d);
            sbA.append(")");
            return sbA.toString();
        }
    }

    public class c implements v03.v {
        public Path a = new Path();
        public float b;
        public float c;

        public c(v03.u uVar) {
            if (uVar == null) {
                return;
            }
            uVar.h(this);
        }

        @Override // v03.v
        public final void a(float f, float f2, float f3, float f4) {
            this.a.quadTo(f, f2, f3, f4);
            this.b = f3;
            this.c = f4;
        }

        @Override // v03.v
        public final void b(float f, float f2) {
            this.a.moveTo(f, f2);
            this.b = f;
            this.c = f2;
        }

        @Override // v03.v
        public final void c(float f, float f2, float f3, float f4, float f5, float f6) {
            this.a.cubicTo(f, f2, f3, f4, f5, f6);
            this.b = f5;
            this.c = f6;
        }

        @Override // v03.v
        public final void close() {
            this.a.close();
        }

        @Override // v03.v
        public final void d(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            w03.a(this.b, this.c, f, f2, f3, z, z2, f4, f5, this);
            this.b = f4;
            this.c = f5;
        }

        @Override // v03.v
        public final void e(float f, float f2) {
            this.a.lineTo(f, f2);
            this.b = f;
            this.c = f2;
        }
    }

    public class d extends e {
        public Path d;

        public d(Path path, float f) {
            super(f, 0.0f);
            this.d = path;
        }

        @Override // w03.e, w03.i
        public final void b(String str) {
            if (w03.this.U()) {
                w03 w03Var = w03.this;
                g gVar = w03Var.e;
                if (gVar.b) {
                    w03Var.a.drawTextOnPath(str, this.d, this.a, this.b, gVar.d);
                }
                w03 w03Var2 = w03.this;
                g gVar2 = w03Var2.e;
                if (gVar2.c) {
                    w03Var2.a.drawTextOnPath(str, this.d, this.a, this.b, gVar2.e);
                }
            }
            this.a = w03.this.e.d.measureText(str) + this.a;
        }
    }

    public class e extends i {
        public float a;
        public float b;

        public e(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        @Override // w03.i
        public void b(String str) {
            if (w03.this.U()) {
                w03 w03Var = w03.this;
                g gVar = w03Var.e;
                if (gVar.b) {
                    w03Var.a.drawText(str, this.a, this.b, gVar.d);
                }
                w03 w03Var2 = w03.this;
                g gVar2 = w03Var2.e;
                if (gVar2.c) {
                    w03Var2.a.drawText(str, this.a, this.b, gVar2.e);
                }
            }
            this.a = w03.this.e.d.measureText(str) + this.a;
        }
    }

    public class f extends i {
        public float a;
        public float b;
        public Path c;

        public f(float f, float f2, Path path) {
            this.a = f;
            this.b = f2;
            this.c = path;
        }

        @Override // w03.i
        public final boolean a(v03.w0 w0Var) {
            if (!(w0Var instanceof v03.x0)) {
                return true;
            }
            String.format("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // w03.i
        public final void b(String str) {
            if (w03.this.U()) {
                Path path = new Path();
                w03.this.e.d.getTextPath(str, 0, str.length(), this.a, this.b, path);
                this.c.addPath(path);
            }
            this.a = w03.this.e.d.measureText(str) + this.a;
        }
    }

    public class g implements Cloneable {
        public v03.c0 a;
        public boolean b;
        public boolean c;
        public Paint d;
        public Paint e;
        public v03.a f;
        public v03.a g;
        public boolean h;
        public boolean i;

        public g() {
            Paint paint = new Paint();
            this.d = paint;
            paint.setFlags(385);
            this.d.setStyle(Paint.Style.FILL);
            this.d.setTypeface(Typeface.DEFAULT);
            Paint paint2 = new Paint();
            this.e = paint2;
            paint2.setFlags(385);
            this.e.setStyle(Paint.Style.STROKE);
            this.e.setTypeface(Typeface.DEFAULT);
            this.a = v03.c0.b();
        }

        public final Object clone() {
            try {
                g gVar = (g) super.clone();
                gVar.a = (v03.c0) this.a.clone();
                gVar.d = new Paint(this.d);
                gVar.e = new Paint(this.e);
                return gVar;
            } catch (CloneNotSupportedException e) {
                throw new InternalError(e.toString());
            }
        }
    }

    public class h extends i {
        public float a;
        public float b;
        public RectF c = new RectF();

        public h(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        @Override // w03.i
        public final boolean a(v03.w0 w0Var) {
            if (!(w0Var instanceof v03.x0)) {
                return true;
            }
            v03.x0 x0Var = (v03.x0) w0Var;
            v03.l0 l0VarF = w0Var.a.f(x0Var.n);
            if (l0VarF == null) {
                String.format("TextPath path reference '%s' not found", x0Var.n);
                return false;
            }
            v03.t tVar = (v03.t) l0VarF;
            Path path = new c(tVar.o).a;
            Matrix matrix = tVar.n;
            if (matrix != null) {
                path.transform(matrix);
            }
            RectF rectF = new RectF();
            path.computeBounds(rectF, true);
            this.c.union(rectF);
            return false;
        }

        @Override // w03.i
        public final void b(String str) {
            if (w03.this.U()) {
                Rect rect = new Rect();
                w03.this.e.d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.a, this.b);
                this.c.union(rectF);
            }
            this.a = w03.this.e.d.measureText(str) + this.a;
        }
    }

    public abstract class i {
        public boolean a(v03.w0 w0Var) {
            return true;
        }

        public abstract void b(String str);
    }

    public class j extends i {
        public float a = 0.0f;

        public j() {
        }

        @Override // w03.i
        public final void b(String str) {
            this.a = w03.this.e.d.measureText(str) + this.a;
        }
    }

    public w03(Canvas canvas, v03.a aVar) {
        this.a = canvas;
        this.b = aVar;
    }

    public static void a(float f2, float f3, float f4, float f5, float f6, boolean z, boolean z2, float f7, float f8, v03.v vVar) {
        float f9;
        float f10;
        v03.v vVar2;
        double d2;
        if (f2 == f7 && f3 == f8) {
            return;
        }
        if (f4 == 0.0f) {
            f9 = f7;
            f10 = f8;
            vVar2 = vVar;
        } else {
            if (f5 != 0.0f) {
                float fAbs = Math.abs(f4);
                float fAbs2 = Math.abs(f5);
                double d3 = f6;
                Double.isNaN(d3);
                Double.isNaN(d3);
                double radians = (float) Math.toRadians(d3 % 360.0d);
                double dCos = Math.cos(radians);
                double dSin = Math.sin(radians);
                double d4 = f2 - f7;
                Double.isNaN(d4);
                Double.isNaN(d4);
                double d5 = d4 / 2.0d;
                double d6 = f3 - f8;
                Double.isNaN(d6);
                Double.isNaN(d6);
                double d7 = d6 / 2.0d;
                double d8 = (dSin * d7) + (dCos * d5);
                double d9 = (d7 * dCos) + ((-dSin) * d5);
                double d10 = fAbs * fAbs;
                double d11 = fAbs2 * fAbs2;
                double d12 = d8 * d8;
                double d13 = d9 * d9;
                Double.isNaN(d10);
                Double.isNaN(d10);
                Double.isNaN(d11);
                Double.isNaN(d11);
                double d14 = (d13 / d11) + (d12 / d10);
                if (d14 > 1.0d) {
                    fAbs *= (float) Math.sqrt(d14);
                    fAbs2 *= (float) Math.sqrt(d14);
                    d10 = fAbs * fAbs;
                    d11 = fAbs2 * fAbs2;
                }
                double d15 = z == z2 ? -1.0d : 1.0d;
                double d16 = d10 * d11;
                double d17 = d10 * d13;
                double d18 = d11 * d12;
                double d19 = ((d16 - d17) - d18) / (d17 + d18);
                if (d19 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    d19 = 0.0d;
                }
                double dSqrt = Math.sqrt(d19) * d15;
                double d20 = fAbs;
                Double.isNaN(d20);
                Double.isNaN(d20);
                double d21 = fAbs2;
                Double.isNaN(d21);
                Double.isNaN(d21);
                double d22 = ((d20 * d9) / d21) * dSqrt;
                Double.isNaN(d21);
                Double.isNaN(d21);
                Double.isNaN(d20);
                Double.isNaN(d20);
                float f11 = fAbs;
                float f12 = fAbs2;
                double d23 = dSqrt * (-((d21 * d8) / d20));
                double d24 = f2 + f7;
                Double.isNaN(d24);
                Double.isNaN(d24);
                double d25 = f3 + f8;
                Double.isNaN(d25);
                Double.isNaN(d25);
                double d26 = ((dCos * d22) - (dSin * d23)) + (d24 / 2.0d);
                double d27 = (dCos * d23) + (dSin * d22) + (d25 / 2.0d);
                Double.isNaN(d20);
                Double.isNaN(d20);
                double d28 = (d8 - d22) / d20;
                Double.isNaN(d21);
                Double.isNaN(d21);
                double d29 = (d9 - d23) / d21;
                Double.isNaN(d20);
                Double.isNaN(d20);
                double d30 = ((-d8) - d22) / d20;
                Double.isNaN(d21);
                Double.isNaN(d21);
                double d31 = ((-d9) - d23) / d21;
                double d32 = (d29 * d29) + (d28 * d28);
                double degrees = Math.toDegrees(Math.acos(d28 / Math.sqrt(d32)) * (d29 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d));
                double degrees2 = Math.toDegrees(Math.acos(((d29 * d31) + (d28 * d30)) / Math.sqrt(((d31 * d31) + (d30 * d30)) * d32)) * ((d28 * d31) - (d29 * d30) >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1.0d : -1.0d));
                if (z2 || degrees2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    d2 = 360.0d;
                    if (z2 && degrees2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        degrees2 += 360.0d;
                    }
                } else {
                    d2 = 360.0d;
                    degrees2 -= 360.0d;
                }
                double d33 = degrees2 % d2;
                int iCeil = (int) Math.ceil(Math.abs(d33) / 90.0d);
                double radians2 = Math.toRadians(degrees % d2);
                double radians3 = Math.toRadians(d33);
                double d34 = iCeil;
                Double.isNaN(d34);
                Double.isNaN(d34);
                Double.isNaN(d34);
                float f13 = (float) (radians3 / d34);
                double d35 = f13;
                Double.isNaN(d35);
                Double.isNaN(d35);
                Double.isNaN(d35);
                double d36 = d35 / 2.0d;
                double dSin2 = (Math.sin(d36) * 1.3333333333333333d) / (Math.cos(d36) + 1.0d);
                int i2 = iCeil * 6;
                float[] fArr = new float[i2];
                int i3 = 0;
                int i4 = 0;
                while (i3 < iCeil) {
                    float f14 = f13;
                    double d37 = i3 * f13;
                    Double.isNaN(d37);
                    Double.isNaN(d37);
                    Double.isNaN(d37);
                    double d38 = d37 + radians2;
                    double dCos2 = Math.cos(d38);
                    double dSin3 = Math.sin(d38);
                    int i5 = i4 + 1;
                    double d39 = radians2;
                    fArr[i4] = (float) (dCos2 - (dSin2 * dSin3));
                    int i6 = i5 + 1;
                    double d40 = d27;
                    fArr[i5] = (float) ((dCos2 * dSin2) + dSin3);
                    Double.isNaN(d35);
                    Double.isNaN(d35);
                    Double.isNaN(d35);
                    double d41 = d38 + d35;
                    double dCos3 = Math.cos(d41);
                    double dSin4 = Math.sin(d41);
                    int i7 = i6 + 1;
                    fArr[i6] = (float) ((dSin2 * dSin4) + dCos3);
                    int i8 = i7 + 1;
                    fArr[i7] = (float) (dSin4 - (dSin2 * dCos3));
                    int i9 = i8 + 1;
                    fArr[i8] = (float) dCos3;
                    i4 = i9 + 1;
                    fArr[i9] = (float) dSin4;
                    i3++;
                    i2 = i2;
                    radians2 = d39;
                    f13 = f14;
                    d35 = d35;
                    d27 = d40;
                }
                int i10 = i2;
                Matrix matrix = new Matrix();
                matrix.postScale(f11, f12);
                matrix.postRotate(f6);
                matrix.postTranslate((float) d26, (float) d27);
                matrix.mapPoints(fArr);
                fArr[i10 - 2] = f7;
                fArr[i10 - 1] = f8;
                for (int i11 = 0; i11 < i10; i11 += 6) {
                    vVar.c(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3], fArr[i11 + 4], fArr[i11 + 5]);
                }
                return;
            }
            vVar2 = vVar;
            f9 = f7;
            f10 = f8;
        }
        vVar2.e(f9, f10);
    }

    public final Path A(v03.c cVar) {
        v03.n nVar = cVar.o;
        float fD = nVar != null ? nVar.d(this) : 0.0f;
        v03.n nVar2 = cVar.p;
        float fE = nVar2 != null ? nVar2.e(this) : 0.0f;
        float fB = cVar.q.b(this);
        float f2 = fD - fB;
        float f3 = fE - fB;
        float f4 = fD + fB;
        float f5 = fE + fB;
        if (cVar.h == null) {
            float f6 = 2.0f * fB;
            cVar.h = new v03.a(f2, f3, f6, f6);
        }
        float f7 = 0.5522848f * fB;
        Path path = new Path();
        path.moveTo(fD, f3);
        float f8 = fD + f7;
        float f9 = fE - f7;
        path.cubicTo(f8, f3, f4, f9, f4, fE);
        float f10 = fE + f7;
        path.cubicTo(f4, f10, f8, f5, fD, f5);
        float f11 = fD - f7;
        path.cubicTo(f11, f5, f2, f10, f2, fE);
        path.cubicTo(f2, f9, f11, f3, fD, f3);
        path.close();
        return path;
    }

    public final Path B(v03.h hVar) {
        v03.n nVar = hVar.o;
        float fD = nVar != null ? nVar.d(this) : 0.0f;
        v03.n nVar2 = hVar.p;
        float fE = nVar2 != null ? nVar2.e(this) : 0.0f;
        float fD2 = hVar.q.d(this);
        float fE2 = hVar.r.e(this);
        float f2 = fD - fD2;
        float f3 = fE - fE2;
        float f4 = fD + fD2;
        float f5 = fE + fE2;
        if (hVar.h == null) {
            hVar.h = new v03.a(f2, f3, fD2 * 2.0f, 2.0f * fE2);
        }
        float f6 = fD2 * 0.5522848f;
        float f7 = 0.5522848f * fE2;
        Path path = new Path();
        path.moveTo(fD, f3);
        float f8 = fD + f6;
        float f9 = fE - f7;
        path.cubicTo(f8, f3, f4, f9, f4, fE);
        float f10 = f7 + fE;
        path.cubicTo(f4, f10, f8, f5, fD, f5);
        float f11 = fD - f6;
        path.cubicTo(f11, f5, f2, f10, f2, fE);
        path.cubicTo(f2, f9, f11, f3, fD, f3);
        path.close();
        return path;
    }

    public final Path C(v03.x xVar) {
        Path path = new Path();
        float[] fArr = xVar.o;
        path.moveTo(fArr[0], fArr[1]);
        int i2 = 2;
        while (true) {
            float[] fArr2 = xVar.o;
            if (i2 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i2], fArr2[i2 + 1]);
            i2 += 2;
        }
        if (xVar instanceof v03.y) {
            path.close();
        }
        if (xVar.h == null) {
            xVar.h = c(path);
        }
        path.setFillType(x());
        return path;
    }

    public final Path D(v03.z zVar) {
        float fD;
        float fE;
        Path path;
        v03.n nVar = zVar.s;
        if (nVar == null && zVar.t == null) {
            fD = 0.0f;
            fE = 0.0f;
        } else {
            if (nVar == null) {
                fD = zVar.t.e(this);
            } else if (zVar.t == null) {
                fD = nVar.d(this);
            } else {
                fD = nVar.d(this);
                fE = zVar.t.e(this);
            }
            fE = fD;
        }
        float fMin = Math.min(fD, zVar.q.d(this) / 2.0f);
        float fMin2 = Math.min(fE, zVar.r.e(this) / 2.0f);
        v03.n nVar2 = zVar.o;
        float fD2 = nVar2 != null ? nVar2.d(this) : 0.0f;
        v03.n nVar3 = zVar.p;
        float fE2 = nVar3 != null ? nVar3.e(this) : 0.0f;
        float fD3 = zVar.q.d(this);
        float fE3 = zVar.r.e(this);
        if (zVar.h == null) {
            zVar.h = new v03.a(fD2, fE2, fD3, fE3);
        }
        float f2 = fD2 + fD3;
        float f3 = fE2 + fE3;
        Path path2 = new Path();
        if (fMin == 0.0f || fMin2 == 0.0f) {
            path = path2;
            path.moveTo(fD2, fE2);
            path.lineTo(f2, fE2);
            path.lineTo(f2, f3);
            path.lineTo(fD2, f3);
            path.lineTo(fD2, fE2);
        } else {
            float f4 = fMin * 0.5522848f;
            float f5 = 0.5522848f * fMin2;
            float f6 = fE2 + fMin2;
            path2.moveTo(fD2, f6);
            float f7 = f6 - f5;
            float f8 = fD2 + fMin;
            float f9 = f8 - f4;
            path2.cubicTo(fD2, f7, f9, fE2, f8, fE2);
            float f10 = f2 - fMin;
            path2.lineTo(f10, fE2);
            float f11 = f10 + f4;
            path2.cubicTo(f11, fE2, f2, f7, f2, f6);
            float f12 = f3 - fMin2;
            path2.lineTo(f2, f12);
            float f13 = f12 + f5;
            path = path2;
            path2.cubicTo(f2, f13, f11, f3, f10, f3);
            path.lineTo(f8, f3);
            path.cubicTo(f9, f3, fD2, f13, fD2, f12);
            path.lineTo(fD2, f6);
        }
        path.close();
        return path;
    }

    public final void E(v03.i0 i0Var) {
        float fD;
        float fE;
        g gVar = this.e;
        String str = gVar.a.L;
        if (str != null && gVar.i) {
            v03.l0 l0VarF = this.d.f(str);
            o();
            v03.q qVar = (v03.q) l0VarF;
            Boolean bool = qVar.n;
            boolean z = true;
            if (bool != null && bool.booleanValue()) {
                v03.n nVar = qVar.r;
                fD = nVar != null ? nVar.d(this) : i0Var.h.c;
                v03.n nVar2 = qVar.s;
                fE = nVar2 != null ? nVar2.e(this) : i0Var.h.d;
                v03.n nVar3 = qVar.p;
                if (nVar3 != null) {
                    nVar3.d(this);
                } else {
                    float f2 = i0Var.h.a;
                }
                v03.n nVar4 = qVar.q;
                if (nVar4 != null) {
                    nVar4.e(this);
                } else {
                    float f3 = i0Var.h.b;
                }
            } else {
                v03.n nVar5 = qVar.p;
                if (nVar5 != null) {
                    nVar5.c(this, 1.0f);
                }
                v03.n nVar6 = qVar.q;
                if (nVar6 != null) {
                    nVar6.c(this, 1.0f);
                }
                v03.n nVar7 = qVar.r;
                float fC = nVar7 != null ? nVar7.c(this, 1.0f) : 1.2f;
                v03.n nVar8 = qVar.s;
                float fC2 = nVar8 != null ? nVar8.c(this, 1.0f) : 1.2f;
                v03.a aVar = i0Var.h;
                float f4 = aVar.a;
                fD = fC * aVar.c;
                fE = fC2 * aVar.d;
            }
            if (fD != 0.0f && fE != 0.0f) {
                O();
                g gVarU = u(qVar);
                this.e = gVarU;
                gVarU.a.m = 1.0f;
                Boolean bool2 = qVar.o;
                if (bool2 != null && !bool2.booleanValue()) {
                    z = false;
                }
                if (!z) {
                    Canvas canvas = this.a;
                    v03.a aVar2 = i0Var.h;
                    canvas.translate(aVar2.a, aVar2.b);
                    Canvas canvas2 = this.a;
                    v03.a aVar3 = i0Var.h;
                    canvas2.scale(aVar3.c, aVar3.d);
                }
                I(qVar, false);
                N();
            }
            Bitmap bitmapPop = this.j.pop();
            Bitmap bitmapPop2 = this.j.pop();
            int width = bitmapPop.getWidth();
            int height = bitmapPop.getHeight();
            int[] iArr = new int[width];
            int[] iArr2 = new int[width];
            int i2 = 0;
            while (i2 < height) {
                int i3 = i2;
                bitmapPop.getPixels(iArr, 0, width, 0, i2, width, 1);
                bitmapPop2.getPixels(iArr2, 0, width, 0, i3, width, 1);
                for (int i4 = 0; i4 < width; i4++) {
                    int i5 = iArr[i4];
                    int i6 = i5 & 255;
                    int i7 = (i5 >> 8) & 255;
                    int i8 = (i5 >> 16) & 255;
                    int i9 = (i5 >> 24) & 255;
                    if (i9 == 0) {
                        iArr2[i4] = 0;
                    } else {
                        int i10 = (((i6 * 2362) + ((i7 * 23442) + (i8 * 6963))) * i9) / 8355840;
                        int i11 = iArr2[i4];
                        iArr2[i4] = (i11 & ViewCompat.MEASURED_SIZE_MASK) | (((((i11 >> 24) & 255) * i10) / 255) << 24);
                    }
                }
                bitmapPop2.setPixels(iArr2, 0, width, 0, i3, width, 1);
                i2 = i3 + 1;
            }
            bitmapPop.recycle();
            Canvas canvasPop = this.i.pop();
            this.a = canvasPop;
            canvasPop.save();
            this.a.setMatrix(new Matrix());
            this.a.drawBitmap(bitmapPop2, 0.0f, 0.0f, this.e.d);
            bitmapPop2.recycle();
            this.a.restore();
        }
        N();
    }

    public final boolean F() {
        g gVar = this.e;
        if (gVar.a.L != null && !gVar.i) {
            String.format("Masks are not supported when using getPicture()", new Object[0]);
        }
        g gVar2 = this.e;
        v03.c0 c0Var = gVar2.a;
        float f2 = c0Var.m;
        if (!(f2 < 1.0f || (c0Var.L != null && gVar2.i))) {
            return false;
        }
        this.a.saveLayerAlpha(null, i(f2), 4);
        this.f.push(this.e);
        g gVar3 = (g) this.e.clone();
        this.e = gVar3;
        String str = gVar3.a.L;
        if (str != null && gVar3.i) {
            v03.l0 l0VarF = this.d.f(str);
            if (l0VarF == null || !(l0VarF instanceof v03.q)) {
                String.format("Mask reference '%s' not found", this.e.a.L);
                this.e.a.L = null;
            } else {
                this.i.push(this.a);
                o();
            }
        }
        return true;
    }

    public final void G(v03.d0 d0Var, v03.n nVar, v03.n nVar2, v03.a aVar, sk2 sk2Var) {
        float fE;
        if (nVar == null || !nVar.h()) {
            if (nVar2 == null || !nVar2.h()) {
                if (sk2Var == null && (sk2Var = d0Var.n) == null) {
                    sk2Var = sk2.d;
                }
                S(this.e, d0Var);
                if (l()) {
                    if (d0Var.b != null) {
                        v03.n nVar3 = d0Var.p;
                        float fD = nVar3 != null ? nVar3.d(this) : 0.0f;
                        v03.n nVar4 = d0Var.q;
                        f = fD;
                        fE = nVar4 != null ? nVar4.e(this) : 0.0f;
                    } else {
                        fE = 0.0f;
                    }
                    v03.a aVarY = y();
                    float fD2 = nVar != null ? nVar.d(this) : aVarY.c;
                    float fE2 = nVar2 != null ? nVar2.e(this) : aVarY.d;
                    g gVar = this.e;
                    gVar.f = new v03.a(f, fE, fD2, fE2);
                    if (!gVar.a.A.booleanValue()) {
                        v03.a aVar2 = this.e.f;
                        L(aVar2.a, aVar2.b, aVar2.c, aVar2.d);
                    }
                    f(d0Var, this.e.f);
                    if (aVar != null) {
                        this.a.concat(e(this.e.f, aVar, sk2Var));
                        this.e.g = d0Var.o;
                    } else {
                        this.a.translate(f, fE);
                    }
                    boolean zF = F();
                    T();
                    I(d0Var, true);
                    if (zF) {
                        E(d0Var);
                    }
                    Q(d0Var);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList, java.util.List<v03$n>] */
    public final void H(v03.l0 l0Var) {
        v03.n nVar;
        String str;
        int iIndexOf;
        Set<String> setB;
        v03.n nVar2;
        Boolean bool;
        if (l0Var instanceof v03.r) {
            return;
        }
        O();
        if ((l0Var instanceof v03.j0) && (bool = ((v03.j0) l0Var).d) != null) {
            this.e.h = bool.booleanValue();
        }
        if (l0Var instanceof v03.d0) {
            v03.d0 d0Var = (v03.d0) l0Var;
            G(d0Var, d0Var.r, d0Var.s, d0Var.o, d0Var.n);
        } else {
            if (l0Var instanceof v03.b1) {
                v03.b1 b1Var = (v03.b1) l0Var;
                v03.n nVar3 = b1Var.r;
                if ((nVar3 == null || !nVar3.h()) && ((nVar2 = b1Var.s) == null || !nVar2.h())) {
                    S(this.e, b1Var);
                    if (l()) {
                        v03.l0 l0VarF = b1Var.a.f(b1Var.o);
                        if (l0VarF == null) {
                            String.format("Use reference '%s' not found", b1Var.o);
                        } else {
                            Matrix matrix = b1Var.n;
                            if (matrix != null) {
                                this.a.concat(matrix);
                            }
                            Matrix matrix2 = new Matrix();
                            v03.n nVar4 = b1Var.p;
                            float fD = nVar4 != null ? nVar4.d(this) : 0.0f;
                            v03.n nVar5 = b1Var.q;
                            matrix2.preTranslate(fD, nVar5 != null ? nVar5.e(this) : 0.0f);
                            this.a.concat(matrix2);
                            f(b1Var, b1Var.h);
                            boolean zF = F();
                            this.g.push(b1Var);
                            this.h.push(this.a.getMatrix());
                            if (l0VarF instanceof v03.d0) {
                                O();
                                v03.d0 d0Var2 = (v03.d0) l0VarF;
                                v03.n nVar6 = b1Var.r;
                                if (nVar6 == null) {
                                    nVar6 = d0Var2.r;
                                }
                                v03.n nVar7 = nVar6;
                                v03.n nVar8 = b1Var.s;
                                if (nVar8 == null) {
                                    nVar8 = d0Var2.s;
                                }
                                G(d0Var2, nVar7, nVar8, d0Var2.o, d0Var2.n);
                                N();
                            } else if (l0VarF instanceof v03.r0) {
                                v03.n nVar9 = b1Var.r;
                                if (nVar9 == null) {
                                    nVar9 = new v03.n(100.0f, 9);
                                }
                                v03.n nVar10 = b1Var.s;
                                if (nVar10 == null) {
                                    nVar10 = new v03.n(100.0f, 9);
                                }
                                O();
                                v03.r0 r0Var = (v03.r0) l0VarF;
                                if (!nVar9.h() && !nVar10.h()) {
                                    sk2 sk2Var = r0Var.n;
                                    if (sk2Var == null) {
                                        sk2Var = sk2.d;
                                    }
                                    S(this.e, r0Var);
                                    float fD2 = nVar9.d(this);
                                    float fD3 = nVar10.d(this);
                                    g gVar = this.e;
                                    gVar.f = new v03.a(0.0f, 0.0f, fD2, fD3);
                                    if (!gVar.a.A.booleanValue()) {
                                        v03.a aVar = this.e.f;
                                        L(aVar.a, aVar.b, aVar.c, aVar.d);
                                    }
                                    v03.a aVar2 = r0Var.o;
                                    if (aVar2 != null) {
                                        this.a.concat(e(this.e.f, aVar2, sk2Var));
                                        this.e.g = r0Var.o;
                                    }
                                    boolean zF2 = F();
                                    I(r0Var, true);
                                    if (zF2) {
                                        E(r0Var);
                                    }
                                    Q(r0Var);
                                }
                                N();
                            } else {
                                H(l0VarF);
                            }
                            this.g.pop();
                            this.h.pop();
                            if (zF) {
                                E(b1Var);
                            }
                            Q(b1Var);
                        }
                    }
                }
            } else if (l0Var instanceof v03.q0) {
                v03.q0 q0Var = (v03.q0) l0Var;
                S(this.e, q0Var);
                if (l()) {
                    Matrix matrix3 = q0Var.n;
                    if (matrix3 != null) {
                        this.a.concat(matrix3);
                    }
                    f(q0Var, q0Var.h);
                    boolean zF3 = F();
                    String language = Locale.getDefault().getLanguage();
                    this.d.getClass();
                    Iterator<v03.l0> it = q0Var.i.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        v03.l0 next = it.next();
                        if (next instanceof v03.e0) {
                            v03.e0 e0Var = (v03.e0) next;
                            if (e0Var.d() == null && ((setB = e0Var.b()) == null || (!setB.isEmpty() && setB.contains(language)))) {
                                Set<String> requiredFeatures = e0Var.getRequiredFeatures();
                                if (requiredFeatures != null) {
                                    if (k == null) {
                                        synchronized (w03.class) {
                                            HashSet<String> hashSet = new HashSet<>();
                                            k = hashSet;
                                            hashSet.add("Structure");
                                            k.add("BasicStructure");
                                            k.add("ConditionalProcessing");
                                            k.add("Image");
                                            k.add("Style");
                                            k.add("ViewportAttribute");
                                            k.add("Shape");
                                            k.add("BasicText");
                                            k.add("PaintAttribute");
                                            k.add("BasicPaintAttribute");
                                            k.add("OpacityAttribute");
                                            k.add("BasicGraphicsAttribute");
                                            k.add("Marker");
                                            k.add("Gradient");
                                            k.add("Pattern");
                                            k.add("Clip");
                                            k.add("BasicClip");
                                            k.add("Mask");
                                            k.add("View");
                                        }
                                    }
                                    if (requiredFeatures.isEmpty() || !k.containsAll(requiredFeatures)) {
                                    }
                                }
                                Set<String> setL = e0Var.l();
                                if (setL == null) {
                                    Set<String> setM = e0Var.m();
                                    if (setM == null) {
                                        H(next);
                                        break;
                                    }
                                    setM.isEmpty();
                                } else {
                                    setL.isEmpty();
                                }
                            }
                        }
                    }
                    if (zF3) {
                        E(q0Var);
                    }
                    Q(q0Var);
                }
            } else if (l0Var instanceof v03.k) {
                v03.k kVar = (v03.k) l0Var;
                S(this.e, kVar);
                if (l()) {
                    Matrix matrix4 = kVar.n;
                    if (matrix4 != null) {
                        this.a.concat(matrix4);
                    }
                    f(kVar, kVar.h);
                    boolean zF4 = F();
                    I(kVar, true);
                    if (zF4) {
                        E(kVar);
                    }
                    Q(kVar);
                }
            } else if (l0Var instanceof v03.m) {
                v03.m mVar = (v03.m) l0Var;
                v03.n nVar11 = mVar.r;
                if (nVar11 != null && !nVar11.h() && (nVar = mVar.s) != null && !nVar.h() && (str = mVar.o) != null) {
                    sk2 sk2Var2 = mVar.n;
                    if (sk2Var2 == null) {
                        sk2Var2 = sk2.d;
                    }
                    Bitmap bitmapDecodeByteArray = null;
                    if (str.startsWith("data:") && str.length() >= 14 && (iIndexOf = str.indexOf(44)) != -1 && iIndexOf >= 12 && ";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
                        byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    }
                    if (bitmapDecodeByteArray == null) {
                        this.d.getClass();
                    } else {
                        S(this.e, mVar);
                        if (l() && U()) {
                            Matrix matrix5 = mVar.t;
                            if (matrix5 != null) {
                                this.a.concat(matrix5);
                            }
                            v03.n nVar12 = mVar.p;
                            float fD4 = nVar12 != null ? nVar12.d(this) : 0.0f;
                            v03.n nVar13 = mVar.q;
                            float fE = nVar13 != null ? nVar13.e(this) : 0.0f;
                            float fD5 = mVar.r.d(this);
                            float fD6 = mVar.s.d(this);
                            g gVar2 = this.e;
                            gVar2.f = new v03.a(fD4, fE, fD5, fD6);
                            if (!gVar2.a.A.booleanValue()) {
                                v03.a aVar3 = this.e.f;
                                L(aVar3.a, aVar3.b, aVar3.c, aVar3.d);
                            }
                            v03.a aVar4 = new v03.a(0.0f, 0.0f, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
                            mVar.h = aVar4;
                            this.a.concat(e(this.e.f, aVar4, sk2Var2));
                            Q(mVar);
                            f(mVar, mVar.h);
                            boolean zF5 = F();
                            T();
                            this.a.drawBitmap(bitmapDecodeByteArray, 0.0f, 0.0f, new Paint());
                            if (zF5) {
                                E(mVar);
                            }
                        }
                    }
                }
            } else if (l0Var instanceof v03.t) {
                v03.t tVar = (v03.t) l0Var;
                if (tVar.o != null) {
                    S(this.e, tVar);
                    if (l() && U()) {
                        g gVar3 = this.e;
                        if (gVar3.c || gVar3.b) {
                            Matrix matrix6 = tVar.n;
                            if (matrix6 != null) {
                                this.a.concat(matrix6);
                            }
                            Path path = new c(tVar.o).a;
                            if (tVar.h == null) {
                                tVar.h = c(path);
                            }
                            Q(tVar);
                            g(tVar);
                            f(tVar, tVar.h);
                            boolean zF6 = F();
                            g gVar4 = this.e;
                            if (gVar4.b) {
                                int i2 = gVar4.a.c;
                                Path.FillType fillType = (i2 != 0 && t6.b(i2) == 1) ? Path.FillType.EVEN_ODD : Path.FillType.WINDING;
                                path.setFillType(fillType);
                                m(tVar, path);
                            }
                            if (this.e.c) {
                                n(path);
                            }
                            K(tVar);
                            if (zF6) {
                                E(tVar);
                            }
                        }
                    }
                }
            } else if (l0Var instanceof v03.z) {
                v03.z zVar = (v03.z) l0Var;
                v03.n nVar14 = zVar.q;
                if (nVar14 != null && zVar.r != null && !nVar14.h() && !zVar.r.h()) {
                    S(this.e, zVar);
                    if (l() && U()) {
                        Matrix matrix7 = zVar.n;
                        if (matrix7 != null) {
                            this.a.concat(matrix7);
                        }
                        Path pathD = D(zVar);
                        Q(zVar);
                        g(zVar);
                        f(zVar, zVar.h);
                        boolean zF7 = F();
                        if (this.e.b) {
                            m(zVar, pathD);
                        }
                        if (this.e.c) {
                            n(pathD);
                        }
                        if (zF7) {
                            E(zVar);
                        }
                    }
                }
            } else if (l0Var instanceof v03.c) {
                v03.c cVar = (v03.c) l0Var;
                v03.n nVar15 = cVar.q;
                if (nVar15 != null && !nVar15.h()) {
                    S(this.e, cVar);
                    if (l() && U()) {
                        Matrix matrix8 = cVar.n;
                        if (matrix8 != null) {
                            this.a.concat(matrix8);
                        }
                        Path pathA = A(cVar);
                        Q(cVar);
                        g(cVar);
                        f(cVar, cVar.h);
                        boolean zF8 = F();
                        if (this.e.b) {
                            m(cVar, pathA);
                        }
                        if (this.e.c) {
                            n(pathA);
                        }
                        if (zF8) {
                            E(cVar);
                        }
                    }
                }
            } else if (l0Var instanceof v03.h) {
                v03.h hVar = (v03.h) l0Var;
                v03.n nVar16 = hVar.q;
                if (nVar16 != null && hVar.r != null && !nVar16.h() && !hVar.r.h()) {
                    S(this.e, hVar);
                    if (l() && U()) {
                        Matrix matrix9 = hVar.n;
                        if (matrix9 != null) {
                            this.a.concat(matrix9);
                        }
                        Path pathB = B(hVar);
                        Q(hVar);
                        g(hVar);
                        f(hVar, hVar.h);
                        boolean zF9 = F();
                        if (this.e.b) {
                            m(hVar, pathB);
                        }
                        if (this.e.c) {
                            n(pathB);
                        }
                        if (zF9) {
                            E(hVar);
                        }
                    }
                }
            } else if (l0Var instanceof v03.o) {
                v03.o oVar = (v03.o) l0Var;
                S(this.e, oVar);
                if (l() && U() && this.e.c) {
                    Matrix matrix10 = oVar.n;
                    if (matrix10 != null) {
                        this.a.concat(matrix10);
                    }
                    v03.n nVar17 = oVar.o;
                    float fD7 = nVar17 == null ? 0.0f : nVar17.d(this);
                    v03.n nVar18 = oVar.p;
                    float fE2 = nVar18 == null ? 0.0f : nVar18.e(this);
                    v03.n nVar19 = oVar.q;
                    float fD8 = nVar19 == null ? 0.0f : nVar19.d(this);
                    v03.n nVar20 = oVar.r;
                    fE = nVar20 != null ? nVar20.e(this) : 0.0f;
                    if (oVar.h == null) {
                        oVar.h = new v03.a(Math.min(fD7, fE2), Math.min(fE2, fE), Math.abs(fD8 - fD7), Math.abs(fE - fE2));
                    }
                    Path path2 = new Path();
                    path2.moveTo(fD7, fE2);
                    path2.lineTo(fD8, fE);
                    Q(oVar);
                    g(oVar);
                    f(oVar, oVar.h);
                    boolean zF10 = F();
                    n(path2);
                    K(oVar);
                    if (zF10) {
                        E(oVar);
                    }
                }
            } else if (l0Var instanceof v03.y) {
                v03.x xVar = (v03.y) l0Var;
                S(this.e, xVar);
                if (l() && U()) {
                    g gVar5 = this.e;
                    if (gVar5.c || gVar5.b) {
                        Matrix matrix11 = xVar.n;
                        if (matrix11 != null) {
                            this.a.concat(matrix11);
                        }
                        if (xVar.o.length >= 2) {
                            Path pathC = C(xVar);
                            Q(xVar);
                            g(xVar);
                            f(xVar, xVar.h);
                            boolean zF11 = F();
                            if (this.e.b) {
                                m(xVar, pathC);
                            }
                            if (this.e.c) {
                                n(pathC);
                            }
                            K(xVar);
                            if (zF11) {
                                E(xVar);
                            }
                        }
                    }
                }
            } else if (l0Var instanceof v03.x) {
                v03.x xVar2 = (v03.x) l0Var;
                S(this.e, xVar2);
                if (l() && U()) {
                    g gVar6 = this.e;
                    if (gVar6.c || gVar6.b) {
                        Matrix matrix12 = xVar2.n;
                        if (matrix12 != null) {
                            this.a.concat(matrix12);
                        }
                        if (xVar2.o.length >= 2) {
                            Path pathC2 = C(xVar2);
                            Q(xVar2);
                            g(xVar2);
                            f(xVar2, xVar2.h);
                            boolean zF12 = F();
                            if (this.e.b) {
                                m(xVar2, pathC2);
                            }
                            if (this.e.c) {
                                n(pathC2);
                            }
                            K(xVar2);
                            if (zF12) {
                                E(xVar2);
                            }
                        }
                    }
                }
            } else if (l0Var instanceof v03.u0) {
                v03.u0 u0Var = (v03.u0) l0Var;
                S(this.e, u0Var);
                if (l()) {
                    Matrix matrix13 = u0Var.r;
                    if (matrix13 != null) {
                        this.a.concat(matrix13);
                    }
                    ?? r0 = u0Var.n;
                    float fD9 = (r0 == 0 || r0.size() == 0) ? 0.0f : ((v03.n) u0Var.n.get(0)).d(this);
                    ?? r5 = u0Var.o;
                    float fE3 = (r5 == 0 || r5.size() == 0) ? 0.0f : ((v03.n) u0Var.o.get(0)).e(this);
                    ?? r6 = u0Var.p;
                    float fD10 = (r6 == 0 || r6.size() == 0) ? 0.0f : ((v03.n) u0Var.p.get(0)).d(this);
                    ?? r7 = u0Var.q;
                    if (r7 != 0 && r7.size() != 0) {
                        fE = ((v03.n) u0Var.q.get(0)).e(this);
                    }
                    int iW = w();
                    if (iW != 1) {
                        float fD11 = d(u0Var);
                        if (iW == 2) {
                            fD11 /= 2.0f;
                        }
                        fD9 -= fD11;
                    }
                    if (u0Var.h == null) {
                        h hVar2 = new h(fD9, fE3);
                        p(u0Var, hVar2);
                        RectF rectF = hVar2.c;
                        u0Var.h = new v03.a(rectF.left, rectF.top, rectF.width(), hVar2.c.height());
                    }
                    Q(u0Var);
                    g(u0Var);
                    f(u0Var, u0Var.h);
                    boolean zF13 = F();
                    p(u0Var, new e(fD9 + fD10, fE3 + fE));
                    if (zF13) {
                        E(u0Var);
                    }
                }
            }
        }
        N();
    }

    public final void I(v03.h0 h0Var, boolean z) {
        if (z) {
            this.g.push(h0Var);
            this.h.push(this.a.getMatrix());
        }
        Iterator<v03.l0> it = h0Var.a().iterator();
        while (it.hasNext()) {
            H(it.next());
        }
        if (z) {
            this.g.pop();
            this.h.pop();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0142 A[PHI: r4
      0x0142: PHI (r4v1 float) = (r4v0 float), (r4v2 float) binds: [B:75:0x0136, B:79:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J(v03.p r18, w03.b r19) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w03.J(v03$p, w03$b):void");
    }

    public final void K(v03.j jVar) {
        v03.p pVar;
        v03.p pVar2;
        v03.p pVar3;
        List<b> list;
        int size;
        v03.c0 c0Var = this.e.a;
        String str = c0Var.C;
        if (str == null && c0Var.D == null && c0Var.E == null) {
            return;
        }
        if (str == null) {
            pVar = null;
        } else {
            v03.l0 l0VarF = jVar.a.f(str);
            if (l0VarF != null) {
                pVar = (v03.p) l0VarF;
            } else {
                String.format("Marker reference '%s' not found", this.e.a.C);
                pVar = null;
            }
        }
        String str2 = this.e.a.D;
        if (str2 == null) {
            pVar2 = null;
        } else {
            v03.l0 l0VarF2 = jVar.a.f(str2);
            if (l0VarF2 != null) {
                pVar2 = (v03.p) l0VarF2;
            } else {
                String.format("Marker reference '%s' not found", this.e.a.D);
                pVar2 = null;
            }
        }
        String str3 = this.e.a.E;
        if (str3 == null) {
            pVar3 = null;
        } else {
            v03.l0 l0VarF3 = jVar.a.f(str3);
            if (l0VarF3 != null) {
                pVar3 = (v03.p) l0VarF3;
            } else {
                String.format("Marker reference '%s' not found", this.e.a.E);
                pVar3 = null;
            }
        }
        if (jVar instanceof v03.t) {
            list = new a(((v03.t) jVar).o).a;
        } else {
            int i2 = 2;
            if (jVar instanceof v03.o) {
                v03.o oVar = (v03.o) jVar;
                v03.n nVar = oVar.o;
                float fD = nVar != null ? nVar.d(this) : 0.0f;
                v03.n nVar2 = oVar.p;
                float fE = nVar2 != null ? nVar2.e(this) : 0.0f;
                v03.n nVar3 = oVar.q;
                float fD2 = nVar3 != null ? nVar3.d(this) : 0.0f;
                v03.n nVar4 = oVar.r;
                fE = nVar4 != null ? nVar4.e(this) : 0.0f;
                ArrayList arrayList = new ArrayList(2);
                float f2 = fD2 - fD;
                float f3 = fE - fE;
                arrayList.add(new b(fD, fE, f2, f3));
                arrayList.add(new b(fD2, fE, f2, f3));
                list = arrayList;
            } else {
                v03.x xVar = (v03.x) jVar;
                int length = xVar.o.length;
                if (length < 2) {
                    list = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    float[] fArr = xVar.o;
                    b bVar = new b(fArr[0], fArr[1], 0.0f, 0.0f);
                    float f4 = 0.0f;
                    while (i2 < length) {
                        float[] fArr2 = xVar.o;
                        float f5 = fArr2[i2];
                        float f6 = fArr2[i2 + 1];
                        bVar.a(f5, f6);
                        arrayList2.add(bVar);
                        i2 += 2;
                        bVar = new b(f5, f6, f5 - bVar.a, f6 - bVar.b);
                        f4 = f6;
                        fE = f5;
                    }
                    if (xVar instanceof v03.y) {
                        float[] fArr3 = xVar.o;
                        if (fE != fArr3[0] && f4 != fArr3[1]) {
                            float f7 = fArr3[0];
                            float f8 = fArr3[1];
                            bVar.a(f7, f8);
                            arrayList2.add(bVar);
                            b bVar2 = new b(f7, f8, f7 - bVar.a, f8 - bVar.b);
                            bVar2.b((b) arrayList2.get(0));
                            arrayList2.add(bVar2);
                            arrayList2.set(0, bVar2);
                        }
                    } else {
                        arrayList2.add(bVar);
                    }
                    list = arrayList2;
                }
            }
        }
        if (list == null || (size = list.size()) == 0) {
            return;
        }
        v03.c0 c0Var2 = this.e.a;
        c0Var2.E = null;
        c0Var2.D = null;
        c0Var2.C = null;
        if (pVar != null) {
            J(pVar, list.get(0));
        }
        if (pVar2 != null) {
            for (int i3 = 1; i3 < size - 1; i3++) {
                J(pVar2, list.get(i3));
            }
        }
        if (pVar3 != null) {
            J(pVar3, list.get(size - 1));
        }
    }

    public final void L(float f2, float f3, float f4, float f5) {
        float fD = f4 + f2;
        float fE = f5 + f3;
        v03.b bVar = this.e.a.B;
        if (bVar != null) {
            f2 += bVar.d.d(this);
            f3 += this.e.a.B.a.e(this);
            fD -= this.e.a.B.b.d(this);
            fE -= this.e.a.B.c.e(this);
        }
        this.a.clipRect(f2, f3, fD, fE);
    }

    public final void M(g gVar, boolean z, v03.m0 m0Var) {
        int i2;
        v03.c0 c0Var = gVar.a;
        float f2 = z ? c0Var.d : c0Var.f;
        if (m0Var instanceof v03.e) {
            i2 = ((v03.e) m0Var).a;
        } else if (!(m0Var instanceof v03.f)) {
            return;
        } else {
            i2 = gVar.a.n.a;
        }
        int i3 = i2 | (i(f2) << 24);
        if (z) {
            gVar.d.setColor(i3);
        } else {
            gVar.e.setColor(i3);
        }
    }

    public final void N() {
        this.a.restore();
        this.e = this.f.pop();
    }

    public final void O() {
        this.a.save();
        this.f.push(this.e);
        this.e = (g) this.e.clone();
    }

    public final String P(String str, boolean z, boolean z2) {
        if (this.e.h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z2) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    public final void Q(v03.i0 i0Var) {
        if (i0Var.b == null || i0Var.h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (this.h.peek().invert(matrix)) {
            v03.a aVar = i0Var.h;
            float f2 = aVar.a;
            float f3 = aVar.b;
            float f4 = aVar.c;
            float f5 = aVar.d;
            float[] fArr = {f2, f3, f2 + f4, f3, f4 + f2, f3 + f5, f2, f3 + f5};
            matrix.preConcat(this.a.getMatrix());
            matrix.mapPoints(fArr);
            RectF rectF = new RectF(fArr[0], fArr[1], fArr[0], fArr[1]);
            for (int i2 = 2; i2 <= 6; i2 += 2) {
                if (fArr[i2] < rectF.left) {
                    rectF.left = fArr[i2];
                }
                if (fArr[i2] > rectF.right) {
                    rectF.right = fArr[i2];
                }
                int i3 = i2 + 1;
                if (fArr[i3] < rectF.top) {
                    rectF.top = fArr[i3];
                }
                if (fArr[i3] > rectF.bottom) {
                    rectF.bottom = fArr[i3];
                }
            }
            v03.i0 i0Var2 = (v03.i0) this.g.peek();
            v03.a aVar2 = i0Var2.h;
            if (aVar2 == null) {
                i0Var2.h = v03.a.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            v03.a aVarB = v03.a.b(rectF.left, rectF.top, rectF.right, rectF.bottom);
            aVar2.getClass();
            float f6 = aVarB.a;
            if (f6 < aVar2.a) {
                aVar2.a = f6;
            }
            float f7 = aVarB.b;
            if (f7 < aVar2.b) {
                aVar2.b = f7;
            }
            float f8 = aVarB.a + aVarB.c;
            float f9 = aVar2.a;
            if (f8 > aVar2.c + f9) {
                aVar2.c = f8 - f9;
            }
            float f10 = aVarB.b + aVarB.d;
            float f11 = aVar2.b;
            if (f10 > aVar2.d + f11) {
                aVar2.d = f10 - f11;
            }
        }
    }

    public final void R(g gVar, v03.c0 c0Var) {
        if (z(c0Var, 4096L)) {
            gVar.a.n = c0Var.n;
        }
        if (z(c0Var, 2048L)) {
            gVar.a.m = c0Var.m;
        }
        if (z(c0Var, 1L)) {
            gVar.a.b = c0Var.b;
            gVar.b = c0Var.b != null;
        }
        if (z(c0Var, 4L)) {
            gVar.a.d = c0Var.d;
        }
        if (z(c0Var, 6149L)) {
            M(gVar, true, gVar.a.b);
        }
        if (z(c0Var, 2L)) {
            gVar.a.c = c0Var.c;
        }
        if (z(c0Var, 8L)) {
            gVar.a.e = c0Var.e;
            gVar.c = c0Var.e != null;
        }
        if (z(c0Var, 16L)) {
            gVar.a.f = c0Var.f;
        }
        if (z(c0Var, 6168L)) {
            M(gVar, false, gVar.a.e);
        }
        if (z(c0Var, 34359738368L)) {
            gVar.a.Q = c0Var.Q;
        }
        if (z(c0Var, 32L)) {
            v03.c0 c0Var2 = gVar.a;
            v03.n nVar = c0Var.g;
            c0Var2.g = nVar;
            gVar.e.setStrokeWidth(nVar.b(this));
        }
        if (z(c0Var, 64L)) {
            gVar.a.h = c0Var.h;
            int iB = t6.b(c0Var.h);
            if (iB == 0) {
                gVar.e.setStrokeCap(Paint.Cap.BUTT);
            } else if (iB == 1) {
                gVar.e.setStrokeCap(Paint.Cap.ROUND);
            } else if (iB == 2) {
                gVar.e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (z(c0Var, 128L)) {
            gVar.a.i = c0Var.i;
            int iB2 = t6.b(c0Var.i);
            if (iB2 == 0) {
                gVar.e.setStrokeJoin(Paint.Join.MITER);
            } else if (iB2 == 1) {
                gVar.e.setStrokeJoin(Paint.Join.ROUND);
            } else if (iB2 == 2) {
                gVar.e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (z(c0Var, 256L)) {
            gVar.a.j = c0Var.j;
            gVar.e.setStrokeMiter(c0Var.j);
        }
        if (z(c0Var, 512L)) {
            gVar.a.k = c0Var.k;
        }
        if (z(c0Var, 1024L)) {
            gVar.a.l = c0Var.l;
        }
        Typeface typefaceH = null;
        if (z(c0Var, 1536L)) {
            v03.n[] nVarArr = gVar.a.k;
            if (nVarArr == null) {
                gVar.e.setPathEffect(null);
            } else {
                int length = nVarArr.length;
                int i2 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i2];
                float f2 = 0.0f;
                for (int i3 = 0; i3 < i2; i3++) {
                    fArr[i3] = gVar.a.k[i3 % length].b(this);
                    f2 += fArr[i3];
                }
                if (f2 == 0.0f) {
                    gVar.e.setPathEffect(null);
                } else {
                    float fB = gVar.a.l.b(this);
                    if (fB < 0.0f) {
                        fB = (fB % f2) + f2;
                    }
                    gVar.e.setPathEffect(new DashPathEffect(fArr, fB));
                }
            }
        }
        if (z(c0Var, 16384L)) {
            float textSize = this.e.d.getTextSize();
            gVar.a.p = c0Var.p;
            gVar.d.setTextSize(c0Var.p.c(this, textSize));
            gVar.e.setTextSize(c0Var.p.c(this, textSize));
        }
        if (z(c0Var, 8192L)) {
            gVar.a.o = c0Var.o;
        }
        if (z(c0Var, 32768L)) {
            if (c0Var.q.intValue() == -1 && gVar.a.q.intValue() > 100) {
                v03.c0 c0Var3 = gVar.a;
                c0Var3.q = Integer.valueOf(c0Var3.q.intValue() - 100);
            } else if (c0Var.q.intValue() != 1 || gVar.a.q.intValue() >= 900) {
                gVar.a.q = c0Var.q;
            } else {
                v03.c0 c0Var4 = gVar.a;
                c0Var4.q = Integer.valueOf(c0Var4.q.intValue() + 100);
            }
        }
        if (z(c0Var, 65536L)) {
            gVar.a.r = c0Var.r;
        }
        if (z(c0Var, 106496L)) {
            List<String> list = gVar.a.o;
            if (list != null && this.d != null) {
                for (String str : list) {
                    v03.c0 c0Var5 = gVar.a;
                    typefaceH = h(str, c0Var5.q, c0Var5.r);
                    if (typefaceH != null) {
                        break;
                    }
                }
            }
            if (typefaceH == null) {
                v03.c0 c0Var6 = gVar.a;
                typefaceH = h(C.SANS_SERIF_NAME, c0Var6.q, c0Var6.r);
            }
            gVar.d.setTypeface(typefaceH);
            gVar.e.setTypeface(typefaceH);
        }
        if (z(c0Var, 131072L)) {
            gVar.a.s = c0Var.s;
            gVar.d.setStrikeThruText(c0Var.s == 4);
            gVar.d.setUnderlineText(c0Var.s == 2);
            if (Build.VERSION.SDK_INT >= 17) {
                gVar.e.setStrikeThruText(c0Var.s == 4);
                gVar.e.setUnderlineText(c0Var.s == 2);
            }
        }
        if (z(c0Var, 68719476736L)) {
            gVar.a.y = c0Var.y;
        }
        if (z(c0Var, 262144L)) {
            gVar.a.z = c0Var.z;
        }
        if (z(c0Var, 524288L)) {
            gVar.a.A = c0Var.A;
        }
        if (z(c0Var, 2097152L)) {
            gVar.a.C = c0Var.C;
        }
        if (z(c0Var, 4194304L)) {
            gVar.a.D = c0Var.D;
        }
        if (z(c0Var, 8388608L)) {
            gVar.a.E = c0Var.E;
        }
        if (z(c0Var, 16777216L)) {
            gVar.a.F = c0Var.F;
        }
        if (z(c0Var, 33554432L)) {
            gVar.a.G = c0Var.G;
        }
        if (z(c0Var, 1048576L)) {
            gVar.a.B = c0Var.B;
        }
        if (z(c0Var, 268435456L)) {
            gVar.a.J = c0Var.J;
        }
        if (z(c0Var, 536870912L)) {
            gVar.a.K = c0Var.K;
        }
        if (z(c0Var, 1073741824L)) {
            gVar.a.L = c0Var.L;
        }
        if (z(c0Var, 67108864L)) {
            gVar.a.H = c0Var.H;
        }
        if (z(c0Var, 134217728L)) {
            gVar.a.I = c0Var.I;
        }
        if (z(c0Var, 8589934592L)) {
            gVar.a.O = c0Var.O;
        }
        if (z(c0Var, 17179869184L)) {
            gVar.a.P = c0Var.P;
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.ArrayList, java.util.List<pt$d>] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList, java.util.List<pt$d>] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList, java.util.List<pt$g>] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList, java.util.List<pt$g>] */
    public final void S(g gVar, v03.j0 j0Var) {
        boolean zE;
        boolean z = j0Var.b == null;
        v03.c0 c0Var = gVar.a;
        Boolean bool = Boolean.TRUE;
        c0Var.F = bool;
        if (!z) {
            bool = Boolean.FALSE;
        }
        c0Var.A = bool;
        c0Var.B = null;
        c0Var.J = null;
        c0Var.m = 1.0f;
        c0Var.H = v03.e.b;
        c0Var.I = 1.0f;
        c0Var.L = null;
        c0Var.M = null;
        c0Var.N = 1.0f;
        c0Var.O = null;
        c0Var.P = Float.valueOf(1.0f);
        c0Var.Q = 1;
        v03.c0 c0Var2 = j0Var.e;
        if (c0Var2 != null) {
            R(gVar, c0Var2);
        }
        ?? r0 = this.d.b.a;
        if (!(r0 == 0 || r0.isEmpty())) {
            for (pt.d dVar : this.d.b.a) {
                pt.f fVar = dVar.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj = j0Var.b; obj != null; obj = ((v03.l0) obj).b) {
                    arrayList.add(0, obj);
                }
                int size = arrayList.size() - 1;
                ?? r7 = fVar.a;
                if ((r7 == 0 ? 0 : r7.size()) == 1) {
                    zE = pt.g(fVar.b(0), arrayList, size, j0Var);
                } else {
                    ?? r72 = fVar.a;
                    zE = pt.e(fVar, (r72 == 0 ? 0 : r72.size()) - 1, arrayList, size, j0Var);
                }
                if (zE) {
                    R(gVar, dVar.b);
                }
            }
        }
        v03.c0 c0Var3 = j0Var.f;
        if (c0Var3 != null) {
            R(gVar, c0Var3);
        }
    }

    public final void T() {
        int i2;
        v03.c0 c0Var = this.e.a;
        v03.m0 m0Var = c0Var.O;
        if (m0Var instanceof v03.e) {
            i2 = ((v03.e) m0Var).a;
        } else if (!(m0Var instanceof v03.f)) {
            return;
        } else {
            i2 = c0Var.n.a;
        }
        Float f2 = c0Var.P;
        if (f2 != null) {
            i2 |= i(f2.floatValue()) << 24;
        }
        this.a.drawColor(i2);
    }

    public final boolean U() {
        Boolean bool = this.e.a.G;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r10v29, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r10v36, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList, java.util.List<v03$n>] */
    public final void b(v03.l0 l0Var, boolean z, Path path, Matrix matrix) {
        Path pathC;
        if (l()) {
            j();
            if (l0Var instanceof v03.b1) {
                if (z) {
                    v03.b1 b1Var = (v03.b1) l0Var;
                    S(this.e, b1Var);
                    if (l() && U()) {
                        Matrix matrix2 = b1Var.n;
                        if (matrix2 != null) {
                            matrix.preConcat(matrix2);
                        }
                        v03.l0 l0VarF = b1Var.a.f(b1Var.o);
                        if (l0VarF == null) {
                            String.format("Use reference '%s' not found", b1Var.o);
                        } else {
                            f(b1Var, b1Var.h);
                            b(l0VarF, false, path, matrix);
                        }
                    }
                } else {
                    String.format("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
                }
            } else if (l0Var instanceof v03.t) {
                v03.t tVar = (v03.t) l0Var;
                S(this.e, tVar);
                if (l() && U()) {
                    Matrix matrix3 = tVar.n;
                    if (matrix3 != null) {
                        matrix.preConcat(matrix3);
                    }
                    Path path2 = new c(tVar.o).a;
                    if (tVar.h == null) {
                        tVar.h = c(path2);
                    }
                    f(tVar, tVar.h);
                    path.setFillType(x());
                    path.addPath(path2, matrix);
                }
            } else if (l0Var instanceof v03.u0) {
                v03.u0 u0Var = (v03.u0) l0Var;
                S(this.e, u0Var);
                if (l()) {
                    Matrix matrix4 = u0Var.r;
                    if (matrix4 != null) {
                        matrix.preConcat(matrix4);
                    }
                    ?? r10 = u0Var.n;
                    float fE = 0.0f;
                    float fD = (r10 == 0 || r10.size() == 0) ? 0.0f : ((v03.n) u0Var.n.get(0)).d(this);
                    ?? r3 = u0Var.o;
                    float fE2 = (r3 == 0 || r3.size() == 0) ? 0.0f : ((v03.n) u0Var.o.get(0)).e(this);
                    ?? r4 = u0Var.p;
                    float fD2 = (r4 == 0 || r4.size() == 0) ? 0.0f : ((v03.n) u0Var.p.get(0)).d(this);
                    ?? r5 = u0Var.q;
                    if (r5 != 0 && r5.size() != 0) {
                        fE = ((v03.n) u0Var.q.get(0)).e(this);
                    }
                    if (this.e.a.z != 1) {
                        float fD3 = d(u0Var);
                        if (this.e.a.z == 2) {
                            fD3 /= 2.0f;
                        }
                        fD -= fD3;
                    }
                    if (u0Var.h == null) {
                        h hVar = new h(fD, fE2);
                        p(u0Var, hVar);
                        RectF rectF = hVar.c;
                        u0Var.h = new v03.a(rectF.left, rectF.top, rectF.width(), hVar.c.height());
                    }
                    f(u0Var, u0Var.h);
                    Path path3 = new Path();
                    p(u0Var, new f(fD + fD2, fE2 + fE, path3));
                    path.setFillType(x());
                    path.addPath(path3, matrix);
                }
            } else if (l0Var instanceof v03.j) {
                v03.j jVar = (v03.j) l0Var;
                S(this.e, jVar);
                if (l() && U()) {
                    Matrix matrix5 = jVar.n;
                    if (matrix5 != null) {
                        matrix.preConcat(matrix5);
                    }
                    if (jVar instanceof v03.z) {
                        pathC = D((v03.z) jVar);
                    } else if (jVar instanceof v03.c) {
                        pathC = A((v03.c) jVar);
                    } else if (jVar instanceof v03.h) {
                        pathC = B((v03.h) jVar);
                    } else if (jVar instanceof v03.x) {
                        pathC = C((v03.x) jVar);
                    }
                    f(jVar, jVar.h);
                    path.setFillType(pathC.getFillType());
                    path.addPath(pathC, matrix);
                }
            } else {
                String.format("Invalid %s element found in clipPath definition", l0Var.getClass().getSimpleName());
            }
            this.a.restore();
            this.e = this.f.pop();
        }
    }

    public final v03.a c(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new v03.a(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public final float d(v03.w0 w0Var) {
        j jVar = new j();
        p(w0Var, jVar);
        return jVar.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r7 != 9) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f A[PHI: r4
      0x007f: PHI (r4v2 float) = (r4v1 float), (r4v3 float) binds: [B:32:0x0072, B:36:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Matrix e(v03.a r10, v03.a r11, defpackage.sk2 r12) {
        /*
            r9 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r12 == 0) goto L8c
            sk2$a r1 = r12.a
            if (r1 != 0) goto Ld
            goto L8c
        Ld:
            float r1 = r10.c
            float r2 = r11.c
            float r1 = r1 / r2
            float r2 = r10.d
            float r3 = r11.d
            float r2 = r2 / r3
            float r3 = r11.a
            float r3 = -r3
            float r4 = r11.b
            float r4 = -r4
            sk2 r5 = defpackage.sk2.c
            boolean r5 = r12.equals(r5)
            if (r5 == 0) goto L33
            float r11 = r10.a
            float r10 = r10.b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r2)
            r0.preTranslate(r3, r4)
            return r0
        L33:
            int r5 = r12.b
            r6 = 2
            if (r5 != r6) goto L3d
            float r1 = java.lang.Math.max(r1, r2)
            goto L41
        L3d:
            float r1 = java.lang.Math.min(r1, r2)
        L41:
            float r2 = r10.c
            float r2 = r2 / r1
            float r5 = r10.d
            float r5 = r5 / r1
            sk2$a r7 = r12.a
            int r7 = r7.ordinal()
            r8 = 1073741824(0x40000000, float:2.0)
            if (r7 == r6) goto L67
            r6 = 3
            if (r7 == r6) goto L63
            r6 = 5
            if (r7 == r6) goto L67
            r6 = 6
            if (r7 == r6) goto L63
            r6 = 8
            if (r7 == r6) goto L67
            r6 = 9
            if (r7 == r6) goto L63
            goto L6c
        L63:
            float r6 = r11.c
            float r6 = r6 - r2
            goto L6b
        L67:
            float r6 = r11.c
            float r6 = r6 - r2
            float r6 = r6 / r8
        L6b:
            float r3 = r3 - r6
        L6c:
            sk2$a r12 = r12.a
            int r12 = r12.ordinal()
            switch(r12) {
                case 4: goto L7a;
                case 5: goto L7a;
                case 6: goto L7a;
                case 7: goto L76;
                case 8: goto L76;
                case 9: goto L76;
                default: goto L75;
            }
        L75:
            goto L7f
        L76:
            float r11 = r11.d
            float r11 = r11 - r5
            goto L7e
        L7a:
            float r11 = r11.d
            float r11 = r11 - r5
            float r11 = r11 / r8
        L7e:
            float r4 = r4 - r11
        L7f:
            float r11 = r10.a
            float r10 = r10.b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r1)
            r0.preTranslate(r3, r4)
        L8c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w03.e(v03$a, v03$a, sk2):android.graphics.Matrix");
    }

    public final void f(v03.i0 i0Var, v03.a aVar) {
        String str = this.e.a.J;
        if (str == null) {
            return;
        }
        v03.l0 l0VarF = i0Var.a.f(str);
        if (l0VarF == null) {
            String.format("ClipPath reference '%s' not found", this.e.a.J);
            return;
        }
        v03.d dVar = (v03.d) l0VarF;
        if (dVar.i.isEmpty()) {
            this.a.clipRect(0, 0, 0, 0);
            return;
        }
        Boolean bool = dVar.o;
        boolean z = bool == null || bool.booleanValue();
        if ((i0Var instanceof v03.k) && !z) {
            String.format("<clipPath clipPathUnits=\"objectBoundingBox\"> is not supported when referenced from container elements (like %s)", i0Var.getClass().getSimpleName());
            return;
        }
        j();
        if (!z) {
            Matrix matrix = new Matrix();
            matrix.preTranslate(aVar.a, aVar.b);
            matrix.preScale(aVar.c, aVar.d);
            this.a.concat(matrix);
        }
        Matrix matrix2 = dVar.n;
        if (matrix2 != null) {
            this.a.concat(matrix2);
        }
        this.e = u(dVar);
        f(dVar, dVar.h);
        Path path = new Path();
        Iterator<v03.l0> it = dVar.i.iterator();
        while (it.hasNext()) {
            b(it.next(), true, path, new Matrix());
        }
        this.a.clipPath(path);
        this.a.restore();
        this.e = this.f.pop();
    }

    public final void g(v03.i0 i0Var) {
        v03.m0 m0Var = this.e.a.b;
        if (m0Var instanceof v03.s) {
            k(true, i0Var.h, (v03.s) m0Var);
        }
        v03.m0 m0Var2 = this.e.a.e;
        if (m0Var2 instanceof v03.s) {
            k(false, i0Var.h, (v03.s) m0Var2);
        }
    }

    public final Typeface h(String str, Integer num, int i2) {
        int i3 = 0;
        boolean z = i2 == 2;
        if (num.intValue() > 500) {
            i3 = z ? 3 : 1;
        } else if (z) {
            i3 = 2;
        }
        if (str.equals(C.SERIF_NAME)) {
            return Typeface.create(Typeface.SERIF, i3);
        }
        if (str.equals(C.SANS_SERIF_NAME)) {
            return Typeface.create(Typeface.SANS_SERIF, i3);
        }
        if (str.equals("monospace")) {
            return Typeface.create(Typeface.MONOSPACE, i3);
        }
        if (str.equals("cursive")) {
            return Typeface.create(Typeface.SANS_SERIF, i3);
        }
        if (str.equals("fantasy")) {
            return Typeface.create(Typeface.SANS_SERIF, i3);
        }
        return null;
    }

    public final int i(float f2) {
        int i2 = (int) (f2 * 256.0f);
        if (i2 < 0) {
            return 0;
        }
        if (i2 > 255) {
            return 255;
        }
        return i2;
    }

    public final void j() {
        this.a.save(1);
        this.f.push(this.e);
        this.e = (g) this.e.clone();
    }

    public final void k(boolean z, v03.a aVar, v03.s sVar) {
        float f2;
        float fC;
        float f3;
        float fC2;
        float fC3;
        float fC4;
        float fC5;
        float f4;
        float f5;
        float f6;
        float f7;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        v03.l0 l0VarF = this.d.f(sVar.a);
        if (l0VarF == null) {
            Object[] objArr = new Object[2];
            objArr[0] = z ? "Fill" : "Stroke";
            objArr[1] = sVar.a;
            String.format("%s reference '%s' not found", objArr);
            v03.m0 m0Var = sVar.b;
            if (m0Var != null) {
                M(this.e, z, m0Var);
                return;
            } else if (z) {
                this.e.b = false;
                return;
            } else {
                this.e.c = false;
                return;
            }
        }
        if (l0VarF instanceof v03.k0) {
            v03.k0 k0Var = (v03.k0) l0VarF;
            String str = k0Var.l;
            if (str != null) {
                r(k0Var, str);
            }
            Boolean bool = k0Var.i;
            boolean z2 = bool != null && bool.booleanValue();
            g gVar = this.e;
            Paint paint = z ? gVar.d : gVar.e;
            if (z2) {
                v03.a aVarY = y();
                v03.n nVar = k0Var.m;
                fC2 = nVar != null ? nVar.d(this) : 0.0f;
                v03.n nVar2 = k0Var.n;
                fC3 = nVar2 != null ? nVar2.e(this) : 0.0f;
                v03.n nVar3 = k0Var.o;
                fC4 = nVar3 != null ? nVar3.d(this) : aVarY.c;
                v03.n nVar4 = k0Var.p;
                if (nVar4 != null) {
                    fC5 = nVar4.e(this);
                    f4 = fC3;
                    f5 = fC4;
                    f7 = fC5;
                    f6 = fC2;
                }
                f4 = fC3;
                f5 = fC4;
                f6 = fC2;
                f7 = 0.0f;
            } else {
                v03.n nVar5 = k0Var.m;
                fC2 = nVar5 != null ? nVar5.c(this, 1.0f) : 0.0f;
                v03.n nVar6 = k0Var.n;
                fC3 = nVar6 != null ? nVar6.c(this, 1.0f) : 0.0f;
                v03.n nVar7 = k0Var.o;
                fC4 = nVar7 != null ? nVar7.c(this, 1.0f) : 1.0f;
                v03.n nVar8 = k0Var.p;
                if (nVar8 != null) {
                    fC5 = nVar8.c(this, 1.0f);
                    f4 = fC3;
                    f5 = fC4;
                    f7 = fC5;
                    f6 = fC2;
                }
                f4 = fC3;
                f5 = fC4;
                f6 = fC2;
                f7 = 0.0f;
            }
            O();
            this.e = u(k0Var);
            Matrix matrix = new Matrix();
            if (!z2) {
                matrix.preTranslate(aVar.a, aVar.b);
                matrix.preScale(aVar.c, aVar.d);
            }
            Matrix matrix2 = k0Var.j;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            int size = k0Var.h.size();
            if (size == 0) {
                N();
                if (z) {
                    this.e.b = false;
                } else {
                    this.e.c = false;
                }
            } else {
                int[] iArr = new int[size];
                float[] fArr = new float[size];
                Iterator<v03.l0> it = k0Var.h.iterator();
                int i2 = 0;
                float fFloatValue = -1.0f;
                while (it.hasNext()) {
                    v03.b0 b0Var = (v03.b0) it.next();
                    if (i2 == 0 || b0Var.h.floatValue() >= fFloatValue) {
                        fArr[i2] = b0Var.h.floatValue();
                        fFloatValue = b0Var.h.floatValue();
                    } else {
                        fArr[i2] = fFloatValue;
                    }
                    O();
                    S(this.e, b0Var);
                    v03.c0 c0Var = this.e.a;
                    v03.e eVar = (v03.e) c0Var.H;
                    if (eVar == null) {
                        eVar = v03.e.b;
                    }
                    iArr[i2] = (i(c0Var.I) << 24) | eVar.a;
                    i2++;
                    N();
                }
                if ((f6 == f5 && f4 == f7) || size == 1) {
                    N();
                    paint.setColor(iArr[size - 1]);
                } else {
                    Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
                    int i3 = k0Var.k;
                    if (i3 == 0) {
                        tileMode = tileMode3;
                        N();
                        LinearGradient linearGradient = new LinearGradient(f6, f4, f5, f7, iArr, fArr, tileMode);
                        linearGradient.setLocalMatrix(matrix);
                        paint.setShader(linearGradient);
                    } else {
                        if (i3 == 2) {
                            tileMode2 = Shader.TileMode.MIRROR;
                        } else {
                            if (i3 == 3) {
                                tileMode2 = Shader.TileMode.REPEAT;
                            }
                            tileMode = tileMode3;
                            N();
                            LinearGradient linearGradient2 = new LinearGradient(f6, f4, f5, f7, iArr, fArr, tileMode);
                            linearGradient2.setLocalMatrix(matrix);
                            paint.setShader(linearGradient2);
                        }
                        tileMode = tileMode2;
                        N();
                        LinearGradient linearGradient22 = new LinearGradient(f6, f4, f5, f7, iArr, fArr, tileMode);
                        linearGradient22.setLocalMatrix(matrix);
                        paint.setShader(linearGradient22);
                    }
                }
            }
        }
        if (l0VarF instanceof v03.o0) {
            v03.o0 o0Var = (v03.o0) l0VarF;
            String str2 = o0Var.l;
            if (str2 != null) {
                r(o0Var, str2);
            }
            Boolean bool2 = o0Var.i;
            boolean z3 = bool2 != null && bool2.booleanValue();
            g gVar2 = this.e;
            Paint paint2 = z ? gVar2.d : gVar2.e;
            if (z3) {
                v03.n nVar9 = new v03.n(50.0f, 9);
                v03.n nVar10 = o0Var.m;
                float fD = nVar10 != null ? nVar10.d(this) : nVar9.d(this);
                v03.n nVar11 = o0Var.n;
                float fE = nVar11 != null ? nVar11.e(this) : nVar9.e(this);
                v03.n nVar12 = o0Var.o;
                fC = nVar12 != null ? nVar12.b(this) : nVar9.b(this);
                f2 = fD;
                f3 = fE;
            } else {
                v03.n nVar13 = o0Var.m;
                float fC6 = nVar13 != null ? nVar13.c(this, 1.0f) : 0.5f;
                v03.n nVar14 = o0Var.n;
                float fC7 = nVar14 != null ? nVar14.c(this, 1.0f) : 0.5f;
                v03.n nVar15 = o0Var.o;
                f2 = fC6;
                fC = nVar15 != null ? nVar15.c(this, 1.0f) : 0.5f;
                f3 = fC7;
            }
            O();
            this.e = u(o0Var);
            Matrix matrix3 = new Matrix();
            if (!z3) {
                matrix3.preTranslate(aVar.a, aVar.b);
                matrix3.preScale(aVar.c, aVar.d);
            }
            Matrix matrix4 = o0Var.j;
            if (matrix4 != null) {
                matrix3.preConcat(matrix4);
            }
            int size2 = o0Var.h.size();
            if (size2 == 0) {
                N();
                if (z) {
                    this.e.b = false;
                } else {
                    this.e.c = false;
                }
            } else {
                int[] iArr2 = new int[size2];
                float[] fArr2 = new float[size2];
                Iterator<v03.l0> it2 = o0Var.h.iterator();
                float fFloatValue2 = -1.0f;
                int i4 = 0;
                while (it2.hasNext()) {
                    v03.b0 b0Var2 = (v03.b0) it2.next();
                    if (i4 == 0 || b0Var2.h.floatValue() >= fFloatValue2) {
                        fArr2[i4] = b0Var2.h.floatValue();
                        fFloatValue2 = b0Var2.h.floatValue();
                    } else {
                        fArr2[i4] = fFloatValue2;
                    }
                    O();
                    S(this.e, b0Var2);
                    v03.c0 c0Var2 = this.e.a;
                    v03.e eVar2 = (v03.e) c0Var2.H;
                    if (eVar2 == null) {
                        eVar2 = v03.e.b;
                    }
                    iArr2[i4] = (i(c0Var2.I) << 24) | eVar2.a;
                    i4++;
                    N();
                }
                if (fC == 0.0f || size2 == 1) {
                    N();
                    paint2.setColor(iArr2[size2 - 1]);
                } else {
                    Shader.TileMode tileMode4 = Shader.TileMode.CLAMP;
                    int i5 = o0Var.k;
                    if (i5 != 0) {
                        if (i5 == 2) {
                            tileMode4 = Shader.TileMode.MIRROR;
                        } else if (i5 == 3) {
                            tileMode4 = Shader.TileMode.REPEAT;
                        }
                    }
                    N();
                    RadialGradient radialGradient = new RadialGradient(f2, f3, fC, iArr2, fArr2, tileMode4);
                    radialGradient.setLocalMatrix(matrix3);
                    paint2.setShader(radialGradient);
                }
            }
        }
        if (l0VarF instanceof v03.a0) {
            v03.a0 a0Var = (v03.a0) l0VarF;
            if (z) {
                if (z(a0Var.e, 2147483648L)) {
                    g gVar3 = this.e;
                    v03.c0 c0Var3 = gVar3.a;
                    v03.m0 m0Var2 = a0Var.e.M;
                    c0Var3.b = m0Var2;
                    gVar3.b = m0Var2 != null;
                }
                if (z(a0Var.e, 4294967296L)) {
                    this.e.a.d = a0Var.e.N;
                }
                if (z(a0Var.e, 6442450944L)) {
                    g gVar4 = this.e;
                    M(gVar4, z, gVar4.a.b);
                    return;
                }
                return;
            }
            if (z(a0Var.e, 2147483648L)) {
                g gVar5 = this.e;
                v03.c0 c0Var4 = gVar5.a;
                v03.m0 m0Var3 = a0Var.e.M;
                c0Var4.e = m0Var3;
                gVar5.c = m0Var3 != null;
            }
            if (z(a0Var.e, 4294967296L)) {
                this.e.a.f = a0Var.e.N;
            }
            if (z(a0Var.e, 6442450944L)) {
                g gVar6 = this.e;
                M(gVar6, z, gVar6.a.e);
            }
        }
    }

    public final boolean l() {
        Boolean bool = this.e.a.F;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final void m(v03.i0 i0Var, Path path) {
        float fD;
        float fE;
        float fE2;
        float fD2;
        v03.m0 m0Var = this.e.a.b;
        if (m0Var instanceof v03.s) {
            v03.l0 l0VarF = this.d.f(((v03.s) m0Var).a);
            if (l0VarF instanceof v03.w) {
                v03.w wVar = (v03.w) l0VarF;
                Boolean bool = wVar.p;
                boolean z = bool != null && bool.booleanValue();
                String str = wVar.w;
                if (str != null) {
                    t(wVar, str);
                }
                if (z) {
                    v03.n nVar = wVar.s;
                    fD = nVar != null ? nVar.d(this) : 0.0f;
                    v03.n nVar2 = wVar.t;
                    fE2 = nVar2 != null ? nVar2.e(this) : 0.0f;
                    v03.n nVar3 = wVar.u;
                    fD2 = nVar3 != null ? nVar3.d(this) : 0.0f;
                    v03.n nVar4 = wVar.v;
                    fE = nVar4 != null ? nVar4.e(this) : 0.0f;
                } else {
                    v03.n nVar5 = wVar.s;
                    float fC = nVar5 != null ? nVar5.c(this, 1.0f) : 0.0f;
                    v03.n nVar6 = wVar.t;
                    float fC2 = nVar6 != null ? nVar6.c(this, 1.0f) : 0.0f;
                    v03.n nVar7 = wVar.u;
                    float fC3 = nVar7 != null ? nVar7.c(this, 1.0f) : 0.0f;
                    v03.n nVar8 = wVar.v;
                    float fC4 = nVar8 != null ? nVar8.c(this, 1.0f) : 0.0f;
                    v03.a aVar = i0Var.h;
                    float f2 = aVar.a;
                    float f3 = aVar.c;
                    fD = (fC * f3) + f2;
                    float f4 = aVar.b;
                    float f5 = aVar.d;
                    float f6 = fC3 * f3;
                    fE = fC4 * f5;
                    fE2 = (fC2 * f5) + f4;
                    fD2 = f6;
                }
                if (fD2 == 0.0f || fE == 0.0f) {
                    return;
                }
                sk2 sk2Var = wVar.n;
                if (sk2Var == null) {
                    sk2Var = sk2.d;
                }
                O();
                this.a.clipPath(path);
                g gVar = new g();
                R(gVar, v03.c0.b());
                gVar.a.A = Boolean.FALSE;
                v(wVar, gVar);
                this.e = gVar;
                v03.a aVar2 = i0Var.h;
                Matrix matrix = wVar.r;
                if (matrix != null) {
                    this.a.concat(matrix);
                    Matrix matrix2 = new Matrix();
                    if (wVar.r.invert(matrix2)) {
                        v03.a aVar3 = i0Var.h;
                        float f7 = aVar3.a;
                        float f8 = aVar3.b;
                        float f9 = aVar3.c + f7;
                        float f10 = f8 + aVar3.d;
                        float[] fArr = {f7, f8, f9, f8, f9, f10, f7, f10};
                        matrix2.mapPoints(fArr);
                        RectF rectF = new RectF(fArr[0], fArr[1], fArr[0], fArr[1]);
                        for (int i2 = 2; i2 <= 6; i2 += 2) {
                            if (fArr[i2] < rectF.left) {
                                rectF.left = fArr[i2];
                            }
                            if (fArr[i2] > rectF.right) {
                                rectF.right = fArr[i2];
                            }
                            int i3 = i2 + 1;
                            if (fArr[i3] < rectF.top) {
                                rectF.top = fArr[i3];
                            }
                            if (fArr[i3] > rectF.bottom) {
                                rectF.bottom = fArr[i3];
                            }
                        }
                        float f11 = rectF.left;
                        float f12 = rectF.top;
                        aVar2 = new v03.a(f11, f12, rectF.right - f11, rectF.bottom - f12);
                    }
                }
                float fFloor = (((float) Math.floor((aVar2.a - fD) / fD2)) * fD2) + fD;
                float f13 = aVar2.a + aVar2.c;
                float f14 = aVar2.b + aVar2.d;
                v03.a aVar4 = new v03.a(0.0f, 0.0f, fD2, fE);
                for (float fFloor2 = (((float) Math.floor((aVar2.b - fE2) / fE)) * fE) + fE2; fFloor2 < f14; fFloor2 += fE) {
                    for (float f15 = fFloor; f15 < f13; f15 += fD2) {
                        aVar4.a = f15;
                        aVar4.b = fFloor2;
                        O();
                        if (!this.e.a.A.booleanValue()) {
                            L(aVar4.a, aVar4.b, aVar4.c, aVar4.d);
                        }
                        v03.a aVar5 = wVar.o;
                        if (aVar5 != null) {
                            this.a.concat(e(aVar4, aVar5, sk2Var));
                        } else {
                            Boolean bool2 = wVar.q;
                            boolean z2 = bool2 == null || bool2.booleanValue();
                            this.a.translate(f15, fFloor2);
                            if (!z2) {
                                Canvas canvas = this.a;
                                v03.a aVar6 = i0Var.h;
                                canvas.scale(aVar6.c, aVar6.d);
                            }
                        }
                        boolean zF = F();
                        Iterator<v03.l0> it = wVar.i.iterator();
                        while (it.hasNext()) {
                            H(it.next());
                        }
                        if (zF) {
                            E(wVar);
                        }
                        N();
                    }
                }
                N();
                return;
            }
        }
        this.a.drawPath(path, this.e.d);
    }

    public final void n(Path path) {
        g gVar = this.e;
        if (gVar.a.Q != 2) {
            this.a.drawPath(path, gVar.e);
            return;
        }
        Matrix matrix = this.a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.a.setMatrix(new Matrix());
        Shader shader = this.e.e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.a.drawPath(path2, this.e.e);
        this.a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    public final void o() {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.a.getWidth(), this.a.getHeight(), Bitmap.Config.ARGB_8888);
            this.j.push(bitmapCreateBitmap);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.setMatrix(this.a.getMatrix());
            this.a = canvas;
        } catch (OutOfMemoryError e2) {
            String.format("Not enough memory to create temporary bitmaps for mask processing", new Object[0]);
            throw e2;
        }
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList, java.util.List<v03$n>] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList, java.util.List<v03$n>] */
    public final void p(v03.w0 w0Var, i iVar) {
        float f2;
        float fE;
        float fD;
        if (l()) {
            Iterator<v03.l0> it = w0Var.i.iterator();
            boolean z = true;
            while (it.hasNext()) {
                v03.l0 next = it.next();
                if (next instanceof v03.a1) {
                    iVar.b(P(((v03.a1) next).c, z, !it.hasNext()));
                } else if (iVar.a((v03.w0) next)) {
                    if (next instanceof v03.x0) {
                        O();
                        v03.x0 x0Var = (v03.x0) next;
                        S(this.e, x0Var);
                        if (l() && U()) {
                            v03.l0 l0VarF = x0Var.a.f(x0Var.n);
                            if (l0VarF == null) {
                                String.format("TextPath reference '%s' not found", x0Var.n);
                            } else {
                                v03.t tVar = (v03.t) l0VarF;
                                Path path = new c(tVar.o).a;
                                Matrix matrix = tVar.n;
                                if (matrix != null) {
                                    path.transform(matrix);
                                }
                                PathMeasure pathMeasure = new PathMeasure(path, false);
                                v03.n nVar = x0Var.o;
                                fE = nVar != null ? nVar.c(this, pathMeasure.getLength()) : 0.0f;
                                int iW = w();
                                if (iW != 1) {
                                    float fD2 = d(x0Var);
                                    if (iW == 2) {
                                        fD2 /= 2.0f;
                                    }
                                    fE -= fD2;
                                }
                                g((v03.i0) x0Var.p);
                                boolean zF = F();
                                p(x0Var, new d(path, fE));
                                if (zF) {
                                    E(x0Var);
                                }
                            }
                        }
                        N();
                    } else if (next instanceof v03.t0) {
                        O();
                        v03.t0 t0Var = (v03.t0) next;
                        S(this.e, t0Var);
                        if (l()) {
                            boolean z2 = iVar instanceof e;
                            if (z2) {
                                ?? r5 = t0Var.n;
                                float fD3 = (r5 == 0 || r5.size() == 0) ? ((e) iVar).a : ((v03.n) t0Var.n.get(0)).d(this);
                                ?? r6 = t0Var.o;
                                fE = (r6 == 0 || r6.size() == 0) ? ((e) iVar).b : ((v03.n) t0Var.o.get(0)).e(this);
                                ?? r7 = t0Var.p;
                                fD = (r7 == 0 || r7.size() == 0) ? 0.0f : ((v03.n) t0Var.p.get(0)).d(this);
                                ?? r8 = t0Var.q;
                                if (r8 != 0 && r8.size() != 0) {
                                    fE = ((v03.n) t0Var.q.get(0)).e(this);
                                }
                                float f3 = fD3;
                                f2 = fE;
                                fE = f3;
                            } else {
                                f2 = 0.0f;
                                fE = 0.0f;
                                fD = 0.0f;
                            }
                            g((v03.i0) t0Var.r);
                            if (z2) {
                                e eVar = (e) iVar;
                                eVar.a = fE + fD;
                                eVar.b = fE + f2;
                            }
                            boolean zF2 = F();
                            p(t0Var, iVar);
                            if (zF2) {
                                E(t0Var);
                            }
                        }
                        N();
                    } else if (next instanceof v03.s0) {
                        O();
                        v03.s0 s0Var = (v03.s0) next;
                        S(this.e, s0Var);
                        if (l()) {
                            g((v03.i0) s0Var.o);
                            v03.l0 l0VarF2 = next.a.f(s0Var.n);
                            if (l0VarF2 == null || !(l0VarF2 instanceof v03.w0)) {
                                String.format("Tref reference '%s' not found", s0Var.n);
                            } else {
                                StringBuilder sb = new StringBuilder();
                                q((v03.w0) l0VarF2, sb);
                                if (sb.length() > 0) {
                                    iVar.b(sb.toString());
                                }
                            }
                        }
                        N();
                    }
                }
                z = false;
            }
        }
    }

    public final void q(v03.w0 w0Var, StringBuilder sb) {
        Iterator<v03.l0> it = w0Var.i.iterator();
        boolean z = true;
        while (it.hasNext()) {
            v03.l0 next = it.next();
            if (next instanceof v03.w0) {
                q((v03.w0) next, sb);
            } else if (next instanceof v03.a1) {
                sb.append(P(((v03.a1) next).c, z, !it.hasNext()));
            }
            z = false;
        }
    }

    public final void r(v03.i iVar, String str) {
        v03.l0 l0VarF = iVar.a.f(str);
        if (l0VarF == null) {
            String.format("Gradient reference '%s' not found", str);
            return;
        }
        if (!(l0VarF instanceof v03.i)) {
            String.format("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (l0VarF == iVar) {
            String.format("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        v03.i iVar2 = (v03.i) l0VarF;
        if (iVar.i == null) {
            iVar.i = iVar2.i;
        }
        if (iVar.j == null) {
            iVar.j = iVar2.j;
        }
        if (iVar.k == 0) {
            iVar.k = iVar2.k;
        }
        if (iVar.h.isEmpty()) {
            iVar.h = iVar2.h;
        }
        try {
            if (iVar instanceof v03.k0) {
                v03.k0 k0Var = (v03.k0) iVar;
                v03.k0 k0Var2 = (v03.k0) l0VarF;
                if (k0Var.m == null) {
                    k0Var.m = k0Var2.m;
                }
                if (k0Var.n == null) {
                    k0Var.n = k0Var2.n;
                }
                if (k0Var.o == null) {
                    k0Var.o = k0Var2.o;
                }
                if (k0Var.p == null) {
                    k0Var.p = k0Var2.p;
                }
            } else {
                s((v03.o0) iVar, (v03.o0) l0VarF);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = iVar2.l;
        if (str2 != null) {
            r(iVar, str2);
        }
    }

    public final void s(v03.o0 o0Var, v03.o0 o0Var2) {
        if (o0Var.m == null) {
            o0Var.m = o0Var2.m;
        }
        if (o0Var.n == null) {
            o0Var.n = o0Var2.n;
        }
        if (o0Var.o == null) {
            o0Var.o = o0Var2.o;
        }
        if (o0Var.p == null) {
            o0Var.p = o0Var2.p;
        }
        if (o0Var.q == null) {
            o0Var.q = o0Var2.q;
        }
    }

    public final void t(v03.w wVar, String str) {
        v03.l0 l0VarF = wVar.a.f(str);
        if (l0VarF == null) {
            String.format("Pattern reference '%s' not found", str);
            return;
        }
        if (!(l0VarF instanceof v03.w)) {
            String.format("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (l0VarF == wVar) {
            String.format("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        v03.w wVar2 = (v03.w) l0VarF;
        if (wVar.p == null) {
            wVar.p = wVar2.p;
        }
        if (wVar.q == null) {
            wVar.q = wVar2.q;
        }
        if (wVar.r == null) {
            wVar.r = wVar2.r;
        }
        if (wVar.s == null) {
            wVar.s = wVar2.s;
        }
        if (wVar.t == null) {
            wVar.t = wVar2.t;
        }
        if (wVar.u == null) {
            wVar.u = wVar2.u;
        }
        if (wVar.v == null) {
            wVar.v = wVar2.v;
        }
        if (wVar.i.isEmpty()) {
            wVar.i = wVar2.i;
        }
        if (wVar.o == null) {
            wVar.o = wVar2.o;
        }
        if (wVar.n == null) {
            wVar.n = wVar2.n;
        }
        String str2 = wVar2.w;
        if (str2 != null) {
            t(wVar, str2);
        }
    }

    public final g u(v03.l0 l0Var) {
        g gVar = new g();
        R(gVar, v03.c0.b());
        v(l0Var, gVar);
        return gVar;
    }

    public final g v(v03.l0 l0Var, g gVar) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (l0Var instanceof v03.j0) {
                arrayList.add(0, (v03.j0) l0Var);
            }
            Object obj = l0Var.b;
            if (obj == null) {
                break;
            }
            l0Var = (v03.l0) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            S(gVar, (v03.j0) it.next());
        }
        v03.a aVar = this.d.a.o;
        gVar.g = aVar;
        if (aVar == null) {
            gVar.g = this.b;
        }
        gVar.f = this.b;
        gVar.i = this.e.i;
        return gVar;
    }

    public final int w() {
        int i2;
        v03.c0 c0Var = this.e.a;
        return (c0Var.y == 1 || (i2 = c0Var.z) == 2) ? c0Var.z : i2 == 1 ? 3 : 1;
    }

    public final Path.FillType x() {
        int i2 = this.e.a.K;
        return i2 == 0 ? Path.FillType.WINDING : t6.b(i2) != 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    public final v03.a y() {
        g gVar = this.e;
        v03.a aVar = gVar.g;
        return aVar != null ? aVar : gVar.f;
    }

    public final boolean z(v03.c0 c0Var, long j2) {
        return (j2 & c0Var.a) != 0;
    }
}
