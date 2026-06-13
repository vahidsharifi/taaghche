package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import defpackage.ej;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ss2 implements ej.a, jo1, nf2 {
    public final String c;
    public final boolean d;
    public final kx1 e;
    public final ej<?, PointF> f;
    public final ej<?, PointF> g;
    public final ej<?, Float> h;
    public boolean j;
    public final Path a = new Path();
    public final RectF b = new RectF();
    public r70 i = new r70();

    public ss2(kx1 kx1Var, gj gjVar, ts2 ts2Var) {
        this.c = ts2Var.a;
        this.d = ts2Var.e;
        this.e = kx1Var;
        ej<PointF, PointF> ejVarA = ts2Var.b.a();
        this.f = ejVarA;
        ej<?, ?> ejVarA2 = ts2Var.c.a();
        this.g = (vj2) ejVarA2;
        ej<?, ?> ejVarA3 = ts2Var.d.a();
        this.h = (gz0) ejVarA3;
        gjVar.d(ejVarA);
        gjVar.d(ejVarA2);
        gjVar.d(ejVarA3);
        ejVarA.a(this);
        ejVarA2.a(this);
        ejVarA3.a(this);
    }

    @Override // ej.a
    public final void a() {
        this.j = false;
        this.e.invalidateSelf();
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
                    this.i.a(xo3Var);
                    xo3Var.d(this);
                }
            }
            i++;
        }
    }

    @Override // defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        if (t == px1.h) {
            this.g.j(ux1Var);
        } else if (t == px1.j) {
            this.f.j(ux1Var);
        } else if (t == px1.i) {
            this.h.j(ux1Var);
        }
    }

    @Override // defpackage.io1
    public final void f(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        n32.e(ho1Var, i, list, ho1Var2, this);
    }

    @Override // defpackage.b90
    public final String getName() {
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [ej<?, java.lang.Float>, gz0] */
    @Override // defpackage.nf2
    public final Path getPath() {
        if (this.j) {
            return this.a;
        }
        this.a.reset();
        if (this.d) {
            this.j = true;
            return this.a;
        }
        PointF pointFF = this.g.f();
        float f = pointFF.x / 2.0f;
        float f2 = pointFF.y / 2.0f;
        ?? r4 = this.h;
        float fK = r4 == 0 ? 0.0f : r4.k();
        float fMin = Math.min(f, f2);
        if (fK > fMin) {
            fK = fMin;
        }
        PointF pointFF2 = this.f.f();
        this.a.moveTo(pointFF2.x + f, (pointFF2.y - f2) + fK);
        this.a.lineTo(pointFF2.x + f, (pointFF2.y + f2) - fK);
        if (fK > 0.0f) {
            RectF rectF = this.b;
            float f3 = pointFF2.x + f;
            float f4 = fK * 2.0f;
            float f5 = pointFF2.y + f2;
            rectF.set(f3 - f4, f5 - f4, f3, f5);
            this.a.arcTo(this.b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((pointFF2.x - f) + fK, pointFF2.y + f2);
        if (fK > 0.0f) {
            RectF rectF2 = this.b;
            float f6 = pointFF2.x - f;
            float f7 = pointFF2.y + f2;
            float f8 = fK * 2.0f;
            rectF2.set(f6, f7 - f8, f8 + f6, f7);
            this.a.arcTo(this.b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(pointFF2.x - f, (pointFF2.y - f2) + fK);
        if (fK > 0.0f) {
            RectF rectF3 = this.b;
            float f9 = pointFF2.x - f;
            float f10 = pointFF2.y - f2;
            float f11 = fK * 2.0f;
            rectF3.set(f9, f10, f9 + f11, f11 + f10);
            this.a.arcTo(this.b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((pointFF2.x + f) - fK, pointFF2.y - f2);
        if (fK > 0.0f) {
            RectF rectF4 = this.b;
            float f12 = pointFF2.x + f;
            float f13 = fK * 2.0f;
            float f14 = pointFF2.y - f2;
            rectF4.set(f12 - f13, f14, f12, f13 + f14);
            this.a.arcTo(this.b, 270.0f, 90.0f, false);
        }
        this.a.close();
        this.i.b(this.a);
        this.j = true;
        return this.a;
    }
}
