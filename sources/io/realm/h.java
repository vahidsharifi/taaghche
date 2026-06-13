package io.realm;

import defpackage.gr2;
import defpackage.jp;
import defpackage.lr2;
import defpackage.nr2;
import defpackage.qs1;
import defpackage.qz2;
import defpackage.r50;
import defpackage.th;
import defpackage.ui1;
import defpackage.vl2;
import defpackage.wr2;
import io.realm.a;
import io.realm.exceptions.RealmException;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsResults;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Property;
import io.realm.internal.Table;
import io.realm.internal.UncheckedRow;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends qs1 implements nr2 {
    public static final OsObjectSchemaInfo d;
    public static final List<String> e;
    public a a;
    public vl2<qs1> b;
    public wr2<jp> c;

    public static final class a extends r50 {
        public long c;
        public long d;

        /* JADX WARN: Type inference failed for: r5v3, types: [java.util.HashMap, java.util.Map<java.lang.String, r50$a>] */
        public a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a(qs1.CLASS_NAME);
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a("title", osObjectSchemaInfoA);
            this.a.put(qs1.COL_BOOKS, new r50.a(osSchemaInfo.a(jp.BOOK_WRAPPER_CLASS).c(jp.COL_USER_CATEGORY).b(), RealmFieldType.LINKING_OBJECTS));
        }

        @Override // defpackage.r50
        public final void b(r50 r50Var, r50 r50Var2) {
            a aVar = (a) r50Var;
            a aVar2 = (a) r50Var2;
            aVar2.c = aVar.c;
            aVar2.d = aVar.d;
        }
    }

    static {
        long[] jArr = {Property.nativeCreatePersistedProperty("id", Property.a(RealmFieldType.INTEGER, true), true, true), Property.nativeCreatePersistedProperty("title", Property.a(RealmFieldType.STRING, false), false, false)};
        long[] jArr2 = {Property.nativeCreateComputedLinkProperty(qs1.COL_BOOKS, jp.BOOK_WRAPPER_CLASS, jp.COL_USER_CATEGORY)};
        OsObjectSchemaInfo osObjectSchemaInfo = new OsObjectSchemaInfo(qs1.CLASS_NAME);
        OsObjectSchemaInfo.nativeAddProperties(osObjectSchemaInfo.a, jArr, jArr2);
        d = osObjectSchemaInfo;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add("id");
        arrayList.add("title");
        e = Collections.unmodifiableList(arrayList);
    }

    public h() {
        this.b.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static qs1 c(l lVar, qs1 qs1Var, boolean z, Map<gr2, nr2> map) {
        if (qs1Var instanceof nr2) {
            nr2 nr2Var = (nr2) qs1Var;
            if (nr2Var.b().e != null) {
                io.realm.a aVar = nr2Var.b().e;
                if (aVar.a != lVar.a) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (aVar.b.c.equals(lVar.b.c)) {
                    return qs1Var;
                }
            }
        }
        a.c cVar = io.realm.a.i.get();
        HashMap map2 = (HashMap) map;
        gr2 gr2Var = (nr2) map2.get(qs1Var);
        if (gr2Var != null) {
            return (qs1) gr2Var;
        }
        h hVar = null;
        if (z) {
            Table tableI0 = lVar.i0(qs1.class);
            long jE = tableI0.e(((a) lVar.j.b(qs1.class)).c, qs1Var.realmGet$id());
            if (jE == -1) {
                z = false;
            } else {
                try {
                    cVar.b(lVar, tableI0.o(jE), lVar.j.b(qs1.class), Collections.emptyList());
                    hVar = new h();
                    map2.put(qs1Var, hVar);
                } finally {
                    cVar.a();
                }
            }
        }
        if (z) {
            hVar.realmSet$title(qs1Var.realmGet$title());
            return hVar;
        }
        gr2 gr2Var2 = (nr2) map2.get(qs1Var);
        if (gr2Var2 != null) {
            return (qs1) gr2Var2;
        }
        qs1 qs1Var2 = (qs1) lVar.d0(qs1.class, Integer.valueOf(qs1Var.realmGet$id()), Collections.emptyList());
        map2.put(qs1Var, (nr2) qs1Var2);
        qs1Var2.realmSet$title(qs1Var.realmGet$title());
        return qs1Var2;
    }

    public static qs1 d(qs1 qs1Var, int i, Map map) {
        qs1 qs1Var2;
        if (i > Integer.MAX_VALUE || qs1Var == null) {
            return null;
        }
        HashMap map2 = (HashMap) map;
        nr2.a aVar = (nr2.a) map2.get(qs1Var);
        if (aVar == null) {
            qs1Var2 = new qs1();
            map2.put(qs1Var, new nr2.a(i, qs1Var2));
        } else {
            if (i >= aVar.a) {
                return (qs1) aVar.b;
            }
            qs1 qs1Var3 = (qs1) aVar.b;
            aVar.a = i;
            qs1Var2 = qs1Var3;
        }
        qs1Var2.realmSet$id(qs1Var.realmGet$id());
        qs1Var2.realmSet$title(qs1Var.realmGet$title());
        return qs1Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long g(l lVar, qs1 qs1Var, Map<gr2, Long> map) {
        if (qs1Var instanceof nr2) {
            nr2 nr2Var = (nr2) qs1Var;
            if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                return nr2Var.b().c.a();
            }
        }
        Table tableI0 = lVar.i0(qs1.class);
        long j = tableI0.a;
        a aVar = (a) lVar.j.b(qs1.class);
        long j2 = aVar.c;
        Integer numValueOf = Integer.valueOf(qs1Var.realmGet$id());
        if ((numValueOf != null ? Table.nativeFindFirstInt(j, j2, qs1Var.realmGet$id()) : -1L) != -1) {
            Table.D(numValueOf);
            throw null;
        }
        long jCreateRowWithPrimaryKey = OsObject.createRowWithPrimaryKey(tableI0, j2, Integer.valueOf(qs1Var.realmGet$id()));
        ((HashMap) map).put(qs1Var, Long.valueOf(jCreateRowWithPrimaryKey));
        String strRealmGet$title = qs1Var.realmGet$title();
        if (strRealmGet$title != null) {
            Table.nativeSetString(j, aVar.d, jCreateRowWithPrimaryKey, strRealmGet$title, false);
        }
        return jCreateRowWithPrimaryKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long h(l lVar, qs1 qs1Var, Map<gr2, Long> map) {
        if (qs1Var instanceof nr2) {
            nr2 nr2Var = (nr2) qs1Var;
            if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                return nr2Var.b().c.a();
            }
        }
        Table tableI0 = lVar.i0(qs1.class);
        long j = tableI0.a;
        a aVar = (a) lVar.j.b(qs1.class);
        long j2 = aVar.c;
        long jNativeFindFirstInt = Integer.valueOf(qs1Var.realmGet$id()) != null ? Table.nativeFindFirstInt(j, j2, qs1Var.realmGet$id()) : -1L;
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableI0, j2, Integer.valueOf(qs1Var.realmGet$id()));
        }
        long j3 = jNativeFindFirstInt;
        ((HashMap) map).put(qs1Var, Long.valueOf(j3));
        String strRealmGet$title = qs1Var.realmGet$title();
        if (strRealmGet$title != null) {
            Table.nativeSetString(j, aVar.d, j3, strRealmGet$title, false);
        } else {
            Table.nativeSetNull(j, aVar.d, j3, false);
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
        vl2<qs1> vl2Var = new vl2<>(this);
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
        vl2<qs1> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.qs1
    public final wr2<jp> realmGet$books() {
        io.realm.a aVar = this.b.e;
        aVar.b();
        this.b.c.q0();
        if (this.c == null) {
            qz2 qz2Var = this.b.c;
            int i = wr2.e;
            Table tableF = aVar.I().f(jp.class);
            this.c = new wr2<>(aVar, OsResults.b(aVar.d, (UncheckedRow) qz2Var, tableF), jp.class);
        }
        return this.c;
    }

    @Override // defpackage.qs1, defpackage.rs1
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.qs1, defpackage.rs1
    public final String realmGet$title() {
        this.b.e.b();
        return this.b.c.H0(this.a.d);
    }

    @Override // defpackage.qs1, defpackage.rs1
    public final void realmSet$id(int i) {
        vl2<qs1> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // defpackage.qs1, defpackage.rs1
    public final void realmSet$title(String str) {
        vl2<qs1> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.d);
                return;
            } else {
                this.b.c.b(this.a.d, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.d, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.d, qz2Var.a(), str);
            }
        }
    }

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("LibraryUserCategory = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{title:");
        return th.g(sbB, realmGet$title() != null ? realmGet$title() : "null", "}", "]");
    }
}
