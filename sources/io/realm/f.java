package io.realm;

import defpackage.Cdo;
import defpackage.gr2;
import defpackage.i0;
import defpackage.lr2;
import defpackage.np;
import defpackage.nr2;
import defpackage.qz2;
import defpackage.r50;
import defpackage.th;
import defpackage.ui1;
import defpackage.vl2;
import defpackage.zn;
import io.realm.a;
import io.realm.exceptions.RealmException;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends np implements nr2 {
    public static final OsObjectSchemaInfo c;
    public static final List<String> d;
    public a a;
    public vl2<np> b;

    public static final class a extends r50 {
        public long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;

        public a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a("Bookmark");
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a(np.COL_PAGE_NO, osObjectSchemaInfoA);
            this.e = a("percentage", osObjectSchemaInfoA);
            this.f = a(Cdo.COL_NOTE, osObjectSchemaInfoA);
            this.g = a("creationDate", osObjectSchemaInfoA);
            this.h = a(np.COL_BOOK_FILE, osObjectSchemaInfoA);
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
            aVar2.h = aVar.h;
        }
    }

    static {
        OsObjectSchemaInfo.a aVar = new OsObjectSchemaInfo.a("Bookmark", 6);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        aVar.b("id", realmFieldType, true, true, true);
        aVar.b(np.COL_PAGE_NO, realmFieldType, false, false, true);
        aVar.b("percentage", RealmFieldType.DOUBLE, false, false, true);
        aVar.b(Cdo.COL_NOTE, RealmFieldType.STRING, false, false, false);
        aVar.b("creationDate", RealmFieldType.DATE, false, false, false);
        aVar.a(np.COL_BOOK_FILE, RealmFieldType.OBJECT, zn.BOOK_FILE_CLASS);
        c = aVar.c();
        ArrayList arrayList = new ArrayList(6);
        arrayList.add("id");
        arrayList.add(np.COL_PAGE_NO);
        arrayList.add("percentage");
        arrayList.add(Cdo.COL_NOTE);
        arrayList.add("creationDate");
        arrayList.add(np.COL_BOOK_FILE);
        d = Collections.unmodifiableList(arrayList);
    }

    public f() {
        this.b.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d5  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, np, op] */
    /* JADX WARN: Type inference failed for: r3v9, types: [np] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.np c(io.realm.l r9, defpackage.np r10, boolean r11, java.util.Map<defpackage.gr2, defpackage.nr2> r12) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.realm.f.c(io.realm.l, np, boolean, java.util.Map):np");
    }

    public static np d(np npVar, int i, Map map) {
        np npVar2;
        if (i > Integer.MAX_VALUE || npVar == null) {
            return null;
        }
        HashMap map2 = (HashMap) map;
        nr2.a aVar = (nr2.a) map2.get(npVar);
        if (aVar == null) {
            npVar2 = new np();
            map2.put(npVar, new nr2.a(i, npVar2));
        } else {
            if (i >= aVar.a) {
                return (np) aVar.b;
            }
            np npVar3 = (np) aVar.b;
            aVar.a = i;
            npVar2 = npVar3;
        }
        npVar2.realmSet$id(npVar.realmGet$id());
        npVar2.realmSet$pageNo(npVar.realmGet$pageNo());
        npVar2.realmSet$percentage(npVar.realmGet$percentage());
        npVar2.realmSet$note(npVar.realmGet$note());
        npVar2.realmSet$creationDate(npVar.realmGet$creationDate());
        npVar2.realmSet$file(c.d(npVar.realmGet$file(), i + 1, map));
        return npVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long g(l lVar, np npVar, Map<gr2, Long> map) {
        if (npVar instanceof nr2) {
            nr2 nr2Var = (nr2) npVar;
            if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                return nr2Var.b().c.a();
            }
        }
        Table tableI0 = lVar.i0(np.class);
        long j = tableI0.a;
        a aVar = (a) lVar.j.b(np.class);
        long j2 = aVar.c;
        Integer numValueOf = Integer.valueOf(npVar.realmGet$id());
        if ((numValueOf != null ? Table.nativeFindFirstInt(j, j2, npVar.realmGet$id()) : -1L) != -1) {
            Table.D(numValueOf);
            throw null;
        }
        long jCreateRowWithPrimaryKey = OsObject.createRowWithPrimaryKey(tableI0, j2, Integer.valueOf(npVar.realmGet$id()));
        HashMap map2 = (HashMap) map;
        map2.put(npVar, Long.valueOf(jCreateRowWithPrimaryKey));
        Table.nativeSetLong(j, aVar.d, jCreateRowWithPrimaryKey, npVar.realmGet$pageNo(), false);
        Table.nativeSetDouble(j, aVar.e, jCreateRowWithPrimaryKey, npVar.realmGet$percentage(), false);
        String strRealmGet$note = npVar.realmGet$note();
        if (strRealmGet$note != null) {
            Table.nativeSetString(j, aVar.f, jCreateRowWithPrimaryKey, strRealmGet$note, false);
        }
        Date dateRealmGet$creationDate = npVar.realmGet$creationDate();
        if (dateRealmGet$creationDate != null) {
            Table.nativeSetTimestamp(j, aVar.g, jCreateRowWithPrimaryKey, dateRealmGet$creationDate.getTime(), false);
        }
        zn znVarRealmGet$file = npVar.realmGet$file();
        if (znVarRealmGet$file != null) {
            Long lValueOf = (Long) map2.get(znVarRealmGet$file);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(c.g(lVar, znVarRealmGet$file, map));
            }
            Table.nativeSetLink(j, aVar.h, jCreateRowWithPrimaryKey, lValueOf.longValue(), false);
        }
        return jCreateRowWithPrimaryKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long h(l lVar, np npVar, Map<gr2, Long> map) {
        if (npVar instanceof nr2) {
            nr2 nr2Var = (nr2) npVar;
            if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                return nr2Var.b().c.a();
            }
        }
        Table tableI0 = lVar.i0(np.class);
        long j = tableI0.a;
        a aVar = (a) lVar.j.b(np.class);
        long j2 = aVar.c;
        long jNativeFindFirstInt = Integer.valueOf(npVar.realmGet$id()) != null ? Table.nativeFindFirstInt(j, j2, npVar.realmGet$id()) : -1L;
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableI0, j2, Integer.valueOf(npVar.realmGet$id()));
        }
        long j3 = jNativeFindFirstInt;
        HashMap map2 = (HashMap) map;
        map2.put(npVar, Long.valueOf(j3));
        Table.nativeSetLong(j, aVar.d, j3, npVar.realmGet$pageNo(), false);
        Table.nativeSetDouble(j, aVar.e, j3, npVar.realmGet$percentage(), false);
        String strRealmGet$note = npVar.realmGet$note();
        if (strRealmGet$note != null) {
            Table.nativeSetString(j, aVar.f, j3, strRealmGet$note, false);
        } else {
            Table.nativeSetNull(j, aVar.f, j3, false);
        }
        Date dateRealmGet$creationDate = npVar.realmGet$creationDate();
        if (dateRealmGet$creationDate != null) {
            Table.nativeSetTimestamp(j, aVar.g, j3, dateRealmGet$creationDate.getTime(), false);
        } else {
            Table.nativeSetNull(j, aVar.g, j3, false);
        }
        zn znVarRealmGet$file = npVar.realmGet$file();
        if (znVarRealmGet$file != null) {
            Long lValueOf = (Long) map2.get(znVarRealmGet$file);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(c.h(lVar, znVarRealmGet$file, map));
            }
            Table.nativeSetLink(j, aVar.h, j3, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(j, aVar.h, j3);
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
        vl2<np> vl2Var = new vl2<>(this);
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.b.e.b.c;
        String str2 = fVar.b.e.b.c;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String strM = this.b.c.d().m();
        String strM2 = fVar.b.c.d().m();
        if (strM == null ? strM2 == null : strM.equals(strM2)) {
            return this.b.c.a() == fVar.b.c.a();
        }
        return false;
    }

    public final int hashCode() {
        vl2<np> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.np, defpackage.op
    public final Date realmGet$creationDate() {
        this.b.e.b();
        if (this.b.c.V(this.a.g)) {
            return null;
        }
        return this.b.c.R(this.a.g);
    }

    @Override // defpackage.np, defpackage.op
    public final zn realmGet$file() {
        this.b.e.b();
        if (this.b.c.n0(this.a.h)) {
            return null;
        }
        vl2<np> vl2Var = this.b;
        return (zn) vl2Var.e.y(zn.class, vl2Var.c.E0(this.a.h), Collections.emptyList());
    }

    @Override // defpackage.np, defpackage.op
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.np, defpackage.op
    public final String realmGet$note() {
        this.b.e.b();
        return this.b.c.H0(this.a.f);
    }

    @Override // defpackage.np, defpackage.op
    public final int realmGet$pageNo() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.d);
    }

    @Override // defpackage.np, defpackage.op
    public final double realmGet$percentage() {
        this.b.e.b();
        return this.b.c.w0(this.a.e);
    }

    @Override // defpackage.np, defpackage.op
    public final void realmSet$creationDate(Date date) {
        vl2<np> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (date == null) {
                this.b.c.o0(this.a.g);
                return;
            } else {
                this.b.c.L0(this.a.g, date);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (date == null) {
                qz2Var.d().A(this.a.g, qz2Var.a());
            } else {
                qz2Var.d().x(this.a.g, qz2Var.a(), date);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.np, defpackage.op
    public final void realmSet$file(zn znVar) {
        vl2<np> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (znVar == 0) {
                this.b.c.a0(this.a.h);
                return;
            } else {
                this.b.a(znVar);
                this.b.c.l(this.a.h, ((nr2) znVar).b().c.a());
                return;
            }
        }
        if (vl2Var.f) {
            gr2 gr2Var = znVar;
            if (vl2Var.g.contains(np.COL_BOOK_FILE)) {
                return;
            }
            if (znVar != 0) {
                boolean zIsManaged = lr2.isManaged(znVar);
                gr2Var = znVar;
                if (!zIsManaged) {
                    gr2Var = (zn) ((l) this.b.e).c0(znVar);
                }
            }
            vl2<np> vl2Var2 = this.b;
            qz2 qz2Var = vl2Var2.c;
            if (gr2Var == null) {
                qz2Var.a0(this.a.h);
            } else {
                vl2Var2.a(gr2Var);
                qz2Var.d().y(this.a.h, qz2Var.a(), ((nr2) gr2Var).b().c.a());
            }
        }
    }

    @Override // defpackage.np, defpackage.op
    public final void realmSet$id(int i) {
        vl2<np> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // defpackage.np, defpackage.op
    public final void realmSet$note(String str) {
        vl2<np> vl2Var = this.b;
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

    @Override // defpackage.np, defpackage.op
    public final void realmSet$pageNo(int i) {
        vl2<np> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.d, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.d, qz2Var.a(), i);
        }
    }

    @Override // defpackage.np, defpackage.op
    public final void realmSet$percentage(double d2) {
        vl2<np> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.S0(this.a.e, d2);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            Table tableD = qz2Var.d();
            long j = this.a.e;
            long jA = qz2Var.a();
            tableD.d();
            Table.nativeSetDouble(tableD.a, j, jA, d2, true);
        }
    }

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("Bookmark = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{pageNo:");
        sbB.append(realmGet$pageNo());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{percentage:");
        sbB.append(realmGet$percentage());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{note:");
        i0.d(sbB, realmGet$note() != null ? realmGet$note() : "null", "}", ",", "{creationDate:");
        sbB.append(realmGet$creationDate() != null ? realmGet$creationDate() : "null");
        sbB.append("}");
        sbB.append(",");
        sbB.append("{file:");
        return th.g(sbB, realmGet$file() != null ? zn.BOOK_FILE_CLASS : "null", "}", "]");
    }
}
