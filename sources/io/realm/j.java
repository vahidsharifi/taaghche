package io.realm;

import defpackage.i0;
import defpackage.lr2;
import defpackage.nr2;
import defpackage.qz2;
import defpackage.r50;
import defpackage.th;
import defpackage.ui1;
import defpackage.up2;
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
public final class j extends up2 implements nr2 {
    public static final OsObjectSchemaInfo c;
    public static final List<String> d;
    public a a;
    public vl2<up2> b;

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

        public a(OsSchemaInfo osSchemaInfo) {
            super(11);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a(up2.READING_EVENT_CLASS);
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a("localId", osObjectSchemaInfoA);
            this.e = a("accountId", osObjectSchemaInfoA);
            this.f = a("bookId", osObjectSchemaInfoA);
            this.g = a(up2.COL_OPENED_TIME, osObjectSchemaInfoA);
            this.h = a(up2.COL_CLOSED_TIME, osObjectSchemaInfoA);
            this.i = a(up2.COL_OPENED_POSITION, osObjectSchemaInfoA);
            this.j = a(up2.COL_CLOSED_POSITION, osObjectSchemaInfoA);
            this.k = a(up2.COL_READ_TIME, osObjectSchemaInfoA);
            this.l = a(up2.COL_FILE_TYPE, osObjectSchemaInfoA);
            this.m = a(up2.COL_SIGN, osObjectSchemaInfoA);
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
        }
    }

    static {
        OsObjectSchemaInfo.a aVar = new OsObjectSchemaInfo.a(up2.READING_EVENT_CLASS, 11);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        aVar.b("id", realmFieldType, true, true, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        aVar.b("localId", realmFieldType2, false, false, false);
        aVar.b("accountId", realmFieldType, false, false, true);
        aVar.b("bookId", realmFieldType, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.DATE;
        aVar.b(up2.COL_OPENED_TIME, realmFieldType3, false, false, false);
        aVar.b(up2.COL_CLOSED_TIME, realmFieldType3, false, false, false);
        aVar.b(up2.COL_OPENED_POSITION, realmFieldType2, false, false, false);
        aVar.b(up2.COL_CLOSED_POSITION, realmFieldType2, false, false, false);
        aVar.b(up2.COL_READ_TIME, realmFieldType2, false, false, false);
        aVar.b(up2.COL_FILE_TYPE, realmFieldType, false, false, true);
        aVar.b(up2.COL_SIGN, realmFieldType2, false, false, false);
        c = aVar.c();
        ArrayList arrayList = new ArrayList(11);
        arrayList.add("id");
        arrayList.add("localId");
        arrayList.add("accountId");
        arrayList.add("bookId");
        arrayList.add(up2.COL_OPENED_TIME);
        arrayList.add(up2.COL_CLOSED_TIME);
        arrayList.add(up2.COL_OPENED_POSITION);
        arrayList.add(up2.COL_CLOSED_POSITION);
        arrayList.add(up2.COL_READ_TIME);
        arrayList.add(up2.COL_FILE_TYPE);
        arrayList.add(up2.COL_SIGN);
        d = Collections.unmodifiableList(arrayList);
    }

    public j() {
        this.b.c();
    }

    @Override // defpackage.nr2
    public final void a() {
        if (this.b != null) {
            return;
        }
        a.c cVar = io.realm.a.i.get();
        this.a = (a) cVar.c;
        vl2<up2> vl2Var = new vl2<>(this);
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
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        String str = this.b.e.b.c;
        String str2 = jVar.b.e.b.c;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String strM = this.b.c.d().m();
        String strM2 = jVar.b.c.d().m();
        if (strM == null ? strM2 == null : strM.equals(strM2)) {
            return this.b.c.a() == jVar.b.c.a();
        }
        return false;
    }

    public final int hashCode() {
        vl2<up2> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.up2, defpackage.vp2
    public final int realmGet$accountId() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.e);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final int realmGet$bookId() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.f);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final String realmGet$closedPosition() {
        this.b.e.b();
        return this.b.c.H0(this.a.j);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final Date realmGet$closedTime() {
        this.b.e.b();
        if (this.b.c.V(this.a.h)) {
            return null;
        }
        return this.b.c.R(this.a.h);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final int realmGet$fileType() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.l);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final String realmGet$localId() {
        this.b.e.b();
        return this.b.c.H0(this.a.d);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final String realmGet$openedPosition() {
        this.b.e.b();
        return this.b.c.H0(this.a.i);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final Date realmGet$openedTime() {
        this.b.e.b();
        if (this.b.c.V(this.a.g)) {
            return null;
        }
        return this.b.c.R(this.a.g);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final String realmGet$readTimeSec() {
        this.b.e.b();
        return this.b.c.H0(this.a.k);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final String realmGet$sign() {
        this.b.e.b();
        return this.b.c.H0(this.a.m);
    }

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$accountId(int i) {
        vl2<up2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.e, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.e, qz2Var.a(), i);
        }
    }

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$bookId(int i) {
        vl2<up2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.f, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.f, qz2Var.a(), i);
        }
    }

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$closedPosition(String str) {
        vl2<up2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.j);
                return;
            } else {
                this.b.c.b(this.a.j, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.j, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.j, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$closedTime(Date date) {
        vl2<up2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (date == null) {
                this.b.c.o0(this.a.h);
                return;
            } else {
                this.b.c.L0(this.a.h, date);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (date == null) {
                qz2Var.d().A(this.a.h, qz2Var.a());
            } else {
                qz2Var.d().x(this.a.h, qz2Var.a(), date);
            }
        }
    }

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$fileType(int i) {
        vl2<up2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.l, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.l, qz2Var.a(), i);
        }
    }

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$id(int i) {
        vl2<up2> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$localId(String str) {
        vl2<up2> vl2Var = this.b;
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

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$openedPosition(String str) {
        vl2<up2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.i);
                return;
            } else {
                this.b.c.b(this.a.i, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.i, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.i, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$openedTime(Date date) {
        vl2<up2> vl2Var = this.b;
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

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$readTimeSec(String str) {
        vl2<up2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.k);
                return;
            } else {
                this.b.c.b(this.a.k, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.k, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.k, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.up2, defpackage.vp2
    public final void realmSet$sign(String str) {
        vl2<up2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.m);
                return;
            } else {
                this.b.c.b(this.a.m, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.m, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.m, qz2Var.a(), str);
            }
        }
    }

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("ReadingEvent = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{localId:");
        i0.d(sbB, realmGet$localId() != null ? realmGet$localId() : "null", "}", ",", "{accountId:");
        sbB.append(realmGet$accountId());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{bookId:");
        sbB.append(realmGet$bookId());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{openedTime:");
        sbB.append(realmGet$openedTime() != null ? realmGet$openedTime() : "null");
        sbB.append("}");
        sbB.append(",");
        sbB.append("{closedTime:");
        sbB.append(realmGet$closedTime() != null ? realmGet$closedTime() : "null");
        sbB.append("}");
        sbB.append(",");
        sbB.append("{openedPosition:");
        i0.d(sbB, realmGet$openedPosition() != null ? realmGet$openedPosition() : "null", "}", ",", "{closedPosition:");
        i0.d(sbB, realmGet$closedPosition() != null ? realmGet$closedPosition() : "null", "}", ",", "{readTimeSec:");
        i0.d(sbB, realmGet$readTimeSec() != null ? realmGet$readTimeSec() : "null", "}", ",", "{fileType:");
        sbB.append(realmGet$fileType());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{sign:");
        return th.g(sbB, realmGet$sign() != null ? realmGet$sign() : "null", "}", "]");
    }
}
