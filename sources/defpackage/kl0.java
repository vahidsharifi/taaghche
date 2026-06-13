package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class kl0<T> extends ml0<T> implements za0, x90<T> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(kl0.class, Object.class, "_reusableCancellableContinuation");
    private volatile /* synthetic */ Object _reusableCancellableContinuation;
    public final ta0 d;
    public final x90<T> e;
    public Object f;
    public final Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public kl0(ta0 ta0Var, x90<? super T> x90Var) {
        super(-1);
        this.d = ta0Var;
        this.e = x90Var;
        this.f = da.c;
        this.g = tk3.b(getContext());
        this._reusableCancellableContinuation = null;
    }

    @Override // defpackage.ml0
    public final void a(Object obj, Throwable th) {
        if (obj instanceof v60) {
            ((v60) obj).b.invoke(th);
        }
    }

    @Override // defpackage.ml0
    public final x90<T> c() {
        return this;
    }

    @Override // defpackage.za0
    public final za0 getCallerFrame() {
        x90<T> x90Var = this.e;
        if (x90Var instanceof za0) {
            return (za0) x90Var;
        }
        return null;
    }

    @Override // defpackage.x90
    public final qa0 getContext() {
        return this.e.getContext();
    }

    @Override // defpackage.ml0
    public final Object k() {
        Object obj = this.f;
        this.f = da.c;
        return obj;
    }

    public final uu<T> m() {
        boolean z;
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (obj == null) {
                this._reusableCancellableContinuation = da.d;
                return null;
            }
            if (obj instanceof uu) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                di3 di3Var = da.d;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, di3Var)) {
                        z = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    return (uu) obj;
                }
            } else if (obj != da.d && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final boolean n() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean o(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            di3 di3Var = da.d;
            boolean z = false;
            boolean z2 = true;
            if (kb.a(obj, di3Var)) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, di3Var, th)) {
                        z = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != di3Var) {
                        break;
                    }
                }
                if (z) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, null)) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        z2 = false;
                        break;
                    }
                }
                if (z2) {
                    return false;
                }
            }
        }
    }

    public final void p() {
        Object obj = this._reusableCancellableContinuation;
        uu uuVar = obj instanceof uu ? (uu) obj : null;
        if (uuVar != null) {
            uuVar.p();
        }
    }

    public final Throwable q(tu<?> tuVar) {
        boolean z;
        do {
            Object obj = this._reusableCancellableContinuation;
            di3 di3Var = da.d;
            z = false;
            if (obj != di3Var) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        z = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                if (z) {
                    return (Throwable) obj;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, di3Var, tuVar)) {
                    z = true;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(this) != di3Var) {
                    break;
                }
            }
        } while (!z);
        return null;
    }

    @Override // defpackage.x90
    public final void resumeWith(Object obj) {
        qa0 context;
        Object objC;
        qa0 context2 = this.e.getContext();
        Object objL = l.l(obj, null);
        if (this.d.isDispatchNeeded(context2)) {
            this.f = objL;
            this.c = 0;
            this.d.dispatch(context2, this);
            return;
        }
        uk3 uk3Var = uk3.a;
        yt0 yt0VarA = uk3.a();
        if (yt0VarA.d0()) {
            this.f = objL;
            this.c = 0;
            yt0VarA.b0(this);
            return;
        }
        yt0VarA.c0(true);
        try {
            context = getContext();
            objC = tk3.c(context, this.g);
        } finally {
            try {
            } finally {
            }
        }
        try {
            this.e.resumeWith(obj);
            while (yt0VarA.f0()) {
            }
        } finally {
            tk3.a(context, objC);
        }
    }

    public final String toString() {
        StringBuilder sbA = p12.a("DispatchedContinuation[");
        sbA.append(this.d);
        sbA.append(", ");
        sbA.append(je0.L(this.e));
        sbA.append(']');
        return sbA.toString();
    }
}
