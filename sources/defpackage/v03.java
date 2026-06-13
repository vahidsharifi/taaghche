package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import defpackage.pt;
import defpackage.w03;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public final class v03 {
    public d0 a = null;
    public pt.e b = new pt.e();
    public Map<String, l0> c = new HashMap();

    public static class a implements Cloneable {
        public float a;
        public float b;
        public float c;
        public float d;

        public a(float f, float f2, float f3, float f4) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        public static a b(float f, float f2, float f3, float f4) {
            return new a(f, f2, f3 - f, f4 - f2);
        }

        public final String toString() {
            StringBuilder sbA = p12.a("[");
            sbA.append(this.a);
            sbA.append(" ");
            sbA.append(this.b);
            sbA.append(" ");
            sbA.append(this.c);
            sbA.append(" ");
            sbA.append(this.d);
            sbA.append("]");
            return sbA.toString();
        }
    }

    public static class a0 extends j0 implements h0 {
        @Override // v03.h0
        public final List<l0> a() {
            return Collections.EMPTY_LIST;
        }

        @Override // v03.h0
        public final void h(l0 l0Var) {
        }
    }

    public static class a1 extends l0 implements v0 {
        public String c;

        public a1(String str) {
            this.c = str;
        }

        @Override // v03.v0
        public final z0 f() {
            return null;
        }

        @Override // v03.l0
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(a1.class.getSimpleName());
            sb.append(" '");
            return defpackage.h0.a(sb, this.c, "'");
        }
    }

    public static class b {
        public n a;
        public n b;
        public n c;
        public n d;

        public b(n nVar, n nVar2, n nVar3, n nVar4) {
            this.a = nVar;
            this.b = nVar2;
            this.c = nVar3;
            this.d = nVar4;
        }
    }

    public static class b0 extends j0 implements h0 {
        public Float h;

        @Override // v03.h0
        public final List<l0> a() {
            return Collections.EMPTY_LIST;
        }

        @Override // v03.h0
        public final void h(l0 l0Var) {
        }
    }

    public static class b1 extends k {
        public String o;
        public n p;
        public n q;
        public n r;
        public n s;
    }

    public static class c extends j {
        public n o;
        public n p;
        public n q;
    }

    public static class c0 implements Cloneable {
        public Boolean A;
        public b B;
        public String C;
        public String D;
        public String E;
        public Boolean F;
        public Boolean G;
        public m0 H;
        public float I;
        public String J;
        public int K;
        public String L;
        public m0 M;
        public float N;
        public m0 O;
        public Float P;
        public int Q;
        public long a = 0;
        public m0 b;
        public int c;
        public float d;
        public m0 e;
        public float f;
        public n g;
        public int h;
        public int i;
        public float j;
        public n[] k;
        public n l;
        public float m;
        public e n;
        public List<String> o;
        public n p;
        public Integer q;
        public int r;
        public int s;
        public int y;
        public int z;

        public static c0 b() {
            c0 c0Var = new c0();
            c0Var.a = -1L;
            e eVar = e.b;
            c0Var.b = eVar;
            c0Var.c = 1;
            c0Var.d = 1.0f;
            c0Var.e = null;
            c0Var.f = 1.0f;
            c0Var.g = new n(1.0f);
            c0Var.h = 1;
            c0Var.i = 1;
            c0Var.j = 4.0f;
            c0Var.k = null;
            c0Var.l = new n(0.0f);
            c0Var.m = 1.0f;
            c0Var.n = eVar;
            c0Var.o = null;
            c0Var.p = new n(12.0f, 7);
            c0Var.q = 400;
            c0Var.r = 1;
            c0Var.s = 1;
            c0Var.y = 1;
            c0Var.z = 1;
            Boolean bool = Boolean.TRUE;
            c0Var.A = bool;
            c0Var.B = null;
            c0Var.C = null;
            c0Var.D = null;
            c0Var.E = null;
            c0Var.F = bool;
            c0Var.G = bool;
            c0Var.H = eVar;
            c0Var.I = 1.0f;
            c0Var.J = null;
            c0Var.K = 1;
            c0Var.L = null;
            c0Var.M = null;
            c0Var.N = 1.0f;
            c0Var.O = null;
            c0Var.P = Float.valueOf(1.0f);
            c0Var.Q = 1;
            return c0Var;
        }

        public final Object clone() {
            try {
                c0 c0Var = (c0) super.clone();
                n[] nVarArr = this.k;
                if (nVarArr != null) {
                    c0Var.k = (n[]) nVarArr.clone();
                }
                return c0Var;
            } catch (CloneNotSupportedException e) {
                throw new InternalError(e.toString());
            }
        }
    }

    public static class c1 extends p0 implements r {
    }

    public static class d extends k implements r {
        public Boolean o;
    }

    public static class d0 extends p0 {
        public n p;
        public n q;
        public n r;
        public n s;
    }

    public static class e extends m0 {
        public static final e b = new e(0);
        public int a;

        public e(int i) {
            this.a = i;
        }

        public final String toString() {
            return String.format("#%06x", Integer.valueOf(this.a));
        }
    }

    public interface e0 {
        Set<String> b();

        void c(Set<String> set);

        String d();

        void e(Set<String> set);

        void g(Set<String> set);

        Set<String> getRequiredFeatures();

        void i(String str);

        void k(Set<String> set);

        Set<String> l();

        Set<String> m();
    }

    public static class f extends m0 {
        public static f a = new f();
    }

    public static class f0 extends i0 implements h0, e0 {
        public List<l0> i = new ArrayList();
        public Set<String> j = null;
        public String k = null;
        public Set<String> l = null;
        public Set<String> m = null;

        @Override // v03.h0
        public final List<l0> a() {
            return this.i;
        }

        @Override // v03.e0
        public final Set<String> b() {
            return null;
        }

        @Override // v03.e0
        public final void c(Set<String> set) {
            this.l = set;
        }

        @Override // v03.e0
        public final String d() {
            return this.k;
        }

        @Override // v03.e0
        public final void e(Set<String> set) {
            this.m = set;
        }

        @Override // v03.e0
        public final void g(Set<String> set) {
            this.j = set;
        }

        @Override // v03.e0
        public final Set<String> getRequiredFeatures() {
            return this.j;
        }

        @Override // v03.h0
        public void h(l0 l0Var) {
            this.i.add(l0Var);
            this.a.d((j0) l0Var);
        }

        @Override // v03.e0
        public final void i(String str) {
            this.k = str;
        }

        @Override // v03.e0
        public final void k(Set<String> set) {
        }

        @Override // v03.e0
        public final Set<String> l() {
            return this.l;
        }

        @Override // v03.e0
        public final Set<String> m() {
            return this.m;
        }
    }

    public static class g extends k implements r {
    }

    public static class g0 extends i0 implements e0 {
        public Set<String> i = null;
        public String j = null;
        public Set<String> k = null;
        public Set<String> l = null;
        public Set<String> m = null;

        @Override // v03.e0
        public final Set<String> b() {
            return this.k;
        }

        @Override // v03.e0
        public final void c(Set<String> set) {
            this.l = set;
        }

        @Override // v03.e0
        public final String d() {
            return this.j;
        }

        @Override // v03.e0
        public final void e(Set<String> set) {
            this.m = set;
        }

        @Override // v03.e0
        public final void g(Set<String> set) {
            this.i = set;
        }

        @Override // v03.e0
        public final Set<String> getRequiredFeatures() {
            return this.i;
        }

        @Override // v03.e0
        public final void i(String str) {
            this.j = str;
        }

        @Override // v03.e0
        public final void k(Set<String> set) {
            this.k = set;
        }

        @Override // v03.e0
        public final Set<String> l() {
            return this.l;
        }

        @Override // v03.e0
        public final Set<String> m() {
            return this.m;
        }
    }

    public static class h extends j {
        public n o;
        public n p;
        public n q;
        public n r;
    }

    public interface h0 {
        List<l0> a();

        void h(l0 l0Var);
    }

    public static class i extends j0 implements h0 {
        public List<l0> h = new ArrayList();
        public Boolean i;
        public Matrix j;
        public int k;
        public String l;

        @Override // v03.h0
        public final List<l0> a() {
            return this.h;
        }

        @Override // v03.h0
        public final void h(l0 l0Var) throws SAXException {
            if (l0Var instanceof b0) {
                this.h.add(l0Var);
                this.a.d((j0) l0Var);
            } else {
                throw new SAXException("Gradient elements cannot contain " + l0Var + " elements.");
            }
        }
    }

    public static class i0 extends j0 {
        public a h = null;
    }

    public static abstract class j extends g0 implements l {
        public Matrix n;

        @Override // v03.l
        public final void j(Matrix matrix) {
            this.n = matrix;
        }
    }

    public static class j0 extends l0 {
        public String c = null;
        public Boolean d = null;
        public c0 e = null;
        public c0 f = null;
        public List<String> g = null;
    }

    public static class k extends f0 implements l {
        public Matrix n;

        @Override // v03.l
        public final void j(Matrix matrix) {
            this.n = matrix;
        }
    }

    public static class k0 extends i {
        public n m;
        public n n;
        public n o;
        public n p;
    }

    public interface l {
        void j(Matrix matrix);
    }

    public static class l0 {
        public v03 a;
        public h0 b;

        public String toString() {
            return getClass().getSimpleName();
        }
    }

    public static class m extends n0 implements l {
        public String o;
        public n p;
        public n q;
        public n r;
        public n s;
        public Matrix t;

        @Override // v03.l
        public final void j(Matrix matrix) {
            this.t = matrix;
        }
    }

    public static abstract class m0 implements Cloneable {
    }

    public static class n0 extends f0 {
        public sk2 n = null;
    }

    public static class o extends j {
        public n o;
        public n p;
        public n q;
        public n r;
    }

    public static class o0 extends i {
        public n m;
        public n n;
        public n o;
        public n p;
        public n q;
    }

    public static class p extends p0 implements r {
        public boolean p;
        public n q;
        public n r;
        public n s;
        public n t;
        public Float u;
    }

    public static class p0 extends n0 {
        public a o;
    }

    public static class q extends f0 implements r {
        public Boolean n;
        public Boolean o;
        public n p;
        public n q;
        public n r;
        public n s;
    }

    public static class q0 extends k {
    }

    public interface r {
    }

    public static class r0 extends p0 implements r {
    }

    public static class s extends m0 {
        public String a;
        public m0 b;

        public s(String str, m0 m0Var) {
            this.a = str;
            this.b = m0Var;
        }

        public final String toString() {
            return this.a + " " + this.b;
        }
    }

    public static class s0 extends w0 implements v0 {
        public String n;
        public z0 o;

        @Override // v03.v0
        public final z0 f() {
            return this.o;
        }
    }

    public static class t extends j {
        public u o;
    }

    public static class t0 extends y0 implements v0 {
        public z0 r;

        @Override // v03.v0
        public final z0 f() {
            return this.r;
        }
    }

    public static class u implements v {
        public int b;
        public int d;
        public byte[] a = new byte[64];
        public float[] c = new float[64];

        @Override // v03.v
        public final void a(float f, float f2, float f3, float f4) {
            f((byte) 3);
            g(f);
            g(f2);
            g(f3);
            g(f4);
        }

        @Override // v03.v
        public final void b(float f, float f2) {
            f((byte) 0);
            g(f);
            g(f2);
        }

        @Override // v03.v
        public final void c(float f, float f2, float f3, float f4, float f5, float f6) {
            f((byte) 2);
            g(f);
            g(f2);
            g(f3);
            g(f4);
            g(f5);
            g(f6);
        }

        @Override // v03.v
        public final void close() {
            f((byte) 8);
        }

        @Override // v03.v
        public final void d(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            f((byte) ((z ? 2 : 0) | 4 | (z2 ? 1 : 0)));
            g(f);
            g(f2);
            g(f3);
            g(f4);
            g(f5);
        }

        @Override // v03.v
        public final void e(float f, float f2) {
            f((byte) 1);
            g(f);
            g(f2);
        }

        public final void f(byte b) {
            int i = this.b;
            byte[] bArr = this.a;
            if (i == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.a = bArr2;
            }
            byte[] bArr3 = this.a;
            int i2 = this.b;
            bArr3[i2] = b;
            this.b = i2 + 1;
        }

        public final void g(float f) {
            int i = this.d;
            float[] fArr = this.c;
            if (i == fArr.length) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.c = fArr2;
            }
            float[] fArr3 = this.c;
            int i2 = this.d;
            fArr3[i2] = f;
            this.d = i2 + 1;
        }

        public final void h(v vVar) {
            int i;
            int i2 = 0;
            for (int i3 = 0; i3 < this.b; i3++) {
                byte b = this.a[i3];
                if (b == 0) {
                    float[] fArr = this.c;
                    int i4 = i2 + 1;
                    i = i4 + 1;
                    vVar.b(fArr[i2], fArr[i4]);
                } else if (b != 1) {
                    if (b == 2) {
                        float[] fArr2 = this.c;
                        int i5 = i2 + 1;
                        float f = fArr2[i2];
                        int i6 = i5 + 1;
                        float f2 = fArr2[i5];
                        int i7 = i6 + 1;
                        float f3 = fArr2[i6];
                        int i8 = i7 + 1;
                        float f4 = fArr2[i7];
                        int i9 = i8 + 1;
                        float f5 = fArr2[i8];
                        i2 = i9 + 1;
                        vVar.c(f, f2, f3, f4, f5, fArr2[i9]);
                    } else if (b == 3) {
                        float[] fArr3 = this.c;
                        int i10 = i2 + 1;
                        int i11 = i10 + 1;
                        int i12 = i11 + 1;
                        vVar.a(fArr3[i2], fArr3[i10], fArr3[i11], fArr3[i12]);
                        i2 = i12 + 1;
                    } else if (b != 8) {
                        boolean z = (b & 2) != 0;
                        boolean z2 = (b & 1) != 0;
                        float[] fArr4 = this.c;
                        int i13 = i2 + 1;
                        float f6 = fArr4[i2];
                        int i14 = i13 + 1;
                        float f7 = fArr4[i13];
                        int i15 = i14 + 1;
                        float f8 = fArr4[i14];
                        int i16 = i15 + 1;
                        vVar.d(f6, f7, f8, z, z2, fArr4[i15], fArr4[i16]);
                        i2 = i16 + 1;
                    } else {
                        vVar.close();
                    }
                } else {
                    float[] fArr5 = this.c;
                    int i17 = i2 + 1;
                    i = i17 + 1;
                    vVar.e(fArr5[i2], fArr5[i17]);
                }
                i2 = i;
            }
        }
    }

    public static class u0 extends y0 implements z0, l {
        public Matrix r;

        @Override // v03.l
        public final void j(Matrix matrix) {
            this.r = matrix;
        }
    }

    public interface v {
        void a(float f, float f2, float f3, float f4);

        void b(float f, float f2);

        void c(float f, float f2, float f3, float f4, float f5, float f6);

        void close();

        void d(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5);

        void e(float f, float f2);
    }

    public interface v0 {
        z0 f();
    }

    public static class w extends p0 implements r {
        public Boolean p;
        public Boolean q;
        public Matrix r;
        public n s;
        public n t;
        public n u;
        public n v;
        public String w;
    }

    public static class w0 extends f0 {
        @Override // v03.f0, v03.h0
        public final void h(l0 l0Var) throws SAXException {
            if (l0Var instanceof v0) {
                this.i.add(l0Var);
                this.a.d((j0) l0Var);
            } else {
                throw new SAXException("Text content elements cannot contain " + l0Var + " elements.");
            }
        }
    }

    public static class x extends j {
        public float[] o;
    }

    public static class x0 extends w0 implements v0 {
        public String n;
        public n o;
        public z0 p;

        @Override // v03.v0
        public final z0 f() {
            return this.p;
        }
    }

    public static class y extends x {
    }

    public static class y0 extends w0 {
        public List<n> n;
        public List<n> o;
        public List<n> p;
        public List<n> q;
    }

    public static class z extends j {
        public n o;
        public n p;
        public n q;
        public n r;
        public n s;
        public n t;
    }

    public interface z0 {
    }

    public static v03 b(Context context, int i2) {
        return c(context.getResources(), i2);
    }

    public static v03 c(Resources resources, int i2) {
        x03 x03Var = new x03();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(resources.openRawResource(i2));
        try {
            return x03Var.e(bufferedInputStream);
        } finally {
            try {
                bufferedInputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public final RectF a() {
        d0 d0Var = this.a;
        if (d0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        a aVar = d0Var.o;
        if (aVar == null) {
            return null;
        }
        aVar.getClass();
        float f2 = aVar.a;
        float f3 = aVar.b;
        return new RectF(f2, f3, aVar.c + f2, aVar.d + f3);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void d(j0 j0Var) {
        l0 l0VarPut;
        String str = j0Var.c;
        if (str == null || str.length() <= 0 || (l0VarPut = this.c.put(str, j0Var)) == null) {
            return;
        }
        l0VarPut.toString();
    }

    public final void e(Canvas canvas) {
        w03 w03Var = new w03(canvas, new a(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()));
        w03Var.d = this;
        w03Var.c = true;
        d0 d0Var = this.a;
        if (d0Var == null) {
            String.format("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        w03Var.e = new w03.g();
        w03Var.f = new Stack<>();
        w03Var.R(w03Var.e, c0.b());
        w03.g gVar = w03Var.e;
        gVar.f = w03Var.b;
        gVar.h = false;
        gVar.i = w03Var.c;
        w03Var.f.push((w03.g) gVar.clone());
        w03Var.i = new Stack<>();
        w03Var.j = new Stack<>();
        w03Var.h = new Stack<>();
        w03Var.g = new Stack<>();
        Boolean bool = d0Var.d;
        if (bool != null) {
            w03Var.e.h = bool.booleanValue();
        }
        w03Var.G(d0Var, d0Var.r, d0Var.s, d0Var.o, d0Var.n);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashMap, java.util.Map<java.lang.String, v03$l0>] */
    public final l0 f(String str) {
        if (str == null || str.length() <= 1 || !str.startsWith("#")) {
            return null;
        }
        String strSubstring = str.substring(1);
        return strSubstring.equals(this.a.c) ? this.a : (l0) this.c.get(strSubstring);
    }

    public final void g(float f2) {
        d0 d0Var = this.a;
        if (d0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        d0Var.s = new n(f2);
    }

    public final void h(float f2) {
        d0 d0Var = this.a;
        if (d0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        d0Var.r = new n(f2);
    }

    public static class n implements Cloneable {
        public float a;
        public int b;

        public n(float f, int i) {
            this.a = f;
            this.b = i;
        }

        public final float b(w03 w03Var) {
            if (this.b != 9) {
                return d(w03Var);
            }
            a aVarY = w03Var.y();
            if (aVarY == null) {
                return this.a;
            }
            float f = aVarY.c;
            if (f == aVarY.d) {
                return (this.a * f) / 100.0f;
            }
            return (this.a * ((float) (Math.sqrt((r7 * r7) + (f * f)) / 1.414213562373095d))) / 100.0f;
        }

        public final float c(w03 w03Var, float f) {
            return this.b == 9 ? (this.a * f) / 100.0f : d(w03Var);
        }

        public final float d(w03 w03Var) {
            float f;
            float textSize;
            switch (t6.b(this.b)) {
                case 0:
                    return this.a;
                case 1:
                    f = this.a;
                    textSize = w03Var.e.d.getTextSize();
                    break;
                case 2:
                    f = this.a;
                    textSize = w03Var.e.d.getTextSize() / 2.0f;
                    break;
                case 3:
                    float f2 = this.a;
                    w03Var.getClass();
                    return f2 * 96.0f;
                case 4:
                    float f3 = this.a;
                    w03Var.getClass();
                    return (f3 * 96.0f) / 2.54f;
                case 5:
                    float f4 = this.a;
                    w03Var.getClass();
                    return (f4 * 96.0f) / 25.4f;
                case 6:
                    float f5 = this.a;
                    w03Var.getClass();
                    return (f5 * 96.0f) / 72.0f;
                case 7:
                    float f6 = this.a;
                    w03Var.getClass();
                    return (f6 * 96.0f) / 6.0f;
                case 8:
                    a aVarY = w03Var.y();
                    return aVarY == null ? this.a : (this.a * aVarY.c) / 100.0f;
                default:
                    return this.a;
            }
            return textSize * f;
        }

        public final float e(w03 w03Var) {
            if (this.b != 9) {
                return d(w03Var);
            }
            a aVarY = w03Var.y();
            return aVarY == null ? this.a : (this.a * aVarY.d) / 100.0f;
        }

        public final boolean f() {
            return this.a < 0.0f;
        }

        public final boolean h() {
            return this.a == 0.0f;
        }

        public final String toString() {
            return String.valueOf(this.a) + jt0.c(this.b);
        }

        public n(float f) {
            this.a = f;
            this.b = 1;
        }
    }
}
