package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r93 extends ej<l93, Path> {
    public final l93 i;
    public final Path j;

    public r93(List<oo1<l93>> list) {
        super(list);
        this.i = new l93();
        this.j = new Path();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r4v35, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.ArrayList, java.util.List<gc0>] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList, java.util.List<gc0>] */
    @Override // defpackage.ej
    public final Path g(oo1<l93> oo1Var, float f) {
        l93 l93Var = oo1Var.b;
        l93 l93Var2 = oo1Var.c;
        l93 l93Var3 = this.i;
        if (l93Var3.b == null) {
            l93Var3.b = new PointF();
        }
        l93Var3.c = l93Var.c || l93Var2.c;
        if (l93Var.a.size() != l93Var2.a.size()) {
            StringBuilder sbA = p12.a("Curves must have the same number of control points. Shape 1: ");
            sbA.append(l93Var.a.size());
            sbA.append("\tShape 2: ");
            sbA.append(l93Var2.a.size());
            tv1.b(sbA.toString());
        }
        int iMin = Math.min(l93Var.a.size(), l93Var2.a.size());
        if (l93Var3.a.size() < iMin) {
            for (int size = l93Var3.a.size(); size < iMin; size++) {
                l93Var3.a.add(new gc0());
            }
        } else if (l93Var3.a.size() > iMin) {
            for (int size2 = l93Var3.a.size() - 1; size2 >= iMin; size2--) {
                l93Var3.a.remove(r5.size() - 1);
            }
        }
        PointF pointF = l93Var.b;
        PointF pointF2 = l93Var2.b;
        float f2 = pointF.x;
        float f3 = pointF2.x;
        PointF pointF3 = n32.a;
        float fB = ad0.b(f3, f2, f, f2);
        float f4 = pointF.y;
        float fB2 = ad0.b(pointF2.y, f4, f, f4);
        if (l93Var3.b == null) {
            l93Var3.b = new PointF();
        }
        l93Var3.b.set(fB, fB2);
        for (int size3 = l93Var3.a.size() - 1; size3 >= 0; size3--) {
            gc0 gc0Var = (gc0) l93Var.a.get(size3);
            gc0 gc0Var2 = (gc0) l93Var2.a.get(size3);
            PointF pointF4 = gc0Var.a;
            PointF pointF5 = gc0Var.b;
            PointF pointF6 = gc0Var.c;
            PointF pointF7 = gc0Var2.a;
            PointF pointF8 = gc0Var2.b;
            PointF pointF9 = gc0Var2.c;
            gc0 gc0Var3 = (gc0) l93Var3.a.get(size3);
            float f5 = pointF4.x;
            float fB3 = ad0.b(pointF7.x, f5, f, f5);
            float f6 = pointF4.y;
            gc0Var3.a.set(fB3, ad0.b(pointF7.y, f6, f, f6));
            gc0 gc0Var4 = (gc0) l93Var3.a.get(size3);
            float f7 = pointF5.x;
            float fB4 = ad0.b(pointF8.x, f7, f, f7);
            float f8 = pointF5.y;
            gc0Var4.b.set(fB4, ad0.b(pointF8.y, f8, f, f8));
            gc0 gc0Var5 = (gc0) l93Var3.a.get(size3);
            float f9 = pointF6.x;
            float fB5 = ad0.b(pointF9.x, f9, f, f9);
            float f10 = pointF6.y;
            gc0Var5.c.set(fB5, ad0.b(pointF9.y, f10, f, f10));
        }
        l93 l93Var4 = this.i;
        Path path = this.j;
        path.reset();
        PointF pointF10 = l93Var4.b;
        path.moveTo(pointF10.x, pointF10.y);
        n32.a.set(pointF10.x, pointF10.y);
        for (int i = 0; i < l93Var4.a.size(); i++) {
            gc0 gc0Var6 = (gc0) l93Var4.a.get(i);
            PointF pointF11 = gc0Var6.a;
            PointF pointF12 = gc0Var6.b;
            PointF pointF13 = gc0Var6.c;
            if (pointF11.equals(n32.a) && pointF12.equals(pointF13)) {
                path.lineTo(pointF13.x, pointF13.y);
            } else {
                path.cubicTo(pointF11.x, pointF11.y, pointF12.x, pointF12.y, pointF13.x, pointF13.y);
            }
            n32.a.set(pointF13.x, pointF13.y);
        }
        if (l93Var4.c) {
            path.close();
        }
        return this.j;
    }
}
