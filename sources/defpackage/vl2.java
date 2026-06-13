package defpackage;

import defpackage.gr2;
import io.realm.internal.OsObject;
import io.realm.internal.SharedRealm;
import io.realm.internal.UncheckedRow;
import io.realm.internal.c;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vl2<E extends gr2> {
    public static a i = new a();
    public E a;
    public qz2 c;
    public OsObject d;
    public io.realm.a e;
    public boolean f;
    public List<String> g;
    public boolean b = true;
    public c<OsObject.b> h = new c<>();

    public static class a implements c.a<OsObject.b> {
        @Override // io.realm.internal.c.a
        public final void a(c.b bVar, Object obj) {
            ((mr2) ((OsObject.b) bVar).b).a((gr2) obj, null);
        }
    }

    public static class b<T extends gr2> implements mr2<T> {
        public final br2<T> a;

        public b(br2<T> br2Var) {
            if (br2Var == null) {
                throw new IllegalArgumentException("Listener should not be null");
            }
            this.a = br2Var;
        }

        @Override // defpackage.mr2
        public final void a(T t, sa2 sa2Var) {
            this.a.a(t);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof b) && this.a == ((b) obj).a;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }
    }

    public vl2(E e) {
        this.a = e;
    }

    public final void a(gr2 gr2Var) {
        if (!lr2.isValid(gr2Var) || !lr2.isManaged(gr2Var)) {
            throw new IllegalArgumentException("'value' is not a valid managed object.");
        }
        if (((nr2) gr2Var).b().e != this.e) {
            throw new IllegalArgumentException("'value' belongs to a different Realm.");
        }
    }

    public final void b() {
        SharedRealm sharedRealm = this.e.d;
        if (sharedRealm == null || sharedRealm.isClosed() || !this.c.I() || this.d != null) {
            return;
        }
        OsObject osObject = new OsObject(this.e.d, (UncheckedRow) this.c);
        this.d = osObject;
        osObject.setObserverPairs(this.h);
        this.h = null;
    }

    public final void c() {
        this.b = false;
        this.g = null;
    }
}
