package defpackage;

import io.realm.a;
import io.realm.internal.OsList;
import io.realm.internal.OsObjectStore;
import io.realm.internal.SharedRealm;
import io.realm.internal.Util;
import io.realm.l;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class hr2<T> extends pz1<T> {
    public final String d;

    public hr2(a aVar, OsList osList, Class<T> cls, String str) {
        super(aVar, osList, cls);
        this.d = str;
    }

    @Override // defpackage.pz1
    public final void a(Object obj) {
        this.b.h(((nr2) h((gr2) obj)).b().c.a());
    }

    @Override // defpackage.pz1
    public final void b(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("RealmList does not accept null values.");
        }
        if (!(obj instanceof gr2)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.lang.String", obj.getClass().getName()));
        }
    }

    @Override // defpackage.pz1
    public final T c(int i) {
        return (T) this.a.E(this.c, this.d, this.b.l(i));
    }

    @Override // defpackage.pz1
    public final void d(int i) {
        throw new RuntimeException("Should not reach here.");
    }

    @Override // defpackage.pz1
    public final void e(int i, Object obj) {
        long jK = this.b.K();
        int i2 = jK < 2147483647L ? (int) jK : Integer.MAX_VALUE;
        if (i >= 0 && i2 >= i) {
            this.b.u(i, ((nr2) h((gr2) obj)).b().c.a());
        } else {
            StringBuilder sbE = wc0.e("Invalid index ", i, ", size is ");
            sbE.append(this.b.K());
            throw new IndexOutOfBoundsException(sbE.toString());
        }
    }

    @Override // defpackage.pz1
    public final void f(int i) {
        throw new RuntimeException("Should not reach here.");
    }

    @Override // defpackage.pz1
    public final void g(int i, Object obj) {
        this.b.I(i, ((nr2) h((gr2) obj)).b().c.a());
    }

    public final <E extends gr2> E h(E e) {
        if (e instanceof nr2) {
            nr2 nr2Var = (nr2) e;
            if (nr2Var instanceof yo0) {
                String str = this.d;
                a aVar = nr2Var.b().e;
                a aVar2 = this.a;
                if (aVar != aVar2) {
                    if (aVar2.a == nr2Var.b().e.a) {
                        throw new IllegalArgumentException("Cannot copy DynamicRealmObject between Realm instances.");
                    }
                    throw new IllegalStateException("Cannot copy an object to a Realm instance created in another thread.");
                }
                yo0 yo0Var = (yo0) e;
                yo0Var.a.e.b();
                String strG = yo0Var.a.c.d().g();
                if (str.equals(strG)) {
                    return e;
                }
                throw new IllegalArgumentException(String.format(Locale.US, "The object has a different type from list's. Type of the list is '%s', type of object is '%s'.", str, strG));
            }
            if (nr2Var.b().c != null && nr2Var.b().e.b.c.equals(this.a.b.c)) {
                if (this.a == nr2Var.b().e) {
                    return e;
                }
                throw new IllegalArgumentException("Cannot copy an object from another Realm instance.");
            }
        }
        l lVar = (l) this.a;
        SharedRealm sharedRealm = lVar.d;
        ur2 ur2Var = lVar.b.j;
        Class<?> cls = e.getClass();
        ur2Var.getClass();
        if (OsObjectStore.c(sharedRealm, ur2Var.i(Util.a(cls))) == null) {
            return (E) lVar.c0(e);
        }
        Class<?> cls2 = e.getClass();
        ur2 ur2Var2 = lVar.b.j;
        ur2Var2.getClass();
        if (lVar.d.getSchemaInfo().a(ur2Var2.i(Util.a(cls2))).b() != null) {
            return (E) lVar.b0(e, new HashMap());
        }
        StringBuilder sbA = p12.a("A RealmObject with no @PrimaryKey cannot be updated: ");
        sbA.append(cls2.toString());
        throw new IllegalArgumentException(sbA.toString());
    }
}
