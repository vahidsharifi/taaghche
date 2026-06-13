package io.realm;

import defpackage.d92;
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
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends d92 implements nr2 {
    public static final OsObjectSchemaInfo c;
    public static final List<String> d;
    public a a;
    public vl2<d92> b;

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

        public a(OsSchemaInfo osSchemaInfo) {
            super(10);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a(d92.CLASS_NAME);
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a("creationDate", osObjectSchemaInfoA);
            this.e = a(d92.COL_SEEN, osObjectSchemaInfoA);
            this.f = a("title", osObjectSchemaInfoA);
            this.g = a("description", osObjectSchemaInfoA);
            this.h = a(d92.COL_IMAGE_TYPE, osObjectSchemaInfoA);
            this.i = a("image", osObjectSchemaInfoA);
            this.j = a("msg", osObjectSchemaInfoA);
            this.k = a("url", osObjectSchemaInfoA);
            this.l = a(d92.COL_USER_ID, osObjectSchemaInfoA);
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
        }
    }

    static {
        OsObjectSchemaInfo.a aVar = new OsObjectSchemaInfo.a(d92.CLASS_NAME, 10);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        aVar.b("id", realmFieldType, true, true, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        aVar.b("creationDate", realmFieldType2, false, false, false);
        aVar.b(d92.COL_SEEN, RealmFieldType.BOOLEAN, false, false, true);
        aVar.b("title", realmFieldType2, false, false, false);
        aVar.b("description", realmFieldType2, false, false, false);
        aVar.b(d92.COL_IMAGE_TYPE, realmFieldType, false, false, true);
        aVar.b("image", realmFieldType2, false, false, false);
        aVar.b("msg", realmFieldType2, false, false, false);
        aVar.b("url", realmFieldType2, false, false, false);
        aVar.b(d92.COL_USER_ID, realmFieldType, false, false, true);
        c = aVar.c();
        ArrayList arrayList = new ArrayList(10);
        arrayList.add("id");
        arrayList.add("creationDate");
        arrayList.add(d92.COL_SEEN);
        arrayList.add("title");
        arrayList.add("description");
        arrayList.add(d92.COL_IMAGE_TYPE);
        arrayList.add("image");
        arrayList.add("msg");
        arrayList.add("url");
        arrayList.add(d92.COL_USER_ID);
        d = Collections.unmodifiableList(arrayList);
    }

    public i() {
        this.b.c();
    }

    @Override // defpackage.nr2
    public final void a() {
        if (this.b != null) {
            return;
        }
        a.c cVar = io.realm.a.i.get();
        this.a = (a) cVar.c;
        vl2<d92> vl2Var = new vl2<>(this);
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
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        String str = this.b.e.b.c;
        String str2 = iVar.b.e.b.c;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String strM = this.b.c.d().m();
        String strM2 = iVar.b.c.d().m();
        if (strM == null ? strM2 == null : strM.equals(strM2)) {
            return this.b.c.a() == iVar.b.c.a();
        }
        return false;
    }

    public final int hashCode() {
        vl2<d92> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.d92, defpackage.e92
    public final String realmGet$creationDate() {
        this.b.e.b();
        return this.b.c.H0(this.a.d);
    }

    @Override // defpackage.d92, defpackage.e92
    public final String realmGet$description() {
        this.b.e.b();
        return this.b.c.H0(this.a.g);
    }

    @Override // defpackage.d92, defpackage.e92
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.d92, defpackage.e92
    public final String realmGet$image() {
        this.b.e.b();
        return this.b.c.H0(this.a.i);
    }

    @Override // defpackage.d92, defpackage.e92
    public final int realmGet$imageType() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.h);
    }

    @Override // defpackage.d92, defpackage.e92
    public final String realmGet$msg() {
        this.b.e.b();
        return this.b.c.H0(this.a.j);
    }

    @Override // defpackage.d92, defpackage.e92
    public final boolean realmGet$seen() {
        this.b.e.b();
        return this.b.c.i(this.a.e);
    }

    @Override // defpackage.d92, defpackage.e92
    public final String realmGet$title() {
        this.b.e.b();
        return this.b.c.H0(this.a.f);
    }

    @Override // defpackage.d92, defpackage.e92
    public final String realmGet$url() {
        this.b.e.b();
        return this.b.c.H0(this.a.k);
    }

    @Override // defpackage.d92, defpackage.e92
    public final int realmGet$userId() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.l);
    }

    @Override // defpackage.d92, defpackage.e92
    public final void realmSet$creationDate(String str) {
        vl2<d92> vl2Var = this.b;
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

    @Override // defpackage.d92, defpackage.e92
    public final void realmSet$description(String str) {
        vl2<d92> vl2Var = this.b;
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

    @Override // defpackage.d92, defpackage.e92
    public final void realmSet$id(int i) {
        vl2<d92> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // defpackage.d92, defpackage.e92
    public final void realmSet$image(String str) {
        vl2<d92> vl2Var = this.b;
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

    @Override // defpackage.d92, defpackage.e92
    public final void realmSet$imageType(int i) {
        vl2<d92> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.h, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.h, qz2Var.a(), i);
        }
    }

    @Override // defpackage.d92, defpackage.e92
    public final void realmSet$msg(String str) {
        vl2<d92> vl2Var = this.b;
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

    @Override // defpackage.d92, defpackage.e92
    public final void realmSet$seen(boolean z) {
        vl2<d92> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.e, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.e, qz2Var.a(), z);
        }
    }

    @Override // defpackage.d92, defpackage.e92
    public final void realmSet$title(String str) {
        vl2<d92> vl2Var = this.b;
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

    @Override // defpackage.d92, defpackage.e92
    public final void realmSet$url(String str) {
        vl2<d92> vl2Var = this.b;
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

    @Override // defpackage.d92, defpackage.e92
    public final void realmSet$userId(int i) {
        vl2<d92> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.l, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.l, qz2Var.a(), i);
        }
    }

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("NewNotificationWrapper = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{creationDate:");
        i0.d(sbB, realmGet$creationDate() != null ? realmGet$creationDate() : "null", "}", ",", "{seen:");
        sbB.append(realmGet$seen());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{title:");
        i0.d(sbB, realmGet$title() != null ? realmGet$title() : "null", "}", ",", "{description:");
        i0.d(sbB, realmGet$description() != null ? realmGet$description() : "null", "}", ",", "{imageType:");
        sbB.append(realmGet$imageType());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{image:");
        i0.d(sbB, realmGet$image() != null ? realmGet$image() : "null", "}", ",", "{msg:");
        i0.d(sbB, realmGet$msg() != null ? realmGet$msg() : "null", "}", ",", "{url:");
        i0.d(sbB, realmGet$url() != null ? realmGet$url() : "null", "}", ",", "{userId:");
        sbB.append(realmGet$userId());
        sbB.append("}");
        sbB.append("]");
        return sbB.toString();
    }
}
