package defpackage;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p7 {
    public static a.C0060a a = a.C0060a.a("k", "x", "y");

    public static o7 a(a aVar, cx1 cx1Var) {
        ArrayList arrayList = new ArrayList();
        if (aVar.X() == 1) {
            aVar.a();
            while (aVar.y()) {
                arrayList.add(new rf2(cx1Var, qo1.a(aVar, cx1Var, ys3.c(), g61.a, aVar.X() == 3)));
            }
            aVar.g();
            ro1.b(arrayList);
        } else {
            arrayList.add(new oo1(qn1.b(aVar, ys3.c())));
        }
        return new o7(arrayList);
    }

    public static z7<PointF, PointF> b(a aVar, cx1 cx1Var) {
        aVar.b();
        o7 o7VarA = null;
        l7 l7VarC = null;
        l7 l7VarC2 = null;
        boolean z = false;
        while (aVar.X() != 4) {
            int iA0 = aVar.a0(a);
            if (iA0 == 0) {
                o7VarA = a(aVar, cx1Var);
            } else if (iA0 != 1) {
                if (iA0 != 2) {
                    aVar.b0();
                    aVar.c0();
                } else if (aVar.X() == 6) {
                    aVar.c0();
                    z = true;
                } else {
                    l7VarC2 = a8.c(aVar, cx1Var, true);
                }
            } else if (aVar.X() == 6) {
                aVar.c0();
                z = true;
            } else {
                l7VarC = a8.c(aVar, cx1Var, true);
            }
        }
        aVar.x();
        if (z) {
            cx1Var.a("Lottie doesn't support expressions.");
        }
        return o7VarA != null ? o7VarA : new t7(l7VarC, l7VarC2);
    }
}
