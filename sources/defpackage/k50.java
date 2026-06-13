package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k50 extends po1<Integer> {
    public k50(List<oo1<Integer>> list) {
        super(list);
    }

    @Override // defpackage.ej
    public final Object g(oo1 oo1Var, float f) {
        return Integer.valueOf(k(oo1Var, f));
    }

    public final int k(oo1<Integer> oo1Var, float f) {
        Integer num = oo1Var.b;
        if (num == null || oo1Var.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iIntValue = num.intValue();
        int iIntValue2 = oo1Var.c.intValue();
        ux1<A> ux1Var = this.e;
        if (ux1Var != 0) {
            oo1Var.f.floatValue();
            Integer numValueOf = Integer.valueOf(iIntValue);
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            e();
            Integer num2 = (Integer) ux1Var.a(numValueOf, numValueOf2);
            if (num2 != null) {
                return num2.intValue();
            }
        }
        return je0.n(n32.b(f, 0.0f, 1.0f), iIntValue, iIntValue2);
    }
}
