package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import defpackage.ej;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class sv2 implements ao0, nf2, q71, ej.a, jo1 {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final kx1 c;
    public final gj d;
    public final String e;
    public final boolean f;
    public final ej<Float, Float> g;
    public final ej<Float, Float> h;
    public final xn3 i;
    public j90 j;

    public sv2(kx1 kx1Var, gj gjVar, rv2 rv2Var) {
        this.c = kx1Var;
        this.d = gjVar;
        this.e = rv2Var.a;
        this.f = rv2Var.e;
        ej<Float, Float> ejVarA = rv2Var.b.a();
        this.g = (gz0) ejVarA;
        gjVar.d(ejVarA);
        ejVarA.a(this);
        ej<Float, Float> ejVarA2 = rv2Var.c.a();
        this.h = (gz0) ejVarA2;
        gjVar.d(ejVarA2);
        ejVarA2.a(this);
        x7 x7Var = rv2Var.d;
        x7Var.getClass();
        xn3 xn3Var = new xn3(x7Var);
        this.i = xn3Var;
        xn3Var.a(gjVar);
        xn3Var.b(this);
    }

    @Override // ej.a
    public final void a() {
        this.c.invalidateSelf();
    }

    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
        this.j.b(list, list2);
    }

    @Override // defpackage.ao0
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        this.j.c(rectF, matrix, z);
    }

    @Override // defpackage.q71
    public final void d(ListIterator<b90> listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new j90(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        if (this.i.c(t, ux1Var)) {
            return;
        }
        if (t == px1.q) {
            this.g.j(ux1Var);
        } else if (t == px1.r) {
            this.h.j(ux1Var);
        }
    }

    @Override // defpackage.io1
    public final void f(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        n32.e(ho1Var, i, list, ho1Var2, this);
    }

    @Override // defpackage.ao0
    public final void g(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.g.f().floatValue();
        float fFloatValue2 = this.h.f().floatValue();
        float fFloatValue3 = this.i.m.f().floatValue() / 100.0f;
        float fFloatValue4 = this.i.n.f().floatValue() / 100.0f;
        int i2 = (int) fFloatValue;
        while (true) {
            i2--;
            if (i2 < 0) {
                return;
            }
            this.a.set(matrix);
            float f = i2;
            this.a.preConcat(this.i.f(f + fFloatValue2));
            PointF pointF = n32.a;
            this.j.g(canvas, this.a, (int) ((((fFloatValue4 - fFloatValue3) * (f / fFloatValue)) + fFloatValue3) * i));
        }
    }

    @Override // defpackage.b90
    public final String getName() {
        return this.e;
    }

    @Override // defpackage.nf2
    public final Path getPath() {
        Path path = this.j.getPath();
        this.b.reset();
        float fFloatValue = this.g.f().floatValue();
        float fFloatValue2 = this.h.f().floatValue();
        int i = (int) fFloatValue;
        while (true) {
            i--;
            if (i < 0) {
                return this.b;
            }
            this.a.set(this.i.f(i + fFloatValue2));
            this.b.addPath(path, this.a);
        }
    }
}
