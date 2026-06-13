package io.realm;

import defpackage.Cdo;
import defpackage.h0;
import defpackage.i0;
import defpackage.lr2;
import defpackage.nr2;
import defpackage.qz2;
import defpackage.r50;
import defpackage.ui1;
import defpackage.vl2;
import io.realm.a;
import io.realm.exceptions.RealmException;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends Cdo implements nr2 {
    public static final OsObjectSchemaInfo c;
    public static final List<String> d;
    public a a;
    public vl2<Cdo> b;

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
        public long p;
        public long q;

        public a(OsSchemaInfo osSchemaInfo) {
            super(15);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a(Cdo.BOOK_HIGHLIGHT_CLASS);
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a("accountId", osObjectSchemaInfoA);
            this.e = a("bookId", osObjectSchemaInfoA);
            this.f = a(Cdo.COL_SERVER_ID, osObjectSchemaInfoA);
            this.g = a("localId", osObjectSchemaInfoA);
            this.h = a(Cdo.COL_NOTE, osObjectSchemaInfoA);
            this.i = a(Cdo.COL_CHAPTER_INDEX, osObjectSchemaInfoA);
            this.j = a(Cdo.COL_START_ATOM_ID, osObjectSchemaInfoA);
            this.k = a(Cdo.COL_START_OFFSET, osObjectSchemaInfoA);
            this.l = a(Cdo.COL_END_ATOM_ID, osObjectSchemaInfoA);
            this.m = a(Cdo.COL_END_OFFSET, osObjectSchemaInfoA);
            this.n = a("creationDate", osObjectSchemaInfoA);
            this.o = a(Cdo.COL_COLOR_INDEX, osObjectSchemaInfoA);
            this.p = a(Cdo.COL_IS_CHANGES_COMMITTED, osObjectSchemaInfoA);
            this.q = a("state", osObjectSchemaInfoA);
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
            aVar2.p = aVar.p;
            aVar2.q = aVar.q;
        }
    }

    static {
        OsObjectSchemaInfo.a aVar = new OsObjectSchemaInfo.a(Cdo.BOOK_HIGHLIGHT_CLASS, 15);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        aVar.b("id", realmFieldType, true, true, true);
        aVar.b("accountId", realmFieldType, false, false, true);
        aVar.b("bookId", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        aVar.b(Cdo.COL_SERVER_ID, realmFieldType2, false, false, false);
        aVar.b("localId", realmFieldType2, false, false, false);
        aVar.b(Cdo.COL_NOTE, realmFieldType2, false, false, false);
        aVar.b(Cdo.COL_CHAPTER_INDEX, realmFieldType, false, false, true);
        aVar.b(Cdo.COL_START_ATOM_ID, realmFieldType, false, false, true);
        aVar.b(Cdo.COL_START_OFFSET, realmFieldType, false, false, true);
        aVar.b(Cdo.COL_END_ATOM_ID, realmFieldType, false, false, true);
        aVar.b(Cdo.COL_END_OFFSET, realmFieldType, false, false, true);
        aVar.b("creationDate", RealmFieldType.DATE, false, false, false);
        aVar.b(Cdo.COL_COLOR_INDEX, realmFieldType, false, false, true);
        aVar.b(Cdo.COL_IS_CHANGES_COMMITTED, RealmFieldType.BOOLEAN, false, false, true);
        aVar.b("state", realmFieldType, false, false, true);
        c = aVar.c();
        ArrayList arrayList = new ArrayList(15);
        arrayList.add("id");
        arrayList.add("accountId");
        arrayList.add("bookId");
        arrayList.add(Cdo.COL_SERVER_ID);
        arrayList.add("localId");
        arrayList.add(Cdo.COL_NOTE);
        arrayList.add(Cdo.COL_CHAPTER_INDEX);
        arrayList.add(Cdo.COL_START_ATOM_ID);
        arrayList.add(Cdo.COL_START_OFFSET);
        arrayList.add(Cdo.COL_END_ATOM_ID);
        arrayList.add(Cdo.COL_END_OFFSET);
        arrayList.add("creationDate");
        arrayList.add(Cdo.COL_COLOR_INDEX);
        arrayList.add(Cdo.COL_IS_CHANGES_COMMITTED);
        arrayList.add("state");
        d = Collections.unmodifiableList(arrayList);
    }

    public d() {
        this.b.c();
    }

    @Override // defpackage.nr2
    public final void a() {
        if (this.b != null) {
            return;
        }
        a.c cVar = io.realm.a.i.get();
        this.a = (a) cVar.c;
        vl2<Cdo> vl2Var = new vl2<>(this);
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
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.b.e.b.c;
        String str2 = dVar.b.e.b.c;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String strM = this.b.c.d().m();
        String strM2 = dVar.b.c.d().m();
        if (strM == null ? strM2 == null : strM.equals(strM2)) {
            return this.b.c.a() == dVar.b.c.a();
        }
        return false;
    }

    public final int hashCode() {
        vl2<Cdo> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final int realmGet$accountId() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.d);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final int realmGet$bookId() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.e);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final int realmGet$chapterIndex() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.i);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final int realmGet$colorIndex() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.o);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final Date realmGet$creationDate() {
        this.b.e.b();
        if (this.b.c.V(this.a.n)) {
            return null;
        }
        return this.b.c.R(this.a.n);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final long realmGet$endAtomId() {
        this.b.e.b();
        return this.b.c.j(this.a.l);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final int realmGet$endOffset() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.m);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final boolean realmGet$isChangesCommitted() {
        this.b.e.b();
        return this.b.c.i(this.a.p);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final String realmGet$localId() {
        this.b.e.b();
        return this.b.c.H0(this.a.g);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final String realmGet$note() {
        this.b.e.b();
        return this.b.c.H0(this.a.h);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final String realmGet$serverId() {
        this.b.e.b();
        return this.b.c.H0(this.a.f);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final long realmGet$startAtomId() {
        this.b.e.b();
        return this.b.c.j(this.a.j);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final int realmGet$startOffset() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.k);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final int realmGet$state() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.q);
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$accountId(int i) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.d, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.d, qz2Var.a(), i);
        }
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$bookId(int i) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.e, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.e, qz2Var.a(), i);
        }
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$chapterIndex(int i) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.i, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.i, qz2Var.a(), i);
        }
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$colorIndex(int i) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.o, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.o, qz2Var.a(), i);
        }
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$creationDate(Date date) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (date == null) {
                this.b.c.o0(this.a.n);
                return;
            } else {
                this.b.c.L0(this.a.n, date);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (date == null) {
                qz2Var.d().A(this.a.n, qz2Var.a());
            } else {
                qz2Var.d().x(this.a.n, qz2Var.a(), date);
            }
        }
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$endAtomId(long j) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.l, j);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.l, qz2Var.a(), j);
        }
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$endOffset(int i) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.m, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.m, qz2Var.a(), i);
        }
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$id(int i) {
        vl2<Cdo> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$isChangesCommitted(boolean z) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.p, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.p, qz2Var.a(), z);
        }
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$localId(String str) {
        vl2<Cdo> vl2Var = this.b;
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

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$note(String str) {
        vl2<Cdo> vl2Var = this.b;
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

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$serverId(String str) {
        vl2<Cdo> vl2Var = this.b;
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

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$startAtomId(long j) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.j, j);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.j, qz2Var.a(), j);
        }
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$startOffset(int i) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.k, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.k, qz2Var.a(), i);
        }
    }

    @Override // defpackage.Cdo, defpackage.eo
    public final void realmSet$state(int i) {
        vl2<Cdo> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.q, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.q, qz2Var.a(), i);
        }
    }

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("BookHighlight = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{accountId:");
        sbB.append(realmGet$accountId());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{bookId:");
        sbB.append(realmGet$bookId());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{serverId:");
        i0.d(sbB, realmGet$serverId() != null ? realmGet$serverId() : "null", "}", ",", "{localId:");
        i0.d(sbB, realmGet$localId() != null ? realmGet$localId() : "null", "}", ",", "{note:");
        i0.d(sbB, realmGet$note() != null ? realmGet$note() : "null", "}", ",", "{chapterIndex:");
        sbB.append(realmGet$chapterIndex());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{startAtomId:");
        sbB.append(realmGet$startAtomId());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{startOffset:");
        sbB.append(realmGet$startOffset());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{endAtomId:");
        sbB.append(realmGet$endAtomId());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{endOffset:");
        sbB.append(realmGet$endOffset());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{creationDate:");
        sbB.append(realmGet$creationDate() != null ? realmGet$creationDate() : "null");
        sbB.append("}");
        sbB.append(",");
        sbB.append("{colorIndex:");
        sbB.append(realmGet$colorIndex());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{isChangesCommitted:");
        sbB.append(realmGet$isChangesCommitted());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{state:");
        sbB.append(realmGet$state());
        return h0.a(sbB, "}", "]");
    }
}
