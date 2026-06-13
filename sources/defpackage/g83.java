package defpackage;

import defpackage.ty0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class g83 extends d83 {
    public static final <T> T w(y73<? extends T> y73Var) {
        ty0.a aVar = new ty0.a((ty0) y73Var);
        if (aVar.hasNext()) {
            return (T) aVar.next();
        }
        return null;
    }

    public static final <T, R> y73<R> x(y73<? extends T> y73Var, y31<? super T, ? extends R> y31Var) {
        kb.f(y31Var, "transform");
        fo3 fo3Var = new fo3(y73Var, y31Var);
        f83 f83Var = f83.a;
        kb.f(f83Var, "predicate");
        return new ty0(fo3Var, f83Var);
    }

    public static final <T> List<T> y(y73<? extends T> y73Var) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = y73Var.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return fm1.o(arrayList);
    }
}
