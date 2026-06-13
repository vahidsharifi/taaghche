package io.realm;

import defpackage.fr2;
import defpackage.i0;
import defpackage.lr2;
import defpackage.nr2;
import defpackage.qz2;
import defpackage.r50;
import defpackage.ui1;
import defpackage.uu2;
import defpackage.vl2;
import io.realm.a;
import io.realm.exceptions.RealmException;
import io.realm.internal.OsList;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Property;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends uu2 implements nr2 {
    public static final OsObjectSchemaInfo d;
    public static final List<String> e;
    public a a;
    public vl2<uu2> b;
    public fr2<Integer> c;

    public static final class a extends r50 {
        public long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;

        public a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a(uu2.REMINDER_WRAPPER_CLASS);
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a("title", osObjectSchemaInfoA);
            this.e = a(uu2.COL_HOUR, osObjectSchemaInfoA);
            this.f = a(uu2.COL_MINUTE, osObjectSchemaInfoA);
            this.g = a(uu2.COL_REPEATING_DAYS, osObjectSchemaInfoA);
            this.h = a(uu2.COL_HAS_REPEATING, osObjectSchemaInfoA);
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
        OsObjectSchemaInfo.a aVar = new OsObjectSchemaInfo.a(uu2.REMINDER_WRAPPER_CLASS, 6);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        aVar.b("id", realmFieldType, true, true, true);
        aVar.b("title", RealmFieldType.STRING, false, false, false);
        aVar.b(uu2.COL_HOUR, realmFieldType, false, false, true);
        aVar.b(uu2.COL_MINUTE, realmFieldType, false, false, true);
        long jNativeCreatePersistedProperty = Property.nativeCreatePersistedProperty(uu2.COL_REPEATING_DAYS, Property.a(RealmFieldType.INTEGER_LIST, true), false, false);
        long[] jArr = aVar.b;
        int i = aVar.c;
        jArr[i] = jNativeCreatePersistedProperty;
        aVar.c = i + 1;
        aVar.b(uu2.COL_HAS_REPEATING, RealmFieldType.BOOLEAN, false, false, true);
        d = aVar.c();
        ArrayList arrayList = new ArrayList(6);
        arrayList.add("id");
        arrayList.add("title");
        arrayList.add(uu2.COL_HOUR);
        arrayList.add(uu2.COL_MINUTE);
        arrayList.add(uu2.COL_REPEATING_DAYS);
        arrayList.add(uu2.COL_HAS_REPEATING);
        e = Collections.unmodifiableList(arrayList);
    }

    public n() {
        this.b.c();
    }

    @Override // defpackage.nr2
    public final void a() {
        if (this.b != null) {
            return;
        }
        a.c cVar = io.realm.a.i.get();
        this.a = (a) cVar.c;
        vl2<uu2> vl2Var = new vl2<>(this);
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
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        String str = this.b.e.b.c;
        String str2 = nVar.b.e.b.c;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String strM = this.b.c.d().m();
        String strM2 = nVar.b.c.d().m();
        if (strM == null ? strM2 == null : strM.equals(strM2)) {
            return this.b.c.a() == nVar.b.c.a();
        }
        return false;
    }

    public final int hashCode() {
        vl2<uu2> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final boolean realmGet$hasRepeating() {
        this.b.e.b();
        return this.b.c.i(this.a.h);
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final int realmGet$hour() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.e);
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final int realmGet$minute() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.f);
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final fr2<Integer> realmGet$repeatingDays() {
        this.b.e.b();
        fr2<Integer> fr2Var = this.c;
        if (fr2Var != null) {
            return fr2Var;
        }
        fr2<Integer> fr2Var2 = new fr2<>((Class<Integer>) Integer.class, this.b.c.J0(this.a.g, RealmFieldType.INTEGER_LIST), this.b.e);
        this.c = fr2Var2;
        return fr2Var2;
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final String realmGet$title() {
        this.b.e.b();
        return this.b.c.H0(this.a.d);
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final void realmSet$hasRepeating(boolean z) {
        vl2<uu2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.h, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.h, qz2Var.a(), z);
        }
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final void realmSet$hour(int i) {
        vl2<uu2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.e, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.e, qz2Var.a(), i);
        }
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final void realmSet$id(int i) {
        vl2<uu2> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final void realmSet$minute(int i) {
        vl2<uu2> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.f, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.f, qz2Var.a(), i);
        }
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final void realmSet$repeatingDays(fr2<Integer> fr2Var) {
        vl2<uu2> vl2Var = this.b;
        if (!vl2Var.b || (vl2Var.f && !vl2Var.g.contains(uu2.COL_REPEATING_DAYS))) {
            this.b.e.b();
            OsList osListJ0 = this.b.c.J0(this.a.g, RealmFieldType.INTEGER_LIST);
            osListJ0.A();
            if (fr2Var == null) {
                return;
            }
            for (Integer num : fr2Var) {
                if (num == null) {
                    throw new IllegalArgumentException("Storing 'null' into repeatingDays' is not allowed by the schema.");
                }
                osListJ0.f(num.longValue());
            }
        }
    }

    @Override // defpackage.uu2, defpackage.vu2
    public final void realmSet$title(String str) {
        vl2<uu2> vl2Var = this.b;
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
        StringBuilder sbB = ui1.b("ReminderWrapper = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{title:");
        i0.d(sbB, realmGet$title() != null ? realmGet$title() : "null", "}", ",", "{hour:");
        sbB.append(realmGet$hour());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{minute:");
        sbB.append(realmGet$minute());
        i0.d(sbB, "}", ",", "{repeatingDays:", "RealmList<Integer>[");
        sbB.append(realmGet$repeatingDays().size());
        sbB.append("]");
        sbB.append("}");
        sbB.append(",");
        sbB.append("{hasRepeating:");
        sbB.append(realmGet$hasRepeating());
        sbB.append("}");
        sbB.append("]");
        return sbB.toString();
    }
}
