package io.realm;

import defpackage.gr2;
import defpackage.jp;
import defpackage.lr2;
import defpackage.nr2;
import defpackage.qz2;
import defpackage.r50;
import defpackage.th;
import defpackage.u23;
import defpackage.ui1;
import defpackage.vl2;
import io.realm.a;
import io.realm.exceptions.RealmException;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Property;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends u23 implements nr2 {
    public static final OsObjectSchemaInfo c;
    public static final List<String> d;
    public a a;
    public vl2<u23> b;

    public static final class a extends r50 {
        public long c;
        public long d;
        public long e;

        public a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a(u23.SEARCH_BOOK_HISTORY_CLASS);
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a("bookId", osObjectSchemaInfoA);
            this.e = a("book", osObjectSchemaInfoA);
        }

        @Override // defpackage.r50
        public final void b(r50 r50Var, r50 r50Var2) {
            a aVar = (a) r50Var;
            a aVar2 = (a) r50Var2;
            aVar2.c = aVar.c;
            aVar2.d = aVar.d;
            aVar2.e = aVar.e;
        }
    }

    static {
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        long[] jArr = {Property.nativeCreatePersistedProperty("id", Property.a(realmFieldType, true), true, true), Property.nativeCreatePersistedProperty("bookId", Property.a(realmFieldType, true), false, false), Property.nativeCreatePersistedLinkProperty("book", Property.a(RealmFieldType.OBJECT, false), jp.BOOK_WRAPPER_CLASS)};
        OsObjectSchemaInfo osObjectSchemaInfo = new OsObjectSchemaInfo(u23.SEARCH_BOOK_HISTORY_CLASS);
        OsObjectSchemaInfo.nativeAddProperties(osObjectSchemaInfo.a, jArr, new long[0]);
        c = osObjectSchemaInfo;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add("id");
        arrayList.add("bookId");
        arrayList.add("book");
        d = Collections.unmodifiableList(arrayList);
    }

    public o() {
        this.b.c();
    }

    @Override // defpackage.nr2
    public final void a() {
        if (this.b != null) {
            return;
        }
        a.c cVar = io.realm.a.i.get();
        this.a = (a) cVar.c;
        vl2<u23> vl2Var = new vl2<>(this);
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
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        String str = this.b.e.b.c;
        String str2 = oVar.b.e.b.c;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String strM = this.b.c.d().m();
        String strM2 = oVar.b.c.d().m();
        if (strM == null ? strM2 == null : strM.equals(strM2)) {
            return this.b.c.a() == oVar.b.c.a();
        }
        return false;
    }

    public final int hashCode() {
        vl2<u23> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.u23, defpackage.w23
    public final jp realmGet$book() {
        this.b.e.b();
        if (this.b.c.n0(this.a.e)) {
            return null;
        }
        vl2<u23> vl2Var = this.b;
        return (jp) vl2Var.e.y(jp.class, vl2Var.c.E0(this.a.e), Collections.emptyList());
    }

    @Override // defpackage.u23, defpackage.w23
    public final int realmGet$bookId() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.d);
    }

    @Override // defpackage.u23, defpackage.w23
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u23, defpackage.w23
    public final void realmSet$book(jp jpVar) {
        vl2<u23> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (jpVar == 0) {
                this.b.c.a0(this.a.e);
                return;
            } else {
                this.b.a(jpVar);
                this.b.c.l(this.a.e, ((nr2) jpVar).b().c.a());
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
            vl2<u23> vl2Var2 = this.b;
            qz2 qz2Var = vl2Var2.c;
            if (gr2Var == null) {
                qz2Var.a0(this.a.e);
            } else {
                vl2Var2.a(gr2Var);
                qz2Var.d().y(this.a.e, qz2Var.a(), ((nr2) gr2Var).b().c.a());
            }
        }
    }

    @Override // defpackage.u23, defpackage.w23
    public final void realmSet$bookId(int i) {
        vl2<u23> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.d, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.d, qz2Var.a(), i);
        }
    }

    @Override // defpackage.u23, defpackage.w23
    public final void realmSet$id(int i) {
        vl2<u23> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("SearchBookHistory = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{bookId:");
        sbB.append(realmGet$bookId());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{book:");
        return th.g(sbB, realmGet$book() != null ? jp.BOOK_WRAPPER_CLASS : "null", "}", "]");
    }
}
