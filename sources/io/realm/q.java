package io.realm;

import defpackage.bx3;
import defpackage.lr2;
import defpackage.nr2;
import defpackage.r50;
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
public final class q extends bx3 implements nr2 {
    public static final OsObjectSchemaInfo c;
    public static final List<String> d;
    public a a;
    public vl2<bx3> b;

    public static final class a extends r50 {
        public long c;

        public a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.c = a("bookId", osSchemaInfo.a(bx3.WISHLIST_CLASS));
        }

        @Override // defpackage.r50
        public final void b(r50 r50Var, r50 r50Var2) {
            ((a) r50Var2).c = ((a) r50Var).c;
        }
    }

    static {
        long[] jArr = {Property.nativeCreatePersistedProperty("bookId", Property.a(RealmFieldType.INTEGER, true), true, true)};
        OsObjectSchemaInfo osObjectSchemaInfo = new OsObjectSchemaInfo(bx3.WISHLIST_CLASS);
        OsObjectSchemaInfo.nativeAddProperties(osObjectSchemaInfo.a, jArr, new long[0]);
        c = osObjectSchemaInfo;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add("bookId");
        d = Collections.unmodifiableList(arrayList);
    }

    public q() {
        this.b.c();
    }

    @Override // defpackage.nr2
    public final void a() {
        if (this.b != null) {
            return;
        }
        a.c cVar = io.realm.a.i.get();
        this.a = (a) cVar.c;
        vl2<bx3> vl2Var = new vl2<>(this);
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
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        String str = this.b.e.b.c;
        String str2 = qVar.b.e.b.c;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String strM = this.b.c.d().m();
        String strM2 = qVar.b.c.d().m();
        if (strM == null ? strM2 == null : strM.equals(strM2)) {
            return this.b.c.a() == qVar.b.c.a();
        }
        return false;
    }

    public final int hashCode() {
        vl2<bx3> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.bx3, defpackage.dx3
    public final int realmGet$bookId() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.bx3, defpackage.dx3
    public final void realmSet$bookId(int i) {
        vl2<bx3> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'bookId' cannot be changed after object was created.");
    }

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("Wishlist = proxy[", "{bookId:");
        sbB.append(realmGet$bookId());
        sbB.append("}");
        sbB.append("]");
        return sbB.toString();
    }
}
