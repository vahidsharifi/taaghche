package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public class bv1<E> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(bv1.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur = new cv1(8, false);

    public final boolean a(E e) {
        while (true) {
            cv1 cv1Var = (cv1) this._cur;
            int iA = cv1Var.a(e);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
                cv1<E> cv1VarE = cv1Var.e();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, cv1Var, cv1VarE) && atomicReferenceFieldUpdater.get(this) == cv1Var) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            cv1 cv1Var = (cv1) this._cur;
            if (cv1Var.b()) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            cv1<E> cv1VarE = cv1Var.e();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, cv1Var, cv1VarE) && atomicReferenceFieldUpdater.get(this) == cv1Var) {
            }
        }
    }

    public final int c() {
        return ((cv1) this._cur).c();
    }

    public final E d() {
        while (true) {
            cv1 cv1Var = (cv1) this._cur;
            E e = (E) cv1Var.f();
            if (e != cv1.g) {
                return e;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            cv1<E> cv1VarE = cv1Var.e();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, cv1Var, cv1VarE) && atomicReferenceFieldUpdater.get(this) == cv1Var) {
            }
        }
    }
}
