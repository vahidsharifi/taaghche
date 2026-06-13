package defpackage;

import defpackage.vl2;
import io.realm.a;
import io.realm.internal.OsObject;
import io.realm.internal.UncheckedRow;
import io.realm.internal.c;
import io.realm.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class lr2 implements gr2 {
    public static final String MSG_DELETED_OBJECT = "the object is already deleted.";
    public static final String MSG_DYNAMIC_OBJECT = "the object is an instance of DynamicRealmObject. Use DynamicRealmObject.getDynamicRealm() instead.";
    public static final String MSG_NULL_OBJECT = "'model' is null.";

    public final <E extends gr2> void addChangeListener(mr2<E> mr2Var) {
        addChangeListener(this, (mr2<lr2>) mr2Var);
    }

    public final <E extends lr2> xa2<ra2<E>> asChangesetObservable() {
        return asChangesetObservable(this);
    }

    public final <E extends lr2> a11<E> asFlowable() {
        return asFlowable(this);
    }

    public final void deleteFromRealm() {
        deleteFromRealm(this);
    }

    public l getRealm() {
        return getRealm(this);
    }

    public final boolean isLoaded() {
        return isLoaded(this);
    }

    public boolean isManaged() {
        return isManaged(this);
    }

    public final boolean isValid() {
        return isValid(this);
    }

    public final boolean load() {
        return load(this);
    }

    public final void removeAllChangeListeners() {
        removeAllChangeListeners(this);
    }

    public final void removeChangeListener(mr2 mr2Var) {
        removeChangeListener(this, mr2Var);
    }

    public static <E extends gr2> xa2<ra2<E>> asChangesetObservable(E e) {
        if (!(e instanceof nr2)) {
            throw new IllegalArgumentException("Cannot create Observables from unmanaged RealmObjects");
        }
        a aVar = ((nr2) e).b().e;
        if (aVar instanceof l) {
            tr2 tr2Var = (tr2) aVar.b.c();
            tr2Var.getClass();
            return xa2.c(new qr2(tr2Var, ((l) aVar).b, e));
        }
        if (!(aVar instanceof xo0)) {
            throw new UnsupportedOperationException(aVar.getClass() + " does not support RxJava. See https://realm.io/docs/java/latest/#rxjava for more details.");
        }
        xo0 xo0Var = (xo0) aVar;
        tr2 tr2Var2 = (tr2) aVar.b.c();
        tr2Var2.getClass();
        return xa2.c(new sr2(tr2Var2, xo0Var.b, (yo0) e));
    }

    public static <E extends gr2> a11<E> asFlowable(E e) {
        if (!(e instanceof nr2)) {
            throw new IllegalArgumentException("Cannot create Observables from unmanaged RealmObjects");
        }
        a aVar = ((nr2) e).b().e;
        if (aVar instanceof l) {
            tr2 tr2Var = (tr2) aVar.b.c();
            tr2Var.getClass();
            pr2 pr2Var = new pr2(tr2Var, ((l) aVar).b, e);
            int i = a11.a;
            return new b11(pr2Var);
        }
        if (!(aVar instanceof xo0)) {
            throw new UnsupportedOperationException(aVar.getClass() + " does not support RxJava. See https://realm.io/docs/java/latest/#rxjava for more details.");
        }
        xo0 xo0Var = (xo0) aVar;
        tr2 tr2Var2 = (tr2) aVar.b.c();
        tr2Var2.getClass();
        rr2 rr2Var = new rr2(tr2Var2, xo0Var.b, (yo0) e);
        int i2 = a11.a;
        return new b11(rr2Var);
    }

    public static <E extends gr2> void deleteFromRealm(E e) {
        if (!(e instanceof nr2)) {
            throw new IllegalArgumentException("Object not managed by Realm, so it cannot be removed.");
        }
        nr2 nr2Var = (nr2) e;
        if (nr2Var.b().c == null) {
            throw new IllegalStateException("Object malformed: missing object in Realm. Make sure to instantiate RealmObjects with Realm.createObject()");
        }
        if (nr2Var.b().e == null) {
            throw new IllegalStateException("Object malformed: missing Realm. Make sure to instantiate RealmObjects with Realm.createObject()");
        }
        nr2Var.b().e.b();
        qz2 qz2Var = nr2Var.b().c;
        qz2Var.d().t(qz2Var.a());
        nr2Var.b().c = ck1.a;
    }

    public static l getRealm(gr2 gr2Var) {
        if (gr2Var == null) {
            throw new IllegalArgumentException(MSG_NULL_OBJECT);
        }
        if (gr2Var instanceof yo0) {
            throw new IllegalStateException(MSG_DYNAMIC_OBJECT);
        }
        if (!(gr2Var instanceof nr2)) {
            return null;
        }
        a aVar = ((nr2) gr2Var).b().e;
        aVar.b();
        if (isValid(gr2Var)) {
            return (l) aVar;
        }
        throw new IllegalStateException(MSG_DELETED_OBJECT);
    }

    public static <E extends gr2> boolean isLoaded(E e) {
        if (!(e instanceof nr2)) {
            return true;
        }
        ((nr2) e).b().e.b();
        return !(r2.b().c instanceof zf2);
    }

    public static <E extends gr2> boolean isManaged(E e) {
        return e instanceof nr2;
    }

    public static <E extends gr2> boolean isValid(E e) {
        if (!(e instanceof nr2)) {
            return true;
        }
        qz2 qz2Var = ((nr2) e).b().c;
        return qz2Var != null && qz2Var.I();
    }

    public static <E extends gr2> boolean load(E e) {
        if (isLoaded(e)) {
            return true;
        }
        if (!(e instanceof nr2)) {
            return false;
        }
        qz2 qz2Var = ((nr2) e).b().c;
        if (!(qz2Var instanceof zf2)) {
            return true;
        }
        ((zf2) qz2Var).getClass();
        throw new IllegalStateException("The query has been executed. This 'PendingRow' is not valid anymore.");
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List<T extends io.realm.internal.c$b>, java.util.concurrent.CopyOnWriteArrayList] */
    public static <E extends gr2> void removeAllChangeListeners(E e) {
        if (!(e instanceof nr2)) {
            throw new IllegalArgumentException("Cannot remove listeners from this unmanaged RealmObject (created outside of Realm)");
        }
        nr2 nr2Var = (nr2) e;
        a aVar = nr2Var.b().e;
        aVar.b();
        ((n5) aVar.d.capabilities).b("Listeners cannot be used on current thread.");
        vl2 vl2VarB = nr2Var.b();
        OsObject osObject = vl2VarB.d;
        if (osObject != null) {
            osObject.removeListener(vl2VarB.a);
            return;
        }
        c<OsObject.b> cVar = vl2VarB.h;
        cVar.b = true;
        cVar.a.clear();
    }

    public final <E extends gr2> void addChangeListener(br2<E> br2Var) {
        addChangeListener(this, (br2<lr2>) br2Var);
    }

    public final void removeChangeListener(br2 br2Var) {
        removeChangeListener(this, (br2<lr2>) br2Var);
    }

    public static <E extends gr2> void addChangeListener(E e, mr2<E> mr2Var) {
        if (e == null) {
            throw new IllegalArgumentException("Object should not be null");
        }
        if (mr2Var != null) {
            if (e instanceof nr2) {
                nr2 nr2Var = (nr2) e;
                a aVar = nr2Var.b().e;
                aVar.b();
                ((n5) aVar.d.capabilities).b("Listeners cannot be used on current thread.");
                vl2 vl2VarB = nr2Var.b();
                qz2 qz2Var = vl2VarB.c;
                if (qz2Var instanceof zf2) {
                    vl2VarB.h.a(new OsObject.b(vl2VarB.a, mr2Var));
                    return;
                }
                if (qz2Var instanceof UncheckedRow) {
                    vl2VarB.b();
                    OsObject osObject = vl2VarB.d;
                    if (osObject != null) {
                        osObject.addListener(vl2VarB.a, mr2Var);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Cannot add listener from this unmanaged RealmObject (created outside of Realm)");
        }
        throw new IllegalArgumentException("Listener should not be null");
    }

    public static <E extends gr2> void removeChangeListener(E e, mr2 mr2Var) {
        if (e == null) {
            throw new IllegalArgumentException("Object should not be null");
        }
        if (mr2Var != null) {
            if (e instanceof nr2) {
                nr2 nr2Var = (nr2) e;
                a aVar = nr2Var.b().e;
                aVar.b();
                ((n5) aVar.d.capabilities).b("Listeners cannot be used on current thread.");
                vl2 vl2VarB = nr2Var.b();
                OsObject osObject = vl2VarB.d;
                if (osObject != null) {
                    osObject.removeListener(vl2VarB.a, mr2Var);
                    return;
                } else {
                    vl2VarB.h.d(vl2VarB.a, mr2Var);
                    return;
                }
            }
            throw new IllegalArgumentException("Cannot remove listener from this unmanaged RealmObject (created outside of Realm)");
        }
        throw new IllegalArgumentException("Listener should not be null");
    }

    public static <E extends gr2> void removeChangeListener(E e, br2<E> br2Var) {
        removeChangeListener(e, new vl2.b(br2Var));
    }

    public static <E extends gr2> void addChangeListener(E e, br2<E> br2Var) {
        addChangeListener(e, new vl2.b(br2Var));
    }
}
