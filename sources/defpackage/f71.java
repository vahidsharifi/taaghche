package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f71 extends po1<d71> {
    public final d71 i;

    public f71(List<oo1<d71>> list) {
        super(list);
        d71 d71Var = list.get(0).b;
        int length = d71Var != null ? d71Var.b.length : 0;
        this.i = new d71(new float[length], new int[length]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ej
    public final Object g(oo1 oo1Var, float f) {
        d71 d71Var = this.i;
        d71 d71Var2 = (d71) oo1Var.b;
        d71 d71Var3 = (d71) oo1Var.c;
        d71Var.getClass();
        if (d71Var2.b.length != d71Var3.b.length) {
            StringBuilder sbA = p12.a("Cannot interpolate between gradients. Lengths vary (");
            sbA.append(d71Var2.b.length);
            sbA.append(" vs ");
            throw new IllegalArgumentException(o12.a(sbA, d71Var3.b.length, ")"));
        }
        int i = 0;
        while (true) {
            int[] iArr = d71Var2.b;
            if (i >= iArr.length) {
                return this.i;
            }
            float[] fArr = d71Var.a;
            float f2 = d71Var2.a[i];
            float f3 = d71Var3.a[i];
            PointF pointF = n32.a;
            fArr[i] = ad0.b(f3, f2, f, f2);
            d71Var.b[i] = je0.n(f, iArr[i], d71Var3.b[i]);
            i++;
        }
    }
}
