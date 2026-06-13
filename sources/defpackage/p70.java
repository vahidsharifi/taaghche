package defpackage;

import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Util;
import io.realm.l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class p70 extends ur2 {
    public final Map<Class<? extends gr2>, ur2> a;

    public p70(ur2... ur2VarArr) {
        HashMap map = new HashMap();
        for (ur2 ur2Var : ur2VarArr) {
            Iterator<Class<? extends gr2>> it = ur2Var.g().iterator();
            while (it.hasNext()) {
                map.put(it.next(), ur2Var);
            }
        }
        this.a = Collections.unmodifiableMap(map);
    }

    @Override // defpackage.ur2
    public final <E extends gr2> E b(l lVar, E e, boolean z, Map<gr2, nr2> map) {
        return (E) n(Util.a(e.getClass())).b(lVar, e, z, map);
    }

    @Override // defpackage.ur2
    public final r50 c(Class<? extends gr2> cls, OsSchemaInfo osSchemaInfo) {
        return n(cls).c(cls, osSchemaInfo);
    }

    @Override // defpackage.ur2
    public final gr2 d(gr2 gr2Var, Map map) {
        return n(Util.a(gr2Var.getClass())).d(gr2Var, map);
    }

    @Override // defpackage.ur2
    public final Map<Class<? extends gr2>, OsObjectSchemaInfo> e() {
        HashMap map = new HashMap();
        Iterator<ur2> it = this.a.values().iterator();
        while (it.hasNext()) {
            map.putAll(it.next().e());
        }
        return map;
    }

    @Override // defpackage.ur2
    public final Set<Class<? extends gr2>> g() {
        return this.a.keySet();
    }

    @Override // defpackage.ur2
    public final String i(Class<? extends gr2> cls) {
        return n(cls).i(Util.a(cls));
    }

    @Override // defpackage.ur2
    public final void j(l lVar, gr2 gr2Var, Map<gr2, Long> map) {
        n(Util.a(gr2Var.getClass())).j(lVar, gr2Var, map);
    }

    @Override // defpackage.ur2
    public final void k(l lVar, gr2 gr2Var, Map<gr2, Long> map) {
        n(Util.a(gr2Var.getClass())).k(lVar, gr2Var, map);
    }

    @Override // defpackage.ur2
    public final gr2 l(Class cls, Object obj, qz2 qz2Var, r50 r50Var, List list) {
        return n(cls).l(cls, obj, qz2Var, r50Var, list);
    }

    @Override // defpackage.ur2
    public final boolean m() {
        Iterator<Map.Entry<Class<? extends gr2>, ur2>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            if (!it.next().getValue().m()) {
                return false;
            }
        }
        return true;
    }

    public final ur2 n(Class<? extends gr2> cls) {
        ur2 ur2Var = this.a.get(cls);
        if (ur2Var != null) {
            return ur2Var;
        }
        throw new IllegalArgumentException(cls.getSimpleName() + " is not part of the schema for this Realm");
    }
}
