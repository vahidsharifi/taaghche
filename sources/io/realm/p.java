package io.realm;

import defpackage.h43;
import defpackage.i0;
import defpackage.lr2;
import defpackage.nr2;
import defpackage.qz2;
import defpackage.r50;
import defpackage.th;
import defpackage.ui1;
import defpackage.vl2;
import io.realm.a;
import io.realm.exceptions.RealmException;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends h43 implements nr2 {
    public static final OsObjectSchemaInfo c;
    public static final List<String> d;
    public a a;
    public vl2<h43> b;

    public static final class a extends r50 {
        public long c;
        public long d;
        public long e;
        public long f;

        public a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a(h43.SEARCH_INPUT_HISTORY_CLASS);
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a(h43.COL_SEARCH_ID, osObjectSchemaInfoA);
            this.e = a(h43.COL_SEARCH_TYPE, osObjectSchemaInfoA);
            this.f = a(h43.COL_SEARCH_VALUE, osObjectSchemaInfoA);
        }

        @Override // defpackage.r50
        public final void b(r50 r50Var, r50 r50Var2) {
            a aVar = (a) r50Var;
            a aVar2 = (a) r50Var2;
            aVar2.c = aVar.c;
            aVar2.d = aVar.d;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    static {
        OsObjectSchemaInfo.a aVar = new OsObjectSchemaInfo.a(h43.SEARCH_INPUT_HISTORY_CLASS, 4);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        aVar.b("id", realmFieldType, true, true, true);
        aVar.b(h43.COL_SEARCH_ID, realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        aVar.b(h43.COL_SEARCH_TYPE, realmFieldType2, false, false, false);
        aVar.b(h43.COL_SEARCH_VALUE, realmFieldType2, false, false, false);
        c = aVar.c();
        ArrayList arrayList = new ArrayList(4);
        arrayList.add("id");
        arrayList.add(h43.COL_SEARCH_ID);
        arrayList.add(h43.COL_SEARCH_TYPE);
        arrayList.add(h43.COL_SEARCH_VALUE);
        d = Collections.unmodifiableList(arrayList);
    }

    public p() {
        this.b.c();
    }

    @Override // defpackage.nr2
    public final void a() {
        if (this.b != null) {
            return;
        }
        a.c cVar = io.realm.a.i.get();
        this.a = (a) cVar.c;
        vl2<h43> vl2Var = new vl2<>(this);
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
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        String str = this.b.e.b.c;
        String str2 = pVar.b.e.b.c;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String strM = this.b.c.d().m();
        String strM2 = pVar.b.c.d().m();
        if (strM == null ? strM2 == null : strM.equals(strM2)) {
            return this.b.c.a() == pVar.b.c.a();
        }
        return false;
    }

    public final int hashCode() {
        vl2<h43> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.h43, defpackage.l43
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.h43, defpackage.l43
    public final int realmGet$searchId() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.d);
    }

    @Override // defpackage.h43, defpackage.l43
    public final String realmGet$searchType() {
        this.b.e.b();
        return this.b.c.H0(this.a.e);
    }

    @Override // defpackage.h43, defpackage.l43
    public final String realmGet$searchValue() {
        this.b.e.b();
        return this.b.c.H0(this.a.f);
    }

    @Override // defpackage.h43, defpackage.l43
    public final void realmSet$id(int i) {
        vl2<h43> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // defpackage.h43, defpackage.l43
    public final void realmSet$searchId(int i) {
        vl2<h43> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.d, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.d, qz2Var.a(), i);
        }
    }

    @Override // defpackage.h43, defpackage.l43
    public final void realmSet$searchType(String str) {
        vl2<h43> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.e);
                return;
            } else {
                this.b.c.b(this.a.e, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.e, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.e, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.h43, defpackage.l43
    public final void realmSet$searchValue(String str) {
        vl2<h43> vl2Var = this.b;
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

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("SearchInputHistory = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{searchId:");
        sbB.append(realmGet$searchId());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{searchType:");
        i0.d(sbB, realmGet$searchType() != null ? realmGet$searchType() : "null", "}", ",", "{searchValue:");
        return th.g(sbB, realmGet$searchValue() != null ? realmGet$searchValue() : "null", "}", "]");
    }
}
