package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gz0 extends po1<Float> {
    public gz0(List<oo1<Float>> list) {
        super(list);
    }

    @Override // defpackage.ej
    public final Object g(oo1 oo1Var, float f) {
        return Float.valueOf(l(oo1Var, f));
    }

    public final float k() {
        return l(b(), d());
    }

    public final float l(oo1<Float> oo1Var, float f) {
        if (oo1Var.b == null || oo1Var.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        ux1<A> ux1Var = this.e;
        if (ux1Var != 0) {
            oo1Var.f.floatValue();
            Float f2 = oo1Var.b;
            Float f3 = oo1Var.c;
            e();
            Float f4 = (Float) ux1Var.a(f2, f3);
            if (f4 != null) {
                return f4.floatValue();
            }
        }
        if (oo1Var.g == -3987645.8f) {
            oo1Var.g = oo1Var.b.floatValue();
        }
        float f5 = oo1Var.g;
        if (oo1Var.h == -3987645.8f) {
            oo1Var.h = oo1Var.c.floatValue();
        }
        float f6 = oo1Var.h;
        PointF pointF = n32.a;
        return ad0.b(f6, f5, f, f5);
    }
}
