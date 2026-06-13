package androidx.collection;

import defpackage.kb;
import defpackage.qe2;
import defpackage.xt;

/* JADX INFO: loaded from: classes.dex */
public final class ArrayMapKt {
    public static final <K, V> ArrayMap<K, V> arrayMapOf() {
        return new ArrayMap<>();
    }

    public static final <K, V> ArrayMap<K, V> arrayMapOf(qe2<? extends K, ? extends V>... qe2VarArr) {
        kb.g(qe2VarArr, "pairs");
        xt xtVar = (ArrayMap<K, V>) new ArrayMap(qe2VarArr.length);
        for (qe2<? extends K, ? extends V> qe2Var : qe2VarArr) {
            xtVar.put(qe2Var.a, qe2Var.b);
        }
        return xtVar;
    }
}
