package io.realm;

import defpackage.gr2;
import defpackage.i0;
import defpackage.jp;
import defpackage.lr2;
import defpackage.nr2;
import defpackage.qz2;
import defpackage.r50;
import defpackage.th;
import defpackage.ui1;
import defpackage.vl2;
import defpackage.w61;
import io.realm.a;
import io.realm.exceptions.RealmException;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends w61 implements nr2 {
    public static final OsObjectSchemaInfo c;
    public static final List<String> d;
    public a a;
    public vl2<w61> b;

    public static final class a extends r50 {
        public long c;
        public long d;
        public long e;
        public long f;
        public long g;

        public a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a("GlobalTag");
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a("type", osObjectSchemaInfoA);
            this.e = a("tagID", osObjectSchemaInfoA);
            this.f = a(w61.COL_TAG, osObjectSchemaInfoA);
            this.g = a("book", osObjectSchemaInfoA);
        }

        @Override // defpackage.r50
        public final void b(r50 r50Var, r50 r50Var2) {
            a aVar = (a) r50Var;
            a aVar2 = (a) r50Var2;
            aVar2.c = aVar.c;
            aVar2.d = aVar.d;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    static {
        OsObjectSchemaInfo.a aVar = new OsObjectSchemaInfo.a("GlobalTag", 5);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        aVar.b("id", realmFieldType, true, true, true);
        aVar.b("type", realmFieldType, false, false, true);
        aVar.b("tagID", realmFieldType, false, false, true);
        aVar.b(w61.COL_TAG, RealmFieldType.STRING, false, false, false);
        aVar.a("book", RealmFieldType.OBJECT, jp.BOOK_WRAPPER_CLASS);
        c = aVar.c();
        ArrayList arrayList = new ArrayList(5);
        arrayList.add("id");
        arrayList.add("type");
        arrayList.add("tagID");
        arrayList.add(w61.COL_TAG);
        arrayList.add("book");
        d = Collections.unmodifiableList(arrayList);
    }

    public g() {
        this.b.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, w61, x61] */
    /* JADX WARN: Type inference failed for: r3v8, types: [w61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.w61 c(io.realm.l r9, defpackage.w61 r10, boolean r11, java.util.Map<defpackage.gr2, defpackage.nr2> r12) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.realm.g.c(io.realm.l, w61, boolean, java.util.Map):w61");
    }

    public static w61 d(w61 w61Var, int i, Map map) {
        w61 w61Var2;
        if (i > Integer.MAX_VALUE || w61Var == null) {
            return null;
        }
        HashMap map2 = (HashMap) map;
        nr2.a aVar = (nr2.a) map2.get(w61Var);
        if (aVar == null) {
            w61Var2 = new w61();
            map2.put(w61Var, new nr2.a(i, w61Var2));
        } else {
            if (i >= aVar.a) {
                return (w61) aVar.b;
            }
            w61 w61Var3 = (w61) aVar.b;
            aVar.a = i;
            w61Var2 = w61Var3;
        }
        w61Var2.realmSet$id(w61Var.realmGet$id());
        w61Var2.realmSet$type(w61Var.realmGet$type());
        w61Var2.realmSet$tagID(w61Var.realmGet$tagID());
        w61Var2.realmSet$tag(w61Var.realmGet$tag());
        w61Var2.realmSet$book(e.d(w61Var.realmGet$book(), i + 1, map));
        return w61Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long g(l lVar, w61 w61Var, Map<gr2, Long> map) {
        if (w61Var instanceof nr2) {
            nr2 nr2Var = (nr2) w61Var;
            if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                return nr2Var.b().c.a();
            }
        }
        Table tableI0 = lVar.i0(w61.class);
        long j = tableI0.a;
        a aVar = (a) lVar.j.b(w61.class);
        long j2 = aVar.c;
        Integer numValueOf = Integer.valueOf(w61Var.realmGet$id());
        if ((numValueOf != null ? Table.nativeFindFirstInt(j, j2, w61Var.realmGet$id()) : -1L) != -1) {
            Table.D(numValueOf);
            throw null;
        }
        long jCreateRowWithPrimaryKey = OsObject.createRowWithPrimaryKey(tableI0, j2, Integer.valueOf(w61Var.realmGet$id()));
        HashMap map2 = (HashMap) map;
        map2.put(w61Var, Long.valueOf(jCreateRowWithPrimaryKey));
        Table.nativeSetLong(j, aVar.d, jCreateRowWithPrimaryKey, w61Var.realmGet$type(), false);
        Table.nativeSetLong(j, aVar.e, jCreateRowWithPrimaryKey, w61Var.realmGet$tagID(), false);
        String strRealmGet$tag = w61Var.realmGet$tag();
        if (strRealmGet$tag != null) {
            Table.nativeSetString(j, aVar.f, jCreateRowWithPrimaryKey, strRealmGet$tag, false);
        }
        jp jpVarRealmGet$book = w61Var.realmGet$book();
        if (jpVarRealmGet$book != null) {
            Long lValueOf = (Long) map2.get(jpVarRealmGet$book);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(e.g(lVar, jpVarRealmGet$book, map));
            }
            Table.nativeSetLink(j, aVar.g, jCreateRowWithPrimaryKey, lValueOf.longValue(), false);
        }
        return jCreateRowWithPrimaryKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long h(l lVar, w61 w61Var, Map<gr2, Long> map) {
        if (w61Var instanceof nr2) {
            nr2 nr2Var = (nr2) w61Var;
            if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                return nr2Var.b().c.a();
            }
        }
        Table tableI0 = lVar.i0(w61.class);
        long j = tableI0.a;
        a aVar = (a) lVar.j.b(w61.class);
        long j2 = aVar.c;
        long jNativeFindFirstInt = Integer.valueOf(w61Var.realmGet$id()) != null ? Table.nativeFindFirstInt(j, j2, w61Var.realmGet$id()) : -1L;
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableI0, j2, Integer.valueOf(w61Var.realmGet$id()));
        }
        long j3 = jNativeFindFirstInt;
        HashMap map2 = (HashMap) map;
        map2.put(w61Var, Long.valueOf(j3));
        Table.nativeSetLong(j, aVar.d, j3, w61Var.realmGet$type(), false);
        Table.nativeSetLong(j, aVar.e, j3, w61Var.realmGet$tagID(), false);
        String strRealmGet$tag = w61Var.realmGet$tag();
        if (strRealmGet$tag != null) {
            Table.nativeSetString(j, aVar.f, j3, strRealmGet$tag, false);
        } else {
            Table.nativeSetNull(j, aVar.f, j3, false);
        }
        jp jpVarRealmGet$book = w61Var.realmGet$book();
        if (jpVarRealmGet$book != null) {
            Long lValueOf = (Long) map2.get(jpVarRealmGet$book);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(e.h(lVar, jpVarRealmGet$book, map));
            }
            Table.nativeSetLink(j, aVar.g, j3, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(j, aVar.g, j3);
        }
        return j3;
    }

    @Override // defpackage.nr2
    public final void a() {
        if (this.b != null) {
            return;
        }
        a.c cVar = io.realm.a.i.get();
        this.a = (a) cVar.c;
        vl2<w61> vl2Var = new vl2<>(this);
        this.b = vl2Var;
        vl2Var.e = cVar.a;
        vl2Var.c = cVar.b;
        vl2Var.f = cVar.d;
        vl2Var.g = cVar.e;
    }

    @Override // defpackage.nr2
    public final vl2<?> b() {
        return this.b;
    }

    public final int hashCode() {
        vl2<w61> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.w61, defpackage.x61
    public final jp realmGet$book() {
        this.b.e.b();
        if (this.b.c.n0(this.a.g)) {
            return null;
        }
        vl2<w61> vl2Var = this.b;
        return (jp) vl2Var.e.y(jp.class, vl2Var.c.E0(this.a.g), Collections.emptyList());
    }

    @Override // defpackage.w61, defpackage.x61
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.w61, defpackage.x61
    public final String realmGet$tag() {
        this.b.e.b();
        return this.b.c.H0(this.a.f);
    }

    @Override // defpackage.w61, defpackage.x61
    public final int realmGet$tagID() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.e);
    }

    @Override // defpackage.w61, defpackage.x61
    public final int realmGet$type() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w61, defpackage.x61
    public final void realmSet$book(jp jpVar) {
        vl2<w61> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (jpVar == 0) {
                this.b.c.a0(this.a.g);
                return;
            } else {
                this.b.a(jpVar);
                this.b.c.l(this.a.g, ((nr2) jpVar).b().c.a());
                return;
            }
        }
        if (vl2Var.f) {
            gr2 gr2Var = jpVar;
            if (vl2Var.g.contains("book")) {
                return;
            }
            if (jpVar != 0) {
                boolean zIsManaged = lr2.isManaged(jpVar);
                gr2Var = jpVar;
                if (!zIsManaged) {
                    gr2Var = (jp) ((l) this.b.e).c0(jpVar);
                }
            }
            vl2<w61> vl2Var2 = this.b;
            qz2 qz2Var = vl2Var2.c;
            if (gr2Var == null) {
                qz2Var.a0(this.a.g);
            } else {
                vl2Var2.a(gr2Var);
                qz2Var.d().y(this.a.g, qz2Var.a(), ((nr2) gr2Var).b().c.a());
            }
        }
    }

    @Override // defpackage.w61, defpackage.x61
    public final void realmSet$id(int i) {
        vl2<w61> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // defpackage.w61, defpackage.x61
    public final void realmSet$tag(String str) {
        vl2<w61> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.f);
                return;
            } else {
                this.b.c.b(this.a.f, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.f, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.f, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.w61, defpackage.x61
    public final void realmSet$tagID(int i) {
        vl2<w61> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.e, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.e, qz2Var.a(), i);
        }
    }

    @Override // defpackage.w61, defpackage.x61
    public final void realmSet$type(int i) {
        vl2<w61> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.d, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.d, qz2Var.a(), i);
        }
    }

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("GlobalTag = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{type:");
        sbB.append(realmGet$type());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{tagID:");
        sbB.append(realmGet$tagID());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{tag:");
        i0.d(sbB, realmGet$tag() != null ? realmGet$tag() : "null", "}", ",", "{book:");
        return th.g(sbB, realmGet$book() != null ? jp.BOOK_WRAPPER_CLASS : "null", "}", "]");
    }
}
