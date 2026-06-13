package defpackage;

import defpackage.or2;
import io.realm.RealmFieldType;
import io.realm.a;
import io.realm.internal.OsObjectStore;
import io.realm.internal.Table;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class t52 extends or2 {
    public t52(a aVar, xr2 xr2Var, Table table) {
        super(aVar, xr2Var, table, new or2.a(table));
    }

    public static boolean p(xx0[] xx0VarArr, xx0 xx0Var) {
        if (xx0VarArr.length != 0) {
            for (xx0 xx0Var2 : xx0VarArr) {
                if (xx0Var2 == xx0Var) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.or2
    public final or2 a(String str, Class<?> cls, xx0... xx0VarArr) throws Exception {
        or2.b bVar = or2.e.get(cls);
        boolean z = false;
        if (bVar == null) {
            if (or2.f.containsKey(cls)) {
                throw new IllegalArgumentException(th3.a("Use addRealmObjectField() instead to add fields that link to other RealmObjects: ", str));
            }
            throw new IllegalArgumentException(String.format(Locale.US, "Realm doesn't support this field type: %s(%s)", str, cls));
        }
        xx0 xx0Var = xx0.PRIMARY_KEY;
        if (p(xx0VarArr, xx0Var)) {
            this.b.b.getClass();
        }
        or2.f(str);
        o(str);
        boolean z2 = bVar.c;
        if (p(xx0VarArr, xx0.REQUIRED)) {
            z2 = false;
        }
        long jA = this.c.a(bVar.a, str, z2);
        try {
            if (xx0VarArr.length > 0) {
                if (p(xx0VarArr, xx0.INDEXED)) {
                    m(str);
                    z = true;
                }
                if (p(xx0VarArr, xx0Var)) {
                    n(str);
                }
            }
            return this;
        } catch (Exception e) {
            try {
                long jI = i(str);
                if (z) {
                    this.c.v(jI);
                }
                throw ((RuntimeException) e);
            } catch (Exception e2) {
                this.c.u(jA);
                throw e2;
            }
        }
    }

    @Override // defpackage.or2
    public final or2 b() {
        Class cls = Integer.TYPE;
        or2.f(uu2.COL_REPEATING_DAYS);
        o(uu2.COL_REPEATING_DAYS);
        or2.b bVar = or2.e.get(cls);
        if (bVar != null) {
            this.c.a(bVar.b, uu2.COL_REPEATING_DAYS, bVar.c);
            return this;
        }
        if (cls.equals(or2.class) || gr2.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Use 'addRealmListField(String name, RealmObjectSchema schema)' instead to add lists that link to other RealmObjects: repeatingDays");
        }
        throw new IllegalArgumentException(String.format(Locale.US, "RealmList does not support lists with this type: %s(%s)", uu2.COL_REPEATING_DAYS, cls));
    }

    @Override // defpackage.or2
    public final or2 c(String str, or2 or2Var) {
        or2.f(str);
        o(str);
        this.c.b(RealmFieldType.LIST, str, this.b.d.getTable(Table.n(or2Var.h())));
        return this;
    }

    @Override // defpackage.or2
    public final or2 d(String str, or2 or2Var) {
        or2.f(str);
        o(str);
        this.c.b(RealmFieldType.OBJECT, str, this.b.d.getTable(Table.n(or2Var.h())));
        return this;
    }

    @Override // defpackage.or2
    public final or2 k(String str) {
        this.b.b.getClass();
        or2.f(str);
        if (!(this.c.i(str) != -1)) {
            throw new IllegalStateException(th3.a(str, " does not exist."));
        }
        long jI = i(str);
        String strH = h();
        if (str.equals(OsObjectStore.c(this.b.d, strH))) {
            OsObjectStore.e(this.b.d, strH, str);
        }
        this.c.u(jI);
        return this;
    }

    @Override // defpackage.or2
    public final or2 l(or2.c cVar) {
        long jC = this.c.C();
        for (long j = 0; j < jC; j++) {
            cVar.a(new yo0(this.b, this.c.f(j)));
        }
        return this;
    }

    public final or2 m(String str) {
        or2.f(str);
        e(str);
        long jI = i(str);
        if (this.c.q(jI)) {
            throw new IllegalStateException(th3.a(str, " already has an index."));
        }
        this.c.c(jI);
        return this;
    }

    public final or2 n(String str) {
        this.b.b.getClass();
        or2.f(str);
        e(str);
        String strC = OsObjectStore.c(this.b.d, h());
        if (strC != null) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "Field '%s' has been already defined as primary key.", strC));
        }
        long jI = i(str);
        if (!this.c.q(jI)) {
            this.c.c(jI);
        }
        OsObjectStore.e(this.b.d, h(), str);
        return this;
    }

    public final void o(String str) {
        if (this.c.i(str) == -1) {
            return;
        }
        StringBuilder sbA = p12.a("Field already exists in '");
        sbA.append(h());
        sbA.append("': ");
        sbA.append(str);
        throw new IllegalArgumentException(sbA.toString());
    }
}
