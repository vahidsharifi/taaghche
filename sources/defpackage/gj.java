package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.bg2;
import defpackage.ej;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class gj implements ao0, ej.a, io1 {
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final ap1 c = new ap1(1);
    public final ap1 d = new ap1(1, PorterDuff.Mode.DST_IN);
    public final ap1 e = new ap1(1, PorterDuff.Mode.DST_OUT);
    public final ap1 f;
    public final ap1 g;
    public final RectF h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final String l;
    public final Matrix m;
    public final kx1 n;
    public final hp1 o;

    @Nullable
    public i02 p;

    @Nullable
    public gz0 q;

    @Nullable
    public gj r;

    @Nullable
    public gj s;
    public List<gj> t;
    public final List<ej<?, ?>> u;
    public final xn3 v;
    public boolean w;

    public gj(kx1 kx1Var, hp1 hp1Var) {
        ap1 ap1Var = new ap1(1);
        this.f = ap1Var;
        this.g = new ap1(PorterDuff.Mode.CLEAR);
        this.h = new RectF();
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.m = new Matrix();
        this.u = new ArrayList();
        this.w = true;
        this.n = kx1Var;
        this.o = hp1Var;
        this.l = h0.a(new StringBuilder(), hp1Var.c, "#draw");
        if (hp1Var.u == 3) {
            ap1Var.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            ap1Var.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        x7 x7Var = hp1Var.i;
        x7Var.getClass();
        xn3 xn3Var = new xn3(x7Var);
        this.v = xn3Var;
        xn3Var.b(this);
        List<h02> list = hp1Var.h;
        if (list != null && !list.isEmpty()) {
            i02 i02Var = new i02(hp1Var.h);
            this.p = i02Var;
            Iterator it = ((List) i02Var.a).iterator();
            while (it.hasNext()) {
                ((ej) it.next()).a(this);
            }
            for (ej<?, ?> ejVar : (List) this.p.b) {
                d(ejVar);
                ejVar.a(this);
            }
        }
        if (this.o.t.isEmpty()) {
            q(true);
            return;
        }
        gz0 gz0Var = new gz0(this.o.t);
        this.q = gz0Var;
        gz0Var.b = true;
        gz0Var.a(new fj(this));
        q(this.q.f().floatValue() == 1.0f);
        d(this.q);
    }

    @Override // ej.a
    public final void a() {
        this.n.invalidateSelf();
    }

    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
    }

    @Override // defpackage.ao0
    @CallSuper
    public void c(RectF rectF, Matrix matrix, boolean z) {
        this.h.set(0.0f, 0.0f, 0.0f, 0.0f);
        h();
        this.m.set(matrix);
        if (z) {
            List<gj> list = this.t;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else {
                        this.m.preConcat(this.t.get(size).v.e());
                    }
                }
            } else {
                gj gjVar = this.s;
                if (gjVar != null) {
                    this.m.preConcat(gjVar.v.e());
                }
            }
        }
        this.m.preConcat(this.v.e());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ej<?, ?>>] */
    public final void d(@Nullable ej<?, ?> ejVar) {
        if (ejVar == null) {
            return;
        }
        this.u.add(ejVar);
    }

    @CallSuper
    public <T> void e(T t, @Nullable ux1<T> ux1Var) {
        this.v.c(t, ux1Var);
    }

    @Override // defpackage.io1
    public final void f(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        if (ho1Var.e(this.o.c, i)) {
            if (!"__container".equals(this.o.c)) {
                ho1Var2 = ho1Var2.a(this.o.c);
                if (ho1Var.c(this.o.c, i)) {
                    list.add(ho1Var2.g(this));
                }
            }
            if (ho1Var.f(this.o.c, i)) {
                o(ho1Var, ho1Var.d(this.o.c, i) + i, list, ho1Var2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x03ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024d  */
    @Override // defpackage.ao0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(android.graphics.Canvas r17, android.graphics.Matrix r18, int r19) {
        /*
            Method dump skipped, instruction units count: 1003
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj.g(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    @Override // defpackage.b90
    public final String getName() {
        return this.o.c;
    }

    public final void h() {
        if (this.t != null) {
            return;
        }
        if (this.s == null) {
            this.t = Collections.emptyList();
            return;
        }
        this.t = new ArrayList();
        for (gj gjVar = this.s; gjVar != null; gjVar = gjVar.s) {
            this.t.add(gjVar);
        }
    }

    public final void i(Canvas canvas) {
        RectF rectF = this.h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.g);
        xo1.a();
    }

    public abstract void j(Canvas canvas, Matrix matrix, int i);

    public final boolean k() {
        i02 i02Var = this.p;
        return (i02Var == null || ((List) i02Var.a).isEmpty()) ? false : true;
    }

    public final boolean l() {
        return this.r != null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.HashMap, java.util.Map<java.lang.String, n12>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.HashMap, java.util.Map<java.lang.String, n12>] */
    public final void m() {
        bg2 bg2Var = this.n.b.a;
        String str = this.o.c;
        if (bg2Var.a) {
            n12 n12Var = (n12) bg2Var.c.get(str);
            if (n12Var == null) {
                n12Var = new n12();
                bg2Var.c.put(str, n12Var);
            }
            int i = n12Var.a + 1;
            n12Var.a = i;
            if (i == Integer.MAX_VALUE) {
                n12Var.a = i / 2;
            }
            if (str.equals("__container")) {
                Iterator<bg2.a> it = bg2Var.b.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ej<?, ?>>] */
    public final void n(ej<?, ?> ejVar) {
        this.u.remove(ejVar);
    }

    public void o(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList, java.util.List<ej<?, ?>>] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList, java.util.List<ej<?, ?>>] */
    public void p(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        xn3 xn3Var = this.v;
        ej<Integer, Integer> ejVar = xn3Var.j;
        if (ejVar != null) {
            ejVar.i(f);
        }
        ej<?, Float> ejVar2 = xn3Var.m;
        if (ejVar2 != null) {
            ejVar2.i(f);
        }
        ej<?, Float> ejVar3 = xn3Var.n;
        if (ejVar3 != null) {
            ejVar3.i(f);
        }
        ej<PointF, PointF> ejVar4 = xn3Var.f;
        if (ejVar4 != null) {
            ejVar4.i(f);
        }
        ej<?, PointF> ejVar5 = xn3Var.g;
        if (ejVar5 != null) {
            ejVar5.i(f);
        }
        ej<r13, r13> ejVar6 = xn3Var.h;
        if (ejVar6 != null) {
            ejVar6.i(f);
        }
        ej<Float, Float> ejVar7 = xn3Var.i;
        if (ejVar7 != null) {
            ejVar7.i(f);
        }
        gz0 gz0Var = xn3Var.k;
        if (gz0Var != null) {
            gz0Var.i(f);
        }
        gz0 gz0Var2 = xn3Var.l;
        if (gz0Var2 != null) {
            gz0Var2.i(f);
        }
        if (this.p != null) {
            for (int i = 0; i < ((List) this.p.a).size(); i++) {
                ((ej) ((List) this.p.a).get(i)).i(f);
            }
        }
        float f2 = this.o.m;
        if (f2 != 0.0f) {
            f /= f2;
        }
        gz0 gz0Var3 = this.q;
        if (gz0Var3 != null) {
            gz0Var3.i(f / f2);
        }
        gj gjVar = this.r;
        if (gjVar != null) {
            gjVar.p(gjVar.o.m * f);
        }
        for (int i2 = 0; i2 < this.u.size(); i2++) {
            ((ej) this.u.get(i2)).i(f);
        }
    }

    public final void q(boolean z) {
        if (z != this.w) {
            this.w = z;
            this.n.invalidateSelf();
        }
    }
}
