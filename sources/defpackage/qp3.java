package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public final class qp3 {
    public static Collection a(Object obj) {
        if ((obj instanceof xn1) && !(obj instanceof yn1)) {
            c(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            kb.k(e, qp3.class.getName());
            throw e;
        }
    }

    public static Object b(Object obj, int i) {
        if (obj != null) {
            boolean z = false;
            if (obj instanceof n41) {
                if ((obj instanceof x41 ? ((x41) obj).getArity() : obj instanceof w31 ? 0 : obj instanceof y31 ? 1 : obj instanceof m41 ? 2 : obj instanceof o41 ? 3 : obj instanceof p41 ? 4 : obj instanceof q41 ? 5 : obj instanceof r41 ? 6 : obj instanceof s41 ? 7 : obj instanceof t41 ? 8 : obj instanceof u41 ? 9 : obj instanceof x31 ? 10 : obj instanceof z31 ? 11 : obj instanceof a41 ? 12 : obj instanceof b41 ? 13 : obj instanceof c41 ? 14 : obj instanceof d41 ? 15 : obj instanceof e41 ? 16 : obj instanceof f41 ? 17 : obj instanceof g41 ? 18 : obj instanceof h41 ? 19 : obj instanceof j41 ? 20 : obj instanceof k41 ? 21 : obj instanceof l41 ? 22 : -1) == i) {
                    z = true;
                }
            }
            if (!z) {
                c(obj, "kotlin.jvm.functions.Function" + i);
                throw null;
            }
        }
        return obj;
    }

    public static void c(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(ze.d(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        kb.k(classCastException, qp3.class.getName());
        throw classCastException;
    }
}
