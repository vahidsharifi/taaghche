package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class ll0<T> extends m23<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(ll0.class, "_decision");
    private volatile /* synthetic */ int _decision;

    public ll0(qa0 qa0Var, x90<? super T> x90Var) {
        super(qa0Var, x90Var);
        this._decision = 0;
    }

    @Override // defpackage.m23, defpackage.o
    public final void Z(Object obj) {
        boolean z;
        while (true) {
            int i = this._decision;
            z = false;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
            } else if (d.compareAndSet(this, 0, 2)) {
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        da.r(je0.t(this.c), l.h(obj), null);
    }

    public final Object e0() throws Throwable {
        boolean z;
        while (true) {
            int i = this._decision;
            z = false;
            if (i != 0) {
                if (i != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
            } else if (d.compareAndSet(this, 0, 1)) {
                z = true;
                break;
            }
        }
        if (z) {
            return ya0.COROUTINE_SUSPENDED;
        }
        Object objG = a90.g(C());
        if (objG instanceof u60) {
            throw ((u60) objG).a;
        }
        return objG;
    }

    @Override // defpackage.m23, defpackage.an1
    public final void k(Object obj) {
        Z(obj);
    }
}
