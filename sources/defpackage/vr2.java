package defpackage;

import io.realm.RealmFieldType;
import io.realm.internal.OsResults;
import io.realm.internal.SortDescriptor;
import io.realm.internal.Table;
import io.realm.internal.TableQuery;
import io.realm.l;
import java.util.Collections;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class vr2<E> {
    public final Table a;
    public final io.realm.a b;
    public final TableQuery c;
    public final or2 d;
    public Class<E> e;
    public String f;
    public final boolean g;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RealmFieldType.values().length];
            a = iArr;
            try {
                iArr[RealmFieldType.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RealmFieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RealmFieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public vr2(l lVar, Class<E> cls) {
        this.b = lVar;
        this.e = cls;
        boolean z = !gr2.class.isAssignableFrom(cls);
        this.g = z;
        if (z) {
            this.d = null;
            this.a = null;
            this.c = null;
        } else {
            or2 or2VarD = lVar.j.d(cls);
            this.d = or2VarD;
            Table table = or2VarD.c;
            this.a = table;
            this.c = table.E();
        }
    }

    public final vr2<E> a() {
        this.b.b();
        this.c.k();
        return this;
    }

    public final vr2<E> b(String str, long j, long j2) {
        this.b.b();
        this.c.a(this.d.j(str, RealmFieldType.INTEGER).d(), j, j2);
        return this;
    }

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lvr2<TE;>; */
    public final vr2 c(String str, String str2, int i) {
        this.b.b();
        yx0 yx0VarJ = this.d.j(str, RealmFieldType.STRING);
        this.c.b(yx0VarJ.d(), yx0VarJ.e(), str2, i);
        return this;
    }

    public final long d() {
        this.b.b();
        return this.c.c();
    }

    public final wr2 e(TableQuery tableQuery, SortDescriptor sortDescriptor) {
        OsResults osResults = new OsResults(this.b.d, tableQuery, sortDescriptor);
        wr2 wr2Var = this.f != null ? new wr2(this.b, osResults, this.f) : new wr2(this.b, osResults, this.e);
        wr2Var.a.b();
        OsResults osResults2 = wr2Var.d;
        if (!osResults2.d) {
            osResults2.notifyChangeListeners(0L);
        }
        return wr2Var;
    }

    public final vr2<E> f() {
        this.b.b();
        this.c.d();
        return this;
    }

    public final vr2<E> g(String str, Boolean bool) {
        this.b.b();
        yx0 yx0VarJ = this.d.j(str, RealmFieldType.BOOLEAN);
        if (bool == null) {
            this.c.m(yx0VarJ.d(), yx0VarJ.e());
        } else {
            this.c.g(yx0VarJ.d(), yx0VarJ.e(), bool.booleanValue());
        }
        return this;
    }

    public final vr2<E> h(String str, Integer num) {
        this.b.b();
        k(str, num);
        return this;
    }

    public final vr2<E> i(String str, Long l) {
        this.b.b();
        yx0 yx0VarJ = this.d.j(str, RealmFieldType.INTEGER);
        if (l == null) {
            this.c.m(yx0VarJ.d(), yx0VarJ.e());
        } else {
            this.c.e(yx0VarJ.d(), yx0VarJ.e(), l.longValue());
        }
        return this;
    }

    public final vr2<E> j(String str, String str2) {
        this.b.b();
        l(str, str2);
        return this;
    }

    public final vr2<E> k(String str, Integer num) {
        yx0 yx0VarJ = this.d.j(str, RealmFieldType.INTEGER);
        if (num == null) {
            this.c.m(yx0VarJ.d(), yx0VarJ.e());
        } else {
            this.c.e(yx0VarJ.d(), yx0VarJ.e(), num.intValue());
        }
        return this;
    }

    public final vr2 l(String str, String str2) {
        yx0 yx0VarJ = this.d.j(str, RealmFieldType.STRING);
        this.c.f(yx0VarJ.d(), yx0VarJ.e(), str2);
        return this;
    }

    public final wr2<E> m() {
        this.b.b();
        return e(this.c, null);
    }

    public final wr2<E> n(String str, cd3 cd3Var) {
        this.b.b();
        return e(this.c, SortDescriptor.getInstanceForSort(new f23(this.b.I()), this.c.a, str, cd3Var));
    }

    public final wr2<E> o(String[] strArr, cd3[] cd3VarArr) {
        this.b.b();
        return e(this.c, SortDescriptor.getInstanceForSort(new f23(this.b.I()), this.c.a, strArr, cd3VarArr));
    }

    public final E p() {
        this.b.b();
        if (this.g) {
            return null;
        }
        long jH = this.c.h();
        if (jH < 0) {
            return null;
        }
        io.realm.a aVar = this.b;
        Class<E> cls = this.e;
        String str = this.f;
        qz2 qz2VarF = ck1.a;
        boolean z = str != null;
        Table tableG = z ? aVar.I().g(str) : aVar.I().f(cls);
        if (!z) {
            return (E) aVar.b.j.l(cls, aVar, jH != -1 ? tableG.o(jH) : qz2VarF, aVar.I().b(cls), Collections.emptyList());
        }
        if (jH != -1) {
            qz2VarF = tableG.f(jH);
        }
        return (E) new yo0(aVar, qz2VarF);
    }

    public final vr2<E> q(String str, long j) {
        this.b.b();
        yx0 yx0VarJ = this.d.j(str, RealmFieldType.INTEGER);
        this.c.i(yx0VarJ.d(), yx0VarJ.e(), j);
        return this;
    }

    public final vr2<E> r(String str, int i) {
        this.b.b();
        yx0 yx0VarJ = this.d.j(str, RealmFieldType.INTEGER);
        this.c.j(yx0VarJ.d(), yx0VarJ.e(), i);
        return this;
    }

    public final vr2<E> s(String str, Integer[] numArr) {
        this.b.b();
        if (numArr.length == 0) {
            throw new IllegalArgumentException("Non-empty 'values' must be provided.");
        }
        this.c.k();
        k(str, numArr[0]);
        for (int i = 1; i < numArr.length; i++) {
            this.c.w();
            k(str, numArr[i]);
        }
        this.c.d();
        return this;
    }

    public final vr2 t(String str) {
        this.b.b();
        yx0 yx0VarJ = this.d.j("creationDate", RealmFieldType.STRING);
        this.c.n(yx0VarJ.d(), yx0VarJ.e(), str);
        return this;
    }

    public final Number u() {
        this.b.b();
        long jG = this.d.g();
        int i = a.a[this.a.k(jG).ordinal()];
        if (i == 1) {
            return this.c.q(jG);
        }
        if (i == 2) {
            return this.c.p(jG);
        }
        if (i == 3) {
            return this.c.o(jG);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Field '%s': type mismatch - %s expected.", "id", "int, float or double"));
    }

    public final Number v() {
        this.b.b();
        long jG = this.d.g();
        int i = a.a[this.a.k(jG).ordinal()];
        if (i == 1) {
            return this.c.t(jG);
        }
        if (i == 2) {
            return this.c.s(jG);
        }
        if (i == 3) {
            return this.c.r(jG);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Field '%s': type mismatch - %s expected.", "id", "int, float or double"));
    }

    public final vr2<E> w() {
        this.b.b();
        this.c.u();
        return this;
    }

    public final vr2<E> x(String str, Integer num) {
        this.b.b();
        yx0 yx0VarJ = this.d.j(str, RealmFieldType.INTEGER);
        if (num == null) {
            this.c.l(yx0VarJ.d(), yx0VarJ.e());
        } else {
            this.c.v(yx0VarJ.d(), yx0VarJ.e(), num.intValue());
        }
        return this;
    }

    public final vr2<E> y() {
        this.b.b();
        this.c.w();
        return this;
    }

    public vr2(io.realm.a aVar, String str) {
        this.b = aVar;
        this.f = str;
        this.g = false;
        or2 or2VarE = aVar.I().e(str);
        this.d = or2VarE;
        Table table = or2VarE.c;
        this.a = table;
        this.c = table.E();
    }
}
