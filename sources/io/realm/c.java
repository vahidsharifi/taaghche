package io.realm;

import defpackage.co;
import defpackage.fr2;
import defpackage.gr2;
import defpackage.i0;
import defpackage.jp;
import defpackage.lr2;
import defpackage.np;
import defpackage.nr2;
import defpackage.qz2;
import defpackage.r50;
import defpackage.ui1;
import defpackage.vl2;
import defpackage.zn;
import io.realm.a;
import io.realm.exceptions.RealmException;
import io.realm.internal.OsList;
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
public final class c extends zn implements nr2 {
    public static final OsObjectSchemaInfo d;
    public static final List<String> e;
    public a a;
    public vl2<zn> b;
    public fr2<np> c;

    public static final class a extends r50 {
        public long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;
        public long l;
        public long m;
        public long n;
        public long o;

        public a(OsSchemaInfo osSchemaInfo) {
            super(13);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a(zn.BOOK_FILE_CLASS);
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a(zn.COL_SIZE, osObjectSchemaInfoA);
            this.e = a("type", osObjectSchemaInfoA);
            this.f = a(zn.COL_DOWNLOAD_ID, osObjectSchemaInfoA);
            this.g = a(zn.COL_STORAGE_PATH, osObjectSchemaInfoA);
            this.h = a(zn.COL_WRAPPED_KEY_BASE_64, osObjectSchemaInfoA);
            this.i = a("book", osObjectSchemaInfoA);
            this.j = a(zn.COL_BOOKMARKS, osObjectSchemaInfoA);
            this.k = a(zn.COL_DURATION, osObjectSchemaInfoA);
            this.l = a("title", osObjectSchemaInfoA);
            this.m = a(zn.COL_SEQUENCE_NO, osObjectSchemaInfoA);
            this.n = a(zn.COL_LINK, osObjectSchemaInfoA);
            this.o = a(zn.COL_DURATION_UPDATED, osObjectSchemaInfoA);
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
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
            aVar2.k = aVar.k;
            aVar2.l = aVar.l;
            aVar2.m = aVar.m;
            aVar2.n = aVar.n;
            aVar2.o = aVar.o;
        }
    }

    static {
        OsObjectSchemaInfo.a aVar = new OsObjectSchemaInfo.a(zn.BOOK_FILE_CLASS, 13);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        aVar.b("id", realmFieldType, true, true, true);
        aVar.b(zn.COL_SIZE, realmFieldType, false, false, true);
        aVar.b("type", realmFieldType, false, false, true);
        aVar.b(zn.COL_DOWNLOAD_ID, realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        aVar.b(zn.COL_STORAGE_PATH, realmFieldType2, false, false, false);
        aVar.b(zn.COL_WRAPPED_KEY_BASE_64, realmFieldType2, false, false, false);
        aVar.a("book", RealmFieldType.OBJECT, jp.BOOK_WRAPPER_CLASS);
        aVar.a(zn.COL_BOOKMARKS, RealmFieldType.LIST, "Bookmark");
        aVar.b(zn.COL_DURATION, realmFieldType, false, false, true);
        aVar.b("title", realmFieldType2, false, false, false);
        aVar.b(zn.COL_SEQUENCE_NO, realmFieldType, false, false, true);
        aVar.b(zn.COL_LINK, realmFieldType2, false, false, false);
        aVar.b(zn.COL_DURATION_UPDATED, RealmFieldType.BOOLEAN, false, false, true);
        d = aVar.c();
        ArrayList arrayList = new ArrayList(13);
        arrayList.add("id");
        arrayList.add(zn.COL_SIZE);
        arrayList.add("type");
        arrayList.add(zn.COL_DOWNLOAD_ID);
        arrayList.add(zn.COL_STORAGE_PATH);
        arrayList.add(zn.COL_WRAPPED_KEY_BASE_64);
        arrayList.add("book");
        arrayList.add(zn.COL_BOOKMARKS);
        arrayList.add(zn.COL_DURATION);
        arrayList.add("title");
        arrayList.add(zn.COL_SEQUENCE_NO);
        arrayList.add(zn.COL_LINK);
        arrayList.add(zn.COL_DURATION_UPDATED);
        e = Collections.unmodifiableList(arrayList);
    }

    public c() {
        this.b.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [co, java.lang.Object, zn] */
    /* JADX WARN: Type inference failed for: r4v13, types: [zn] */
    public static zn c(l lVar, zn znVar, boolean z, Map<gr2, nr2> map) {
        boolean z2;
        c cVar;
        co coVar;
        if (znVar instanceof nr2) {
            nr2 nr2Var = (nr2) znVar;
            if (nr2Var.b().e != null) {
                io.realm.a aVar = nr2Var.b().e;
                if (aVar.a != lVar.a) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (aVar.b.c.equals(lVar.b.c)) {
                    return znVar;
                }
            }
        }
        a.c cVar2 = io.realm.a.i.get();
        HashMap map2 = (HashMap) map;
        gr2 gr2Var = (nr2) map2.get(znVar);
        if (gr2Var != null) {
            return (zn) gr2Var;
        }
        int i = 0;
        if (z) {
            Table tableI0 = lVar.i0(zn.class);
            long jE = tableI0.e(((a) lVar.j.b(zn.class)).c, znVar.realmGet$id());
            if (jE == -1) {
                cVar = null;
                z2 = false;
            } else {
                try {
                    cVar2.b(lVar, tableI0.o(jE), lVar.j.b(zn.class), Collections.emptyList());
                    cVar = new c();
                    map2.put(znVar, cVar);
                    cVar2.a();
                    z2 = z;
                } catch (Throwable th) {
                    cVar2.a();
                    throw th;
                }
            }
        } else {
            z2 = z;
            cVar = null;
        }
        if (!z2) {
            gr2 gr2Var2 = (nr2) map2.get(znVar);
            if (gr2Var2 != null) {
                coVar = (zn) gr2Var2;
            } else {
                coVar = (zn) lVar.d0(zn.class, Integer.valueOf(znVar.realmGet$id()), Collections.emptyList());
                map2.put(znVar, (nr2) coVar);
                coVar.realmSet$size(znVar.realmGet$size());
                coVar.realmSet$type(znVar.realmGet$type());
                coVar.realmSet$downloadId(znVar.realmGet$downloadId());
                coVar.realmSet$storagePath(znVar.realmGet$storagePath());
                coVar.realmSet$wrappedKeyBase64(znVar.realmGet$wrappedKeyBase64());
                jp jpVarRealmGet$book = znVar.realmGet$book();
                if (jpVarRealmGet$book == null) {
                    coVar.realmSet$book(null);
                } else {
                    jp jpVar = (jp) map2.get(jpVarRealmGet$book);
                    if (jpVar != null) {
                        coVar.realmSet$book(jpVar);
                    } else {
                        coVar.realmSet$book(e.c(lVar, jpVarRealmGet$book, z, map));
                    }
                }
                fr2<np> fr2VarRealmGet$bookmarks = znVar.realmGet$bookmarks();
                if (fr2VarRealmGet$bookmarks != null) {
                    fr2<np> fr2VarRealmGet$bookmarks2 = coVar.realmGet$bookmarks();
                    fr2VarRealmGet$bookmarks2.clear();
                    while (i < fr2VarRealmGet$bookmarks.size()) {
                        np npVar = fr2VarRealmGet$bookmarks.get(i);
                        np npVar2 = (np) map2.get(npVar);
                        if (npVar2 != null) {
                            fr2VarRealmGet$bookmarks2.add(npVar2);
                        } else {
                            fr2VarRealmGet$bookmarks2.add(f.c(lVar, npVar, z, map));
                        }
                        i++;
                    }
                }
                coVar.realmSet$duration(znVar.realmGet$duration());
                coVar.realmSet$title(znVar.realmGet$title());
                coVar.realmSet$sequenceNo(znVar.realmGet$sequenceNo());
                coVar.realmSet$link(znVar.realmGet$link());
                coVar.realmSet$durationUpdated(znVar.realmGet$durationUpdated());
            }
            return coVar;
        }
        cVar.realmSet$size(znVar.realmGet$size());
        cVar.realmSet$type(znVar.realmGet$type());
        cVar.realmSet$downloadId(znVar.realmGet$downloadId());
        cVar.realmSet$storagePath(znVar.realmGet$storagePath());
        cVar.realmSet$wrappedKeyBase64(znVar.realmGet$wrappedKeyBase64());
        jp jpVarRealmGet$book2 = znVar.realmGet$book();
        if (jpVarRealmGet$book2 == null) {
            cVar.realmSet$book(null);
        } else {
            jp jpVar2 = (jp) map2.get(jpVarRealmGet$book2);
            if (jpVar2 != null) {
                cVar.realmSet$book(jpVar2);
            } else {
                cVar.realmSet$book(e.c(lVar, jpVarRealmGet$book2, true, map));
            }
        }
        fr2<np> fr2VarRealmGet$bookmarks3 = znVar.realmGet$bookmarks();
        fr2<np> fr2VarRealmGet$bookmarks4 = cVar.realmGet$bookmarks();
        if (fr2VarRealmGet$bookmarks3 == null || fr2VarRealmGet$bookmarks3.size() != fr2VarRealmGet$bookmarks4.size()) {
            fr2VarRealmGet$bookmarks4.clear();
            if (fr2VarRealmGet$bookmarks3 != null) {
                while (i < fr2VarRealmGet$bookmarks3.size()) {
                    np npVar3 = fr2VarRealmGet$bookmarks3.get(i);
                    np npVar4 = (np) map2.get(npVar3);
                    if (npVar4 != null) {
                        fr2VarRealmGet$bookmarks4.add(npVar4);
                    } else {
                        fr2VarRealmGet$bookmarks4.add(f.c(lVar, npVar3, true, map));
                    }
                    i++;
                }
            }
        } else {
            int size = fr2VarRealmGet$bookmarks3.size();
            while (i < size) {
                np npVar5 = fr2VarRealmGet$bookmarks3.get(i);
                np npVar6 = (np) map2.get(npVar5);
                if (npVar6 != null) {
                    fr2VarRealmGet$bookmarks4.set(i, npVar6);
                } else {
                    fr2VarRealmGet$bookmarks4.set(i, f.c(lVar, npVar5, true, map));
                }
                i++;
            }
        }
        cVar.realmSet$duration(znVar.realmGet$duration());
        cVar.realmSet$title(znVar.realmGet$title());
        cVar.realmSet$sequenceNo(znVar.realmGet$sequenceNo());
        cVar.realmSet$link(znVar.realmGet$link());
        cVar.realmSet$durationUpdated(znVar.realmGet$durationUpdated());
        return cVar;
    }

    public static zn d(zn znVar, int i, Map map) {
        zn znVar2;
        if (i > Integer.MAX_VALUE || znVar == null) {
            return null;
        }
        HashMap map2 = (HashMap) map;
        nr2.a aVar = (nr2.a) map2.get(znVar);
        if (aVar == null) {
            znVar2 = new zn();
            map2.put(znVar, new nr2.a(i, znVar2));
        } else {
            if (i >= aVar.a) {
                return (zn) aVar.b;
            }
            zn znVar3 = (zn) aVar.b;
            aVar.a = i;
            znVar2 = znVar3;
        }
        znVar2.realmSet$id(znVar.realmGet$id());
        znVar2.realmSet$size(znVar.realmGet$size());
        znVar2.realmSet$type(znVar.realmGet$type());
        znVar2.realmSet$downloadId(znVar.realmGet$downloadId());
        znVar2.realmSet$storagePath(znVar.realmGet$storagePath());
        znVar2.realmSet$wrappedKeyBase64(znVar.realmGet$wrappedKeyBase64());
        int i2 = i + 1;
        znVar2.realmSet$book(e.d(znVar.realmGet$book(), i2, map));
        if (i == Integer.MAX_VALUE) {
            znVar2.realmSet$bookmarks(null);
        } else {
            fr2<np> fr2VarRealmGet$bookmarks = znVar.realmGet$bookmarks();
            fr2<np> fr2Var = new fr2<>();
            znVar2.realmSet$bookmarks(fr2Var);
            int size = fr2VarRealmGet$bookmarks.size();
            for (int i3 = 0; i3 < size; i3++) {
                fr2Var.add(f.d(fr2VarRealmGet$bookmarks.get(i3), i2, map));
            }
        }
        znVar2.realmSet$duration(znVar.realmGet$duration());
        znVar2.realmSet$title(znVar.realmGet$title());
        znVar2.realmSet$sequenceNo(znVar.realmGet$sequenceNo());
        znVar2.realmSet$link(znVar.realmGet$link());
        znVar2.realmSet$durationUpdated(znVar.realmGet$durationUpdated());
        return znVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long g(l lVar, zn znVar, Map<gr2, Long> map) {
        long j;
        if (znVar instanceof nr2) {
            nr2 nr2Var = (nr2) znVar;
            if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                return nr2Var.b().c.a();
            }
        }
        Table tableI0 = lVar.i0(zn.class);
        long j2 = tableI0.a;
        a aVar = (a) lVar.j.b(zn.class);
        long j3 = aVar.c;
        Integer numValueOf = Integer.valueOf(znVar.realmGet$id());
        if ((numValueOf != null ? Table.nativeFindFirstInt(j2, j3, znVar.realmGet$id()) : -1L) != -1) {
            Table.D(numValueOf);
            throw null;
        }
        long jCreateRowWithPrimaryKey = OsObject.createRowWithPrimaryKey(tableI0, j3, Integer.valueOf(znVar.realmGet$id()));
        HashMap map2 = (HashMap) map;
        map2.put(znVar, Long.valueOf(jCreateRowWithPrimaryKey));
        Table.nativeSetLong(j2, aVar.d, jCreateRowWithPrimaryKey, znVar.realmGet$size(), false);
        Table.nativeSetLong(j2, aVar.e, jCreateRowWithPrimaryKey, znVar.realmGet$type(), false);
        Table.nativeSetLong(j2, aVar.f, jCreateRowWithPrimaryKey, znVar.realmGet$downloadId(), false);
        String strRealmGet$storagePath = znVar.realmGet$storagePath();
        if (strRealmGet$storagePath != null) {
            Table.nativeSetString(j2, aVar.g, jCreateRowWithPrimaryKey, strRealmGet$storagePath, false);
        }
        String strRealmGet$wrappedKeyBase64 = znVar.realmGet$wrappedKeyBase64();
        if (strRealmGet$wrappedKeyBase64 != null) {
            Table.nativeSetString(j2, aVar.h, jCreateRowWithPrimaryKey, strRealmGet$wrappedKeyBase64, false);
        }
        jp jpVarRealmGet$book = znVar.realmGet$book();
        if (jpVarRealmGet$book != null) {
            Long lValueOf = (Long) map2.get(jpVarRealmGet$book);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(e.g(lVar, jpVarRealmGet$book, map));
            }
            Table.nativeSetLink(j2, aVar.i, jCreateRowWithPrimaryKey, lValueOf.longValue(), false);
        }
        fr2<np> fr2VarRealmGet$bookmarks = znVar.realmGet$bookmarks();
        if (fr2VarRealmGet$bookmarks != null) {
            j = jCreateRowWithPrimaryKey;
            OsList osList = new OsList(tableI0.o(j), aVar.j);
            for (np npVar : fr2VarRealmGet$bookmarks) {
                Long lValueOf2 = (Long) map2.get(npVar);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(f.g(lVar, npVar, map));
                }
                osList.h(lValueOf2.longValue());
            }
        } else {
            j = jCreateRowWithPrimaryKey;
        }
        long j4 = j;
        Table.nativeSetLong(j2, aVar.k, j, znVar.realmGet$duration(), false);
        String strRealmGet$title = znVar.realmGet$title();
        if (strRealmGet$title != null) {
            Table.nativeSetString(j2, aVar.l, j4, strRealmGet$title, false);
        }
        Table.nativeSetLong(j2, aVar.m, j4, znVar.realmGet$sequenceNo(), false);
        String strRealmGet$link = znVar.realmGet$link();
        if (strRealmGet$link != null) {
            Table.nativeSetString(j2, aVar.n, j4, strRealmGet$link, false);
        }
        Table.nativeSetBoolean(j2, aVar.o, j4, znVar.realmGet$durationUpdated(), false);
        return j4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long h(l lVar, zn znVar, Map<gr2, Long> map) {
        long j;
        if (znVar instanceof nr2) {
            nr2 nr2Var = (nr2) znVar;
            if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                return nr2Var.b().c.a();
            }
        }
        Table tableI0 = lVar.i0(zn.class);
        long j2 = tableI0.a;
        a aVar = (a) lVar.j.b(zn.class);
        long j3 = aVar.c;
        long jNativeFindFirstInt = Integer.valueOf(znVar.realmGet$id()) != null ? Table.nativeFindFirstInt(j2, j3, znVar.realmGet$id()) : -1L;
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableI0, j3, Integer.valueOf(znVar.realmGet$id()));
        }
        long j4 = jNativeFindFirstInt;
        HashMap map2 = (HashMap) map;
        map2.put(znVar, Long.valueOf(j4));
        Table.nativeSetLong(j2, aVar.d, j4, znVar.realmGet$size(), false);
        Table.nativeSetLong(j2, aVar.e, j4, znVar.realmGet$type(), false);
        Table.nativeSetLong(j2, aVar.f, j4, znVar.realmGet$downloadId(), false);
        String strRealmGet$storagePath = znVar.realmGet$storagePath();
        if (strRealmGet$storagePath != null) {
            Table.nativeSetString(j2, aVar.g, j4, strRealmGet$storagePath, false);
        } else {
            Table.nativeSetNull(j2, aVar.g, j4, false);
        }
        String strRealmGet$wrappedKeyBase64 = znVar.realmGet$wrappedKeyBase64();
        if (strRealmGet$wrappedKeyBase64 != null) {
            Table.nativeSetString(j2, aVar.h, j4, strRealmGet$wrappedKeyBase64, false);
        } else {
            Table.nativeSetNull(j2, aVar.h, j4, false);
        }
        jp jpVarRealmGet$book = znVar.realmGet$book();
        if (jpVarRealmGet$book != null) {
            Long lValueOf = (Long) map2.get(jpVarRealmGet$book);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(e.h(lVar, jpVarRealmGet$book, map));
            }
            Table.nativeSetLink(j2, aVar.i, j4, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(j2, aVar.i, j4);
        }
        long j5 = j4;
        OsList osList = new OsList(tableI0.o(j5), aVar.j);
        fr2<np> fr2VarRealmGet$bookmarks = znVar.realmGet$bookmarks();
        if (fr2VarRealmGet$bookmarks == null || fr2VarRealmGet$bookmarks.size() != osList.K()) {
            j = j5;
            osList.A();
            if (fr2VarRealmGet$bookmarks != null) {
                for (np npVar : fr2VarRealmGet$bookmarks) {
                    Long lValueOf2 = (Long) map2.get(npVar);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(f.h(lVar, npVar, map));
                    }
                    osList.h(lValueOf2.longValue());
                }
            }
        } else {
            int size = fr2VarRealmGet$bookmarks.size();
            int i = 0;
            while (i < size) {
                np npVar2 = fr2VarRealmGet$bookmarks.get(i);
                Long lValueOf3 = (Long) map2.get(npVar2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(f.h(lVar, npVar2, map));
                }
                osList.I(i, lValueOf3.longValue());
                i++;
                j5 = j5;
            }
            j = j5;
        }
        long j6 = j;
        Table.nativeSetLong(j2, aVar.k, j, znVar.realmGet$duration(), false);
        String strRealmGet$title = znVar.realmGet$title();
        if (strRealmGet$title != null) {
            Table.nativeSetString(j2, aVar.l, j6, strRealmGet$title, false);
        } else {
            Table.nativeSetNull(j2, aVar.l, j6, false);
        }
        Table.nativeSetLong(j2, aVar.m, j6, znVar.realmGet$sequenceNo(), false);
        String strRealmGet$link = znVar.realmGet$link();
        if (strRealmGet$link != null) {
            Table.nativeSetString(j2, aVar.n, j6, strRealmGet$link, false);
        } else {
            Table.nativeSetNull(j2, aVar.n, j6, false);
        }
        Table.nativeSetBoolean(j2, aVar.o, j6, znVar.realmGet$durationUpdated(), false);
        return j6;
    }

    @Override // defpackage.nr2
    public final void a() {
        if (this.b != null) {
            return;
        }
        a.c cVar = io.realm.a.i.get();
        this.a = (a) cVar.c;
        vl2<zn> vl2Var = new vl2<>(this);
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
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        String str = this.b.e.b.c;
        String str2 = cVar.b.e.b.c;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String strM = this.b.c.d().m();
        String strM2 = cVar.b.c.d().m();
        if (strM == null ? strM2 == null : strM.equals(strM2)) {
            return this.b.c.a() == cVar.b.c.a();
        }
        return false;
    }

    public final int hashCode() {
        vl2<zn> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.zn, defpackage.co
    public final jp realmGet$book() {
        this.b.e.b();
        if (this.b.c.n0(this.a.i)) {
            return null;
        }
        vl2<zn> vl2Var = this.b;
        return (jp) vl2Var.e.y(jp.class, vl2Var.c.E0(this.a.i), Collections.emptyList());
    }

    @Override // defpackage.zn, defpackage.co
    public final fr2<np> realmGet$bookmarks() {
        this.b.e.b();
        fr2<np> fr2Var = this.c;
        if (fr2Var != null) {
            return fr2Var;
        }
        fr2<np> fr2Var2 = new fr2<>((Class<np>) np.class, this.b.c.x(this.a.j), this.b.e);
        this.c = fr2Var2;
        return fr2Var2;
    }

    @Override // defpackage.zn, defpackage.co
    public final int realmGet$downloadId() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.f);
    }

    @Override // defpackage.zn, defpackage.co
    public final long realmGet$duration() {
        this.b.e.b();
        return this.b.c.j(this.a.k);
    }

    @Override // defpackage.zn, defpackage.co
    public final boolean realmGet$durationUpdated() {
        this.b.e.b();
        return this.b.c.i(this.a.o);
    }

    @Override // defpackage.zn, defpackage.co
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.zn, defpackage.co
    public final String realmGet$link() {
        this.b.e.b();
        return this.b.c.H0(this.a.n);
    }

    @Override // defpackage.zn, defpackage.co
    public final int realmGet$sequenceNo() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.m);
    }

    @Override // defpackage.zn, defpackage.co
    public final long realmGet$size() {
        this.b.e.b();
        return this.b.c.j(this.a.d);
    }

    @Override // defpackage.zn, defpackage.co
    public final String realmGet$storagePath() {
        this.b.e.b();
        return this.b.c.H0(this.a.g);
    }

    @Override // defpackage.zn, defpackage.co
    public final String realmGet$title() {
        this.b.e.b();
        return this.b.c.H0(this.a.l);
    }

    @Override // defpackage.zn, defpackage.co
    public final int realmGet$type() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.e);
    }

    @Override // defpackage.zn, defpackage.co
    public final String realmGet$wrappedKeyBase64() {
        this.b.e.b();
        return this.b.c.H0(this.a.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zn, defpackage.co
    public final void realmSet$book(jp jpVar) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (jpVar == 0) {
                this.b.c.a0(this.a.i);
                return;
            } else {
                this.b.a(jpVar);
                this.b.c.l(this.a.i, ((nr2) jpVar).b().c.a());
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
            vl2<zn> vl2Var2 = this.b;
            qz2 qz2Var = vl2Var2.c;
            if (gr2Var == null) {
                qz2Var.a0(this.a.i);
            } else {
                vl2Var2.a(gr2Var);
                qz2Var.d().y(this.a.i, qz2Var.a(), ((nr2) gr2Var).b().c.a());
            }
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$bookmarks(fr2<np> fr2Var) {
        vl2<zn> vl2Var = this.b;
        if (vl2Var.b) {
            if (!vl2Var.f || vl2Var.g.contains(zn.COL_BOOKMARKS)) {
                return;
            }
            if (fr2Var != null && !fr2Var.k()) {
                l lVar = (l) this.b.e;
                fr2<np> fr2Var2 = new fr2<>();
                for (np npVar : fr2Var) {
                    if (npVar == null || lr2.isManaged(npVar)) {
                        fr2Var2.add(npVar);
                    } else {
                        fr2Var2.add((np) lVar.c0(npVar));
                    }
                }
                fr2Var = fr2Var2;
            }
        }
        this.b.e.b();
        OsList osListX = this.b.c.x(this.a.j);
        int i = 0;
        if (fr2Var != null && fr2Var.size() == osListX.K()) {
            int size = fr2Var.size();
            while (i < size) {
                gr2 gr2Var = (np) fr2Var.get(i);
                this.b.a(gr2Var);
                osListX.I(i, ((nr2) gr2Var).b().c.a());
                i++;
            }
            return;
        }
        osListX.A();
        if (fr2Var == null) {
            return;
        }
        int size2 = fr2Var.size();
        while (i < size2) {
            gr2 gr2Var2 = (np) fr2Var.get(i);
            this.b.a(gr2Var2);
            osListX.h(((nr2) gr2Var2).b().c.a());
            i++;
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$downloadId(int i) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.f, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.f, qz2Var.a(), i);
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$duration(long j) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.k, j);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.k, qz2Var.a(), j);
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$durationUpdated(boolean z) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.o, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.o, qz2Var.a(), z);
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$id(int i) {
        vl2<zn> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$link(String str) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.n);
                return;
            } else {
                this.b.c.b(this.a.n, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.n, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.n, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$sequenceNo(int i) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.m, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.m, qz2Var.a(), i);
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$size(long j) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.d, j);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.d, qz2Var.a(), j);
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$storagePath(String str) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.g);
                return;
            } else {
                this.b.c.b(this.a.g, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.g, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.g, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$title(String str) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.l);
                return;
            } else {
                this.b.c.b(this.a.l, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.l, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.l, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$type(int i) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.e, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.e, qz2Var.a(), i);
        }
    }

    @Override // defpackage.zn, defpackage.co
    public final void realmSet$wrappedKeyBase64(String str) {
        vl2<zn> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.h);
                return;
            } else {
                this.b.c.b(this.a.h, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.h, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.h, qz2Var.a(), str);
            }
        }
    }

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("BookFile = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{size:");
        sbB.append(realmGet$size());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{type:");
        sbB.append(realmGet$type());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{downloadId:");
        sbB.append(realmGet$downloadId());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{storagePath:");
        i0.d(sbB, realmGet$storagePath() != null ? realmGet$storagePath() : "null", "}", ",", "{wrappedKeyBase64:");
        i0.d(sbB, realmGet$wrappedKeyBase64() != null ? realmGet$wrappedKeyBase64() : "null", "}", ",", "{book:");
        i0.d(sbB, realmGet$book() != null ? jp.BOOK_WRAPPER_CLASS : "null", "}", ",", "{bookmarks:");
        sbB.append("RealmList<Bookmark>[");
        sbB.append(realmGet$bookmarks().size());
        sbB.append("]");
        sbB.append("}");
        sbB.append(",");
        sbB.append("{duration:");
        sbB.append(realmGet$duration());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{title:");
        i0.d(sbB, realmGet$title() != null ? realmGet$title() : "null", "}", ",", "{sequenceNo:");
        sbB.append(realmGet$sequenceNo());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{link:");
        i0.d(sbB, realmGet$link() != null ? realmGet$link() : "null", "}", ",", "{durationUpdated:");
        sbB.append(realmGet$durationUpdated());
        sbB.append("}");
        sbB.append("]");
        return sbB.toString();
    }
}
