package defpackage;

import io.realm.exceptions.RealmException;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Util;
import io.realm.l;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ur2 {
    public static void a(Class<? extends gr2> cls) {
        if (cls == null) {
            throw new NullPointerException("A class extending RealmObject must be provided");
        }
    }

    public static RealmException f(Class<? extends gr2> cls) {
        return new RealmException(String.format("'%s' is not part of the schema for this Realm.", cls.toString()));
    }

    public abstract <E extends gr2> E b(l lVar, E e, boolean z, Map<gr2, nr2> map);

    public abstract r50 c(Class<? extends gr2> cls, OsSchemaInfo osSchemaInfo);

    public abstract gr2 d(gr2 gr2Var, Map map);

    public abstract Map<Class<? extends gr2>, OsObjectSchemaInfo> e();

    public final boolean equals(Object obj) {
        if (obj instanceof ur2) {
            return g().equals(((ur2) obj).g());
        }
        return false;
    }

    public abstract Set<Class<? extends gr2>> g();

    public final String h(Class<? extends gr2> cls) {
        return i(Util.a(cls));
    }

    public final int hashCode() {
        return g().hashCode();
    }

    public abstract String i(Class<? extends gr2> cls);

    public abstract void j(l lVar, gr2 gr2Var, Map<gr2, Long> map);

    public abstract void k(l lVar, gr2 gr2Var, Map<gr2, Long> map);

    public abstract gr2 l(Class cls, Object obj, qz2 qz2Var, r50 r50Var, List list);

    public boolean m() {
        return false;
    }
}
