package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ej;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class xn3 {
    public final Matrix a = new Matrix();
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;

    @NonNull
    public ej<PointF, PointF> f;

    @NonNull
    public ej<?, PointF> g;

    @NonNull
    public ej<r13, r13> h;

    @NonNull
    public ej<Float, Float> i;

    @NonNull
    public ej<Integer, Integer> j;

    @Nullable
    public gz0 k;

    @Nullable
    public gz0 l;

    @Nullable
    public ej<?, Float> m;

    @Nullable
    public ej<?, Float> n;

    public xn3(x7 x7Var) {
        o7 o7Var = x7Var.a;
        this.f = o7Var == null ? null : o7Var.a();
        z7<PointF, PointF> z7Var = x7Var.b;
        this.g = z7Var == null ? null : z7Var.a();
        r7 r7Var = x7Var.c;
        this.h = r7Var == null ? null : r7Var.a();
        l7 l7Var = x7Var.d;
        this.i = l7Var == null ? null : l7Var.a();
        l7 l7Var2 = x7Var.f;
        gz0 gz0Var = l7Var2 == null ? null : (gz0) l7Var2.a();
        this.k = gz0Var;
        if (gz0Var != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        l7 l7Var3 = x7Var.g;
        this.l = l7Var3 == null ? null : (gz0) l7Var3.a();
        n7 n7Var = x7Var.e;
        if (n7Var != null) {
            this.j = n7Var.a();
        }
        l7 l7Var4 = x7Var.h;
        if (l7Var4 != null) {
            this.m = l7Var4.a();
        } else {
            this.m = null;
        }
        l7 l7Var5 = x7Var.i;
        if (l7Var5 != null) {
            this.n = l7Var5.a();
        } else {
            this.n = null;
        }
    }

    public final void a(gj gjVar) {
        gjVar.d(this.j);
        gjVar.d(this.m);
        gjVar.d(this.n);
        gjVar.d(this.f);
        gjVar.d(this.g);
        gjVar.d(this.h);
        gjVar.d(this.i);
        gjVar.d(this.k);
        gjVar.d(this.l);
    }

    public final void b(ej.a aVar) {
        ej<Integer, Integer> ejVar = this.j;
        if (ejVar != null) {
            ejVar.a(aVar);
        }
        ej<?, Float> ejVar2 = this.m;
        if (ejVar2 != null) {
            ejVar2.a(aVar);
        }
        ej<?, Float> ejVar3 = this.n;
        if (ejVar3 != null) {
            ejVar3.a(aVar);
        }
        ej<PointF, PointF> ejVar4 = this.f;
        if (ejVar4 != null) {
            ejVar4.a(aVar);
        }
        ej<?, PointF> ejVar5 = this.g;
        if (ejVar5 != null) {
            ejVar5.a(aVar);
        }
        ej<r13, r13> ejVar6 = this.h;
        if (ejVar6 != null) {
            ejVar6.a(aVar);
        }
        ej<Float, Float> ejVar7 = this.i;
        if (ejVar7 != null) {
            ejVar7.a(aVar);
        }
        gz0 gz0Var = this.k;
        if (gz0Var != null) {
            gz0Var.a(aVar);
        }
        gz0 gz0Var2 = this.l;
        if (gz0Var2 != null) {
            gz0Var2.a(aVar);
        }
    }

    public final <T> boolean c(T t, @Nullable ux1<T> ux1Var) {
        gz0 gz0Var;
        gz0 gz0Var2;
        ej<?, Float> ejVar;
        ej<?, Float> ejVar2;
        if (t == px1.e) {
            ej<PointF, PointF> ejVar3 = this.f;
            if (ejVar3 == null) {
                this.f = new bt3(ux1Var, new PointF());
                return true;
            }
            ejVar3.j(ux1Var);
            return true;
        }
        if (t == px1.f) {
            ej<?, PointF> ejVar4 = this.g;
            if (ejVar4 == null) {
                this.g = new bt3(ux1Var, new PointF());
                return true;
            }
            ejVar4.j(ux1Var);
            return true;
        }
        if (t == px1.k) {
            ej<r13, r13> ejVar5 = this.h;
            if (ejVar5 == null) {
                this.h = new bt3(ux1Var, new r13());
                return true;
            }
            ejVar5.j(ux1Var);
            return true;
        }
        if (t == px1.l) {
            ej<Float, Float> ejVar6 = this.i;
            if (ejVar6 == null) {
                this.i = new bt3(ux1Var, Float.valueOf(0.0f));
                return true;
            }
            ejVar6.j(ux1Var);
            return true;
        }
        if (t == px1.c) {
            ej<Integer, Integer> ejVar7 = this.j;
            if (ejVar7 == null) {
                this.j = new bt3(ux1Var, 100);
                return true;
            }
            ejVar7.j(ux1Var);
            return true;
        }
        if (t == px1.y && (ejVar2 = this.m) != null) {
            if (ejVar2 == null) {
                this.m = new bt3(ux1Var, 100);
                return true;
            }
            ejVar2.j(ux1Var);
            return true;
        }
        if (t == px1.z && (ejVar = this.n) != null) {
            if (ejVar == null) {
                this.n = new bt3(ux1Var, 100);
                return true;
            }
            ejVar.j(ux1Var);
            return true;
        }
        if (t == px1.m && (gz0Var2 = this.k) != null) {
            if (gz0Var2 == null) {
                this.k = new gz0(Collections.singletonList(new oo1(Float.valueOf(0.0f))));
            }
            this.k.j(ux1Var);
            return true;
        }
        if (t != px1.n || (gz0Var = this.l) == null) {
            return false;
        }
        if (gz0Var == null) {
            this.l = new gz0(Collections.singletonList(new oo1(Float.valueOf(0.0f))));
        }
        this.l.j(ux1Var);
        return true;
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    public final Matrix e() {
        this.a.reset();
        ej<?, PointF> ejVar = this.g;
        if (ejVar != null) {
            PointF pointFF = ejVar.f();
            float f = pointFF.x;
            if (f != 0.0f || pointFF.y != 0.0f) {
                this.a.preTranslate(f, pointFF.y);
            }
        }
        ej<Float, Float> ejVar2 = this.i;
        if (ejVar2 != null) {
            float fFloatValue = ejVar2 instanceof bt3 ? ejVar2.f().floatValue() : ((gz0) ejVar2).k();
            if (fFloatValue != 0.0f) {
                this.a.preRotate(fFloatValue);
            }
        }
        if (this.k != null) {
            float fCos = this.l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r0.k()) + 90.0f));
            float fSin = this.l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r4.k()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(this.k.k()));
            d();
            float[] fArr = this.e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.b.setValues(fArr);
            d();
            float[] fArr2 = this.e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.c.setValues(fArr2);
            d();
            float[] fArr3 = this.e;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.d.setValues(fArr3);
            this.c.preConcat(this.b);
            this.d.preConcat(this.c);
            this.a.preConcat(this.d);
        }
        ej<r13, r13> ejVar3 = this.h;
        if (ejVar3 != null) {
            r13 r13VarF = ejVar3.f();
            float f3 = r13VarF.a;
            if (f3 != 1.0f || r13VarF.b != 1.0f) {
                this.a.preScale(f3, r13VarF.b);
            }
        }
        ej<PointF, PointF> ejVar4 = this.f;
        if (ejVar4 != null) {
            PointF pointFF2 = ejVar4.f();
            float f4 = pointFF2.x;
            if (f4 != 0.0f || pointFF2.y != 0.0f) {
                this.a.preTranslate(-f4, -pointFF2.y);
            }
        }
        return this.a;
    }

    public final Matrix f(float f) {
        ej<?, PointF> ejVar = this.g;
        PointF pointFF = ejVar == null ? null : ejVar.f();
        ej<r13, r13> ejVar2 = this.h;
        r13 r13VarF = ejVar2 == null ? null : ejVar2.f();
        this.a.reset();
        if (pointFF != null) {
            this.a.preTranslate(pointFF.x * f, pointFF.y * f);
        }
        if (r13VarF != null) {
            double d = f;
            this.a.preScale((float) Math.pow(r13VarF.a, d), (float) Math.pow(r13VarF.b, d));
        }
        ej<Float, Float> ejVar3 = this.i;
        if (ejVar3 != null) {
            float fFloatValue = ejVar3.f().floatValue();
            ej<PointF, PointF> ejVar4 = this.f;
            PointF pointFF2 = ejVar4 != null ? ejVar4.f() : null;
            this.a.preRotate(fFloatValue * f, pointFF2 == null ? 0.0f : pointFF2.x, pointFF2 != null ? pointFF2.y : 0.0f);
        }
        return this.a;
    }
}
