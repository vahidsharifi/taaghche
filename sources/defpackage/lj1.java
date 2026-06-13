package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class lj1 extends po1<Integer> {
    public lj1(List<oo1<Integer>> list) {
        super(list);
    }

    @Override // defpackage.ej
    public final Object g(oo1 oo1Var, float f) {
        return Integer.valueOf(k(oo1Var, f));
    }

    public final int k(oo1<Integer> oo1Var, float f) {
        if (oo1Var.b == null || oo1Var.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        ux1<A> ux1Var = this.e;
        if (ux1Var != 0) {
            oo1Var.f.floatValue();
            Integer num = oo1Var.b;
            Integer num2 = oo1Var.c;
            e();
            Integer num3 = (Integer) ux1Var.a(num, num2);
            if (num3 != null) {
                return num3.intValue();
            }
        }
        if (oo1Var.i == 784923401) {
            oo1Var.i = oo1Var.b.intValue();
        }
        int i = oo1Var.i;
        if (oo1Var.j == 784923401) {
            oo1Var.j = oo1Var.c.intValue();
        }
        int i2 = oo1Var.j;
        PointF pointF = n32.a;
        return (int) ((f * (i2 - i)) + i);
    }
}
