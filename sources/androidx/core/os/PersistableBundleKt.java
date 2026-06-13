package androidx.core.os;

import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import defpackage.dg2;
import defpackage.kb;
import defpackage.qe2;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PersistableBundleKt {
    @RequiresApi(21)
    public static final PersistableBundle persistableBundleOf(qe2<String, ? extends Object>... qe2VarArr) {
        kb.f(qe2VarArr, "pairs");
        PersistableBundle persistableBundleA = dg2.a(qe2VarArr.length);
        for (qe2<String, ? extends Object> qe2Var : qe2VarArr) {
            dg2.b(persistableBundleA, qe2Var.a, qe2Var.b);
        }
        return persistableBundleA;
    }

    @RequiresApi(21)
    public static final PersistableBundle toPersistableBundle(Map<String, ? extends Object> map) {
        kb.f(map, "<this>");
        PersistableBundle persistableBundleA = dg2.a(map.size());
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            dg2.b(persistableBundleA, entry.getKey(), entry.getValue());
        }
        return persistableBundleA;
    }

    @RequiresApi(21)
    public static final PersistableBundle persistableBundleOf() {
        return dg2.a(0);
    }
}
