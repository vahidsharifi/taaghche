package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public class i50 extends h50 {
    public static final boolean t(Collection collection, Iterable iterable) {
        kb.f(collection, "<this>");
        kb.f(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        boolean z = false;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static final boolean u(List list, y31 y31Var) {
        kb.f(list, "<this>");
        kb.f(y31Var, "predicate");
        boolean z = false;
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof xn1) && !(list instanceof yn1)) {
                qp3.c(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Boolean) y31Var.invoke(it.next())).booleanValue()) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        fj1 it2 = new jj1(0, fm1.j(list)).iterator();
        int i = 0;
        while (((ij1) it2).c) {
            int iNextInt = it2.nextInt();
            Object obj = list.get(iNextInt);
            if (!((Boolean) y31Var.invoke(obj)).booleanValue()) {
                if (i != iNextInt) {
                    list.set(i, obj);
                }
                i++;
            }
        }
        if (i >= list.size()) {
            return false;
        }
        int iJ = fm1.j(list);
        if (i <= iJ) {
            while (true) {
                list.remove(iJ);
                if (iJ == i) {
                    break;
                }
                iJ--;
            }
        }
        return true;
    }
}
