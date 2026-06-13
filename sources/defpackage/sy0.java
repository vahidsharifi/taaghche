package defpackage;

import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Util;
import io.realm.l;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class sy0 extends ur2 {
    public final ur2 a;
    public final Set<Class<? extends gr2>> b;

    public sy0(ur2 ur2Var, Collection<Class<? extends gr2>> collection) {
        this.a = ur2Var;
        HashSet hashSet = new HashSet();
        if (ur2Var != null) {
            Set<Class<? extends gr2>> setG = ur2Var.g();
            for (Class<? extends gr2> cls : collection) {
                if (setG.contains(cls)) {
                    hashSet.add(cls);
                }
            }
        }
        this.b = Collections.unmodifiableSet(hashSet);
    }

    @Override // defpackage.ur2
    public final <E extends gr2> E b(l lVar, E e, boolean z, Map<gr2, nr2> map) {
        n(Util.a(e.getClass()));
        return (E) this.a.b(lVar, e, z, map);
    }

    @Override // defpackage.ur2
    public final r50 c(Class<? extends gr2> cls, OsSchemaInfo osSchemaInfo) {
        n(cls);
        return this.a.c(cls, osSchemaInfo);
    }

    @Override // defpackage.ur2
    public final gr2 d(gr2 gr2Var, Map map) {
        n(Util.a(gr2Var.getClass()));
        return this.a.d(gr2Var, map);
    }

    @Override // defpackage.ur2
    public final Map<Class<? extends gr2>, OsObjectSchemaInfo> e() {
        HashMap map = new HashMap();
        for (Map.Entry<Class<? extends gr2>, OsObjectSchemaInfo> entry : this.a.e().entrySet()) {
            if (this.b.contains(entry.getKey())) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    @Override // defpackage.ur2
    public final Set<Class<? extends gr2>> g() {
        return this.b;
    }

    @Override // defpackage.ur2
    public final String i(Class<? extends gr2> cls) {
        n(cls);
        ur2 ur2Var = this.a;
        ur2Var.getClass();
        return ur2Var.i(Util.a(cls));
    }

    @Override // defpackage.ur2
    public final void j(l lVar, gr2 gr2Var, Map<gr2, Long> map) {
        n(Util.a(gr2Var.getClass()));
        this.a.j(lVar, gr2Var, map);
    }

    @Override // defpackage.ur2
    public final void k(l lVar, gr2 gr2Var, Map<gr2, Long> map) {
        n(Util.a(gr2Var.getClass()));
        this.a.k(lVar, gr2Var, map);
    }

    @Override // defpackage.ur2
    public final gr2 l(Class cls, Object obj, qz2 qz2Var, r50 r50Var, List list) {
        n(cls);
        return this.a.l(cls, obj, qz2Var, r50Var, list);
    }

    @Override // defpackage.ur2
    public final boolean m() {
        ur2 ur2Var = this.a;
        if (ur2Var == null) {
            return true;
        }
        return ur2Var.m();
    }

    public final void n(Class<? extends gr2> cls) {
        if (this.b.contains(cls)) {
            return;
        }
        throw new IllegalArgumentException(cls.getSimpleName() + " is not part of the schema for this Realm");
    }
}
