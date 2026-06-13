package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class rf2 extends oo1<PointF> {

    @Nullable
    public Path o;
    public final oo1<PointF> p;

    public rf2(cx1 cx1Var, oo1<PointF> oo1Var) {
        super(cx1Var, oo1Var.b, oo1Var.c, oo1Var.d, oo1Var.e, oo1Var.f);
        this.p = oo1Var;
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        T t;
        T t2 = this.c;
        boolean z = (t2 == 0 || (t = this.b) == 0 || !((PointF) t).equals(((PointF) t2).x, ((PointF) t2).y)) ? false : true;
        T t3 = this.c;
        if (t3 == 0 || z) {
            return;
        }
        PointF pointF = (PointF) this.b;
        PointF pointF2 = (PointF) t3;
        oo1<PointF> oo1Var = this.p;
        PointF pointF3 = oo1Var.m;
        PointF pointF4 = oo1Var.n;
        PathMeasure pathMeasure = ys3.a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f = pointF3.x + pointF.x;
            float f2 = pointF.y + pointF3.y;
            float f3 = pointF2.x;
            float f4 = f3 + pointF4.x;
            float f5 = pointF2.y;
            path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
        }
        this.o = path;
    }
}
