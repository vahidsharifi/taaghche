package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p13 extends po1<r13> {
    public final r13 i;

    public p13(List<oo1<r13>> list) {
        super(list);
        this.i = new r13();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ej
    public final Object g(oo1 oo1Var, float f) {
        T t;
        T t2 = oo1Var.b;
        if (t2 == 0 || (t = oo1Var.c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        r13 r13Var = (r13) t2;
        r13 r13Var2 = (r13) t;
        ux1<A> ux1Var = this.e;
        if (ux1Var != 0) {
            oo1Var.f.floatValue();
            e();
            r13 r13Var3 = (r13) ux1Var.a(r13Var, r13Var2);
            if (r13Var3 != null) {
                return r13Var3;
            }
        }
        r13 r13Var4 = this.i;
        float f2 = r13Var.a;
        float f3 = r13Var2.a;
        PointF pointF = n32.a;
        float fB = ad0.b(f3, f2, f, f2);
        float f4 = r13Var.b;
        float fB2 = ad0.b(r13Var2.b, f4, f, f4);
        r13Var4.a = fB;
        r13Var4.b = fB2;
        return r13Var4;
    }
}
