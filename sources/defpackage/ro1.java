package defpackage;

import com.airbnb.lottie.parser.moshi.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ro1 {
    public static a.C0060a a = a.C0060a.a("k");

    public static <T> List<oo1<T>> a(a aVar, cx1 cx1Var, float f, ct3<T> ct3Var) {
        ArrayList arrayList = new ArrayList();
        if (aVar.X() == 6) {
            cx1Var.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        aVar.b();
        while (aVar.y()) {
            if (aVar.a0(a) != 0) {
                aVar.c0();
            } else if (aVar.X() == 1) {
                aVar.a();
                if (aVar.X() == 7) {
                    arrayList.add(qo1.a(aVar, cx1Var, f, ct3Var, false));
                } else {
                    while (aVar.y()) {
                        arrayList.add(qo1.a(aVar, cx1Var, f, ct3Var, true));
                    }
                }
                aVar.g();
            } else {
                arrayList.add(qo1.a(aVar, cx1Var, f, ct3Var, false));
            }
        }
        aVar.x();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends oo1<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            oo1<T> oo1Var = list.get(i2);
            i2++;
            oo1<T> oo1Var2 = list.get(i2);
            oo1Var.f = Float.valueOf(oo1Var2.e);
            if (oo1Var.c == null && (t = oo1Var2.b) != null) {
                oo1Var.c = t;
                if (oo1Var instanceof rf2) {
                    ((rf2) oo1Var).d();
                }
            }
        }
        oo1<T> oo1Var3 = list.get(i);
        if ((oo1Var3.b == null || oo1Var3.c == null) && list.size() > 1) {
            list.remove(oo1Var3);
        }
    }
}
