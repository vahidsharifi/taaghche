package defpackage;

import io.realm.internal.OsSchemaInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class q50 {
    public final Map<Class<? extends gr2>, r50> a = new HashMap();
    public final Map<String, r50> b = new HashMap();
    public final ur2 c;
    public final OsSchemaInfo d;

    public q50(ur2 ur2Var, OsSchemaInfo osSchemaInfo) {
        this.c = ur2Var;
        this.d = osSchemaInfo;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends gr2>, r50>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends gr2>, r50>] */
    public final r50 a(Class<? extends gr2> cls) {
        r50 r50Var = (r50) this.a.get(cls);
        if (r50Var != null) {
            return r50Var;
        }
        r50 r50VarC = this.c.c(cls, this.d);
        this.a.put(cls, r50VarC);
        return r50VarC;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends gr2>, r50>] */
    public final String toString() {
        StringBuilder sb = new StringBuilder("ColumnIndices[");
        boolean z = false;
        for (Map.Entry entry : this.a.entrySet()) {
            if (z) {
                sb.append(",");
            }
            sb.append(((Class) entry.getKey()).getSimpleName());
            sb.append("->");
            sb.append(entry.getValue());
            z = true;
        }
        sb.append("]");
        return sb.toString();
    }
}
