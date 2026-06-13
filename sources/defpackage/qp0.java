package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import defpackage.ej;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qp0 implements nf2, ej.a, jo1 {
    public final String b;
    public final kx1 c;
    public final ej<?, PointF> d;
    public final ej<?, PointF> e;
    public final e30 f;
    public boolean h;
    public final Path a = new Path();
    public r70 g = new r70();

    public qp0(kx1 kx1Var, gj gjVar, e30 e30Var) {
        this.b = e30Var.a;
        this.c = kx1Var;
        ej<?, ?> ejVarA = e30Var.c.a();
        this.d = (vj2) ejVarA;
        ej<PointF, PointF> ejVarA2 = e30Var.b.a();
        this.e = ejVarA2;
        this.f = e30Var;
        gjVar.d(ejVarA);
        gjVar.d(ejVarA2);
        ejVarA.a(this);
        ejVarA2.a(this);
    }

    @Override // ej.a
    public final void a() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            b90 b90Var = (b90) arrayList.get(i);
            if (b90Var instanceof xo3) {
                xo3 xo3Var = (xo3) b90Var;
                if (xo3Var.c == 1) {
                    this.g.a(xo3Var);
                    xo3Var.d(this);
                }
            }
            i++;
        }
    }

    @Override // defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        if (t == px1.g) {
            this.d.j(ux1Var);
        } else if (t == px1.j) {
            this.e.j(ux1Var);
        }
    }

    @Override // defpackage.io1
    public final void f(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        n32.e(ho1Var, i, list, ho1Var2, this);
    }

    @Override // defpackage.b90
    public final String getName() {
        return this.b;
    }

    @Override // defpackage.nf2
    public final Path getPath() {
        if (this.h) {
            return this.a;
        }
        this.a.reset();
        if (this.f.e) {
            this.h = true;
            return this.a;
        }
        PointF pointFF = this.d.f();
        float f = pointFF.x / 2.0f;
        float f2 = pointFF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.a.reset();
        if (this.f.d) {
            float f5 = -f2;
            this.a.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.a.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.a.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.a.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.a.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.a.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.a.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.a.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.a.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.a.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFF2 = this.e.f();
        this.a.offset(pointFF2.x, pointFF2.y);
        this.a.close();
        this.g.b(this.a);
        this.h = true;
        return this.a;
    }
}
