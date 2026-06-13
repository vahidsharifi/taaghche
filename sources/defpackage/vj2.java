package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vj2 extends po1<PointF> {
    public final PointF i;

    public vj2(List<oo1<PointF>> list) {
        super(list);
        this.i = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ej
    public final Object g(oo1 oo1Var, float f) {
        T t;
        T t2 = oo1Var.b;
        if (t2 == 0 || (t = oo1Var.c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) t2;
        PointF pointF2 = (PointF) t;
        ux1<A> ux1Var = this.e;
        if (ux1Var != 0) {
            oo1Var.f.floatValue();
            e();
            PointF pointF3 = (PointF) ux1Var.a(pointF, pointF2);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = this.i;
        float f2 = pointF.x;
        float fB = ad0.b(pointF2.x, f2, f, f2);
        float f3 = pointF.y;
        pointF4.set(fB, ((pointF2.y - f3) * f) + f3);
        return this.i;
    }
}
