package defpackage;

import defpackage.um1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.CompletionHandlerException;

/* JADX INFO: loaded from: classes3.dex */
public class uu<T> extends ml0<T> implements tu<T>, za0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(uu.class, "_decision");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(uu.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;
    public final x90<T> d;
    public final qa0 e;
    public ul0 f;

    /* JADX WARN: Multi-variable type inference failed */
    public uu(x90<? super T> x90Var, int i) {
        super(i);
        this.d = x90Var;
        this.e = x90Var.getContext();
        this._decision = 0;
        this._state = r1.a;
    }

    public final boolean A() {
        Object obj = this._state;
        if ((obj instanceof s60) && ((s60) obj).d != null) {
            p();
            return false;
        }
        this._decision = 0;
        this._state = r1.a;
        return true;
    }

    public final void B(T t, y31<? super Throwable, jq3> y31Var) {
        C(t, this.c, y31Var);
    }

    public final void C(Object obj, int i, y31<? super Throwable, jq3> y31Var) {
        boolean z;
        do {
            Object obj2 = this._state;
            z = false;
            if (!(obj2 instanceof x92)) {
                if (obj2 instanceof yu) {
                    yu yuVar = (yu) obj2;
                    yuVar.getClass();
                    if (yu.c.compareAndSet(yuVar, 0, 1)) {
                        if (y31Var != null) {
                            o(y31Var, yuVar.a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objD = D((x92) obj2, obj, i, y31Var, null);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                    z = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
        } while (!z);
        q();
        r(i);
    }

    public final Object D(x92 x92Var, Object obj, int i, y31<? super Throwable, jq3> y31Var, Object obj2) {
        if (obj instanceof u60) {
            return obj;
        }
        if (!m80.c(i) && obj2 == null) {
            return obj;
        }
        if (y31Var != null || (((x92Var instanceof pu) && !(x92Var instanceof cl)) || obj2 != null)) {
            return new s60(obj, x92Var instanceof pu ? (pu) x92Var : null, y31Var, obj2, null, 16);
        }
        return obj;
    }

    public final di3 E(Object obj, Object obj2, y31<? super Throwable, jq3> y31Var) {
        boolean z;
        do {
            Object obj3 = this._state;
            if (!(obj3 instanceof x92)) {
                if ((obj3 instanceof s60) && obj2 != null && ((s60) obj3).d == obj2) {
                    return vs3.a;
                }
                return null;
            }
            Object objD = D((x92) obj3, obj, this.c, y31Var, obj2);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, objD)) {
                    z = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj3) {
                    z = false;
                    break;
                }
            }
        } while (!z);
        q();
        return vs3.a;
    }

    @Override // defpackage.tu
    public final boolean N(Throwable th) {
        Object obj;
        boolean z;
        boolean z2;
        do {
            obj = this._state;
            z = false;
            if (!(obj instanceof x92)) {
                return false;
            }
            z2 = obj instanceof pu;
            yu yuVar = new yu(this, th, z2);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, yuVar)) {
                    z = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
        } while (!z);
        pu puVar = z2 ? (pu) obj : null;
        if (puVar != null) {
            m(puVar, th);
        }
        q();
        r(this.c);
        return true;
    }

    @Override // defpackage.ml0
    public final void a(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof x92) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof u60) {
                return;
            }
            boolean z = false;
            if (obj2 instanceof s60) {
                s60 s60Var = (s60) obj2;
                if (!(!(s60Var.e != null))) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                s60 s60VarA = s60.a(s60Var, null, th, 15);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, s60VarA)) {
                        z = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (z) {
                    pu puVar = s60Var.b;
                    if (puVar != null) {
                        m(puVar, th);
                    }
                    y31<Throwable, jq3> y31Var = s60Var.c;
                    if (y31Var != null) {
                        o(y31Var, th);
                        return;
                    }
                    return;
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h;
                s60 s60Var2 = new s60(obj2, null, null, null, th, 14);
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, s60Var2)) {
                        z = true;
                        break;
                    } else if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                if (z) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.tu
    public final Object b(T t, Object obj) {
        return E(t, obj, null);
    }

    @Override // defpackage.ml0
    public final x90<T> c() {
        return this.d;
    }

    @Override // defpackage.tu
    public final void d() {
        r(this.c);
    }

    @Override // defpackage.ml0
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ml0
    public final <T> T f(Object obj) {
        return obj instanceof s60 ? (T) ((s60) obj).a : obj;
    }

    @Override // defpackage.za0
    public final za0 getCallerFrame() {
        x90<T> x90Var = this.d;
        if (x90Var instanceof za0) {
            return (za0) x90Var;
        }
        return null;
    }

    @Override // defpackage.x90
    public final qa0 getContext() {
        return this.e;
    }

    @Override // defpackage.tu
    public final void h(ta0 ta0Var) {
        jq3 jq3Var = jq3.a;
        x90<T> x90Var = this.d;
        kl0 kl0Var = x90Var instanceof kl0 ? (kl0) x90Var : null;
        C(jq3Var, (kl0Var != null ? kl0Var.d : null) == ta0Var ? 4 : this.c, null);
    }

    @Override // defpackage.tu
    public final void i(y31<? super Throwable, jq3> y31Var) {
        pu ol1Var = y31Var instanceof pu ? (pu) y31Var : new ol1(y31Var);
        while (true) {
            Object obj = this._state;
            boolean z = false;
            if (obj instanceof r1) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, ol1Var)) {
                        z = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                if (z) {
                    return;
                }
            } else {
                if (obj instanceof pu) {
                    x(y31Var, obj);
                    throw null;
                }
                boolean z2 = obj instanceof u60;
                if (z2) {
                    u60 u60Var = (u60) obj;
                    u60Var.getClass();
                    if (!u60.b.compareAndSet(u60Var, 0, 1)) {
                        x(y31Var, obj);
                        throw null;
                    }
                    if (obj instanceof yu) {
                        if (!z2) {
                            u60Var = null;
                        }
                        n(y31Var, u60Var != null ? u60Var.a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof s60) {
                    s60 s60Var = (s60) obj;
                    if (s60Var.b != null) {
                        x(y31Var, obj);
                        throw null;
                    }
                    if (ol1Var instanceof cl) {
                        return;
                    }
                    Throwable th = s60Var.e;
                    if (th != null) {
                        n(y31Var, th);
                        return;
                    }
                    s60 s60VarA = s60.a(s60Var, ol1Var, null, 29);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h;
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, s60VarA)) {
                            z = true;
                            break;
                        } else if (atomicReferenceFieldUpdater2.get(this) != obj) {
                            break;
                        }
                    }
                    if (z) {
                        return;
                    }
                } else {
                    if (ol1Var instanceof cl) {
                        return;
                    }
                    s60 s60Var2 = new s60(obj, ol1Var, null, null, null, 28);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = h;
                    while (true) {
                        if (atomicReferenceFieldUpdater3.compareAndSet(this, obj, s60Var2)) {
                            z = true;
                            break;
                        } else if (atomicReferenceFieldUpdater3.get(this) != obj) {
                            break;
                        }
                    }
                    if (z) {
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.tu
    public final Object j(Object obj, y31 y31Var) {
        return E(obj, null, y31Var);
    }

    @Override // defpackage.ml0
    public final Object k() {
        return this._state;
    }

    @Override // defpackage.tu
    public final Object l(Throwable th) {
        return E(new u60(th), null, null);
    }

    public final void m(pu puVar, Throwable th) {
        try {
            puVar.a(th);
        } catch (Throwable th2) {
            y53.g(this.e, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n(y31<? super Throwable, jq3> y31Var, Throwable th) {
        try {
            y31Var.invoke(th);
        } catch (Throwable th2) {
            y53.g(this.e, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void o(y31<? super Throwable, jq3> y31Var, Throwable th) {
        try {
            y31Var.invoke(th);
        } catch (Throwable th2) {
            y53.g(this.e, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void p() {
        ul0 ul0Var = this.f;
        if (ul0Var == null) {
            return;
        }
        ul0Var.dispose();
        this.f = t92.a;
    }

    public final void q() {
        if (w()) {
            return;
        }
        p();
    }

    /* JADX WARN: Finally extract failed */
    public final void r(int i) {
        boolean z;
        while (true) {
            int i2 = this._decision;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                z = false;
            } else if (g.compareAndSet(this, 0, 2)) {
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        x90<T> x90VarC = c();
        boolean z2 = i == 4;
        if (z2 || !(x90VarC instanceof kl0) || m80.c(i) != m80.c(this.c)) {
            m80.h(this, x90VarC, z2);
            return;
        }
        ta0 ta0Var = ((kl0) x90VarC).d;
        qa0 context = x90VarC.getContext();
        if (ta0Var.isDispatchNeeded(context)) {
            ta0Var.dispatch(context, this);
            return;
        }
        uk3 uk3Var = uk3.a;
        yt0 yt0VarA = uk3.a();
        if (yt0VarA.d0()) {
            yt0VarA.b0(this);
            return;
        }
        yt0VarA.c0(true);
        try {
            m80.h(this, c(), true);
            do {
            } while (yt0VarA.f0());
        } catch (Throwable th) {
            try {
                g(th, null);
            } finally {
                yt0VarA.N(true);
            }
        }
    }

    @Override // defpackage.x90
    public final void resumeWith(Object obj) {
        Throwable thA = ay2.a(obj);
        if (thA != null) {
            obj = new u60(thA);
        }
        C(obj, this.c, null);
    }

    public Throwable s(um1 um1Var) {
        return ((an1) um1Var).x();
    }

    public final Object t() {
        boolean z;
        boolean zW = w();
        while (true) {
            int i = this._decision;
            z = false;
            if (i != 0) {
                if (i != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
            } else if (g.compareAndSet(this, 0, 1)) {
                z = true;
                break;
            }
        }
        if (z) {
            if (this.f == null) {
                v();
            }
            if (zW) {
                z();
            }
            return ya0.COROUTINE_SUSPENDED;
        }
        if (zW) {
            z();
        }
        Object obj = this._state;
        if (obj instanceof u60) {
            throw ((u60) obj).a;
        }
        if (m80.c(this.c)) {
            qa0 qa0Var = this.e;
            int i2 = um1.w;
            um1 um1Var = (um1) qa0Var.get(um1.b.a);
            if (um1Var != null && !um1Var.isActive()) {
                CancellationException cancellationExceptionX = um1Var.x();
                a(obj, cancellationExceptionX);
                throw cancellationExceptionX;
            }
        }
        return f(obj);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(y());
        sb.append('(');
        sb.append(je0.L(this.d));
        sb.append("){");
        Object obj = this._state;
        sb.append(obj instanceof x92 ? "Active" : obj instanceof yu ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(je0.s(this));
        return sb.toString();
    }

    public final void u() {
        ul0 ul0VarV = v();
        if (ul0VarV != null && (!(this._state instanceof x92))) {
            ul0VarV.dispose();
            this.f = t92.a;
        }
    }

    public final ul0 v() {
        qa0 qa0Var = this.e;
        int i = um1.w;
        um1 um1Var = (um1) qa0Var.get(um1.b.a);
        if (um1Var == null) {
            return null;
        }
        ul0 ul0VarB = um1.a.b(um1Var, true, false, new d20(this), 2, null);
        this.f = ul0VarB;
        return ul0VarB;
    }

    public final boolean w() {
        return (this.c == 2) && ((kl0) this.d).n();
    }

    public final void x(y31<? super Throwable, jq3> y31Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + y31Var + ", already has " + obj).toString());
    }

    public String y() {
        return "CancellableContinuation";
    }

    public final void z() {
        Throwable thQ;
        x90<T> x90Var = this.d;
        kl0 kl0Var = x90Var instanceof kl0 ? (kl0) x90Var : null;
        if (kl0Var == null || (thQ = kl0Var.q(this)) == null) {
            return;
        }
        p();
        N(thQ);
    }
}
