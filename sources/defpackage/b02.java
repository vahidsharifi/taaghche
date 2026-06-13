package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class b02 extends ug1 {
    public static final Map m(qe2... qe2VarArr) {
        if (qe2VarArr.length <= 0) {
            return cq0.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ug1.b(qe2VarArr.length));
        n(linkedHashMap, qe2VarArr);
        return linkedHashMap;
    }

    public static final void n(Map map, qe2[] qe2VarArr) {
        for (qe2 qe2Var : qe2VarArr) {
            map.put(qe2Var.a, qe2Var.b);
        }
    }

    public static final Map o(Iterable iterable) {
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return cq0.a;
        }
        if (size == 1) {
            return ug1.c((qe2) ((List) iterable).get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ug1.b(collection.size()));
        p(iterable, linkedHashMap);
        return linkedHashMap;
    }

    public static final Map p(Iterable iterable, Map map) {
        for (qe2 qe2Var : (ArrayList) iterable) {
            map.put(qe2Var.a, qe2Var.b);
        }
        return map;
    }

    public static final Map q(Map map) {
        kb.f(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? new LinkedHashMap(map) : ug1.k(map) : cq0.a;
    }
}
