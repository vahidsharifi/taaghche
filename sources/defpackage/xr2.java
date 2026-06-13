package defpackage;

import io.realm.a;
import io.realm.exceptions.RealmException;
import io.realm.internal.Table;
import io.realm.internal.Util;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xr2 {
    public final Map<String, Table> a = new HashMap();
    public final Map<Class<? extends gr2>, Table> b = new HashMap();
    public final Map<Class<? extends gr2>, or2> c = new HashMap();
    public final Map<String, or2> d = new HashMap();
    public final a e;
    public final q50 f;

    public xr2(a aVar, q50 q50Var) {
        this.e = aVar;
        this.f = q50Var;
    }

    public final void a(String str) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Null or empty class names are not allowed");
        }
    }

    public final r50 b(Class<? extends gr2> cls) {
        q50 q50Var = this.f;
        if (q50Var != null) {
            return q50Var.a(cls);
        }
        throw new IllegalStateException("Attempt to use column index before set.");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashMap, java.util.Map<java.lang.String, r50>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashMap, java.util.Map<java.lang.String, r50>] */
    public final r50 c(String str) {
        q50 q50Var = this.f;
        if (!(q50Var != null)) {
            throw new IllegalStateException("Attempt to use column index before set.");
        }
        r50 r50VarA = (r50) q50Var.b.get(str);
        if (r50VarA == null) {
            Iterator<Class<? extends gr2>> it = q50Var.c.g().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Class<? extends gr2> next = it.next();
                if (q50Var.c.h(next).equals(str)) {
                    r50VarA = q50Var.a(next);
                    q50Var.b.put(str, r50VarA);
                    break;
                }
            }
        }
        if (r50VarA != null) {
            return r50VarA;
        }
        throw new RealmException(String.format(Locale.US, "'%s' doesn't exist in current schema.", str));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final or2 d(Class<? extends gr2> cls) {
        or2 or2Var = this.c.get(cls);
        if (or2Var != null) {
            return or2Var;
        }
        Class<? extends gr2> clsA = Util.a(cls);
        if (clsA.equals(cls)) {
            or2Var = this.c.get(clsA);
        }
        if (or2Var == null) {
            hh1 hh1Var = new hh1(this.e, this, f(cls), b(clsA));
            this.c.put(clsA, hh1Var);
            or2Var = hh1Var;
        }
        if (clsA.equals(cls)) {
            this.c.put(cls, or2Var);
        }
        return or2Var;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final or2 e(String str) {
        String strN = Table.n(str);
        or2 or2Var = this.d.get(strN);
        if (or2Var != null && or2Var.c.r() && or2Var.h().equals(str)) {
            return or2Var;
        }
        if (!this.e.d.hasTable(strN)) {
            throw new IllegalArgumentException(ze.d("The class ", str, " doesn't exist in this Realm."));
        }
        a aVar = this.e;
        hh1 hh1Var = new hh1(aVar, this, aVar.d.getTable(strN));
        this.d.put(strN, hh1Var);
        return hh1Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends gr2>, io.realm.internal.Table>] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends gr2>, io.realm.internal.Table>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends gr2>, io.realm.internal.Table>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends gr2>, io.realm.internal.Table>] */
    public final Table f(Class<? extends gr2> cls) {
        Table table = (Table) this.b.get(cls);
        if (table != null) {
            return table;
        }
        Class<? extends gr2> clsA = Util.a(cls);
        if (clsA.equals(cls)) {
            table = (Table) this.b.get(clsA);
        }
        if (table == null) {
            ur2 ur2Var = this.e.b.j;
            ur2Var.getClass();
            table = this.e.d.getTable(Table.n(ur2Var.i(Util.a(clsA))));
            this.b.put(clsA, table);
        }
        if (clsA.equals(cls)) {
            this.b.put(cls, table);
        }
        return table;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, io.realm.internal.Table>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.String, io.realm.internal.Table>] */
    public final Table g(String str) {
        String strN = Table.n(str);
        Table table = (Table) this.a.get(strN);
        if (table != null) {
            return table;
        }
        Table table2 = this.e.d.getTable(strN);
        this.a.put(strN, table2);
        return table2;
    }
}
