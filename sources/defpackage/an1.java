package defpackage;

import defpackage.av1;
import defpackage.qa0;
import defpackage.um1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: loaded from: classes3.dex */
public class an1 implements um1, g20, ze2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(an1.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    public static final class a<T> extends uu<T> {
        public final an1 i;

        public a(x90<? super T> x90Var, an1 an1Var) {
            super(x90Var, 1);
            this.i = an1Var;
        }

        @Override // defpackage.uu
        public final Throwable s(um1 um1Var) {
            Throwable thC;
            Object objC = this.i.C();
            return (!(objC instanceof c) || (thC = ((c) objC).c()) == null) ? objC instanceof u60 ? ((u60) objC).a : ((an1) um1Var).x() : thC;
        }

        @Override // defpackage.uu
        public final String y() {
            return "AwaitContinuation";
        }
    }

    public static final class b extends zm1 {
        public final an1 e;
        public final c f;
        public final f20 g;
        public final Object h;

        public b(an1 an1Var, c cVar, f20 f20Var, Object obj) {
            this.e = an1Var;
            this.f = cVar;
            this.g = f20Var;
            this.h = obj;
        }

        @Override // defpackage.y31
        public final /* bridge */ /* synthetic */ jq3 invoke(Throwable th) {
            r(th);
            return jq3.a;
        }

        @Override // defpackage.w60
        public final void r(Throwable th) {
            an1 an1Var = this.e;
            c cVar = this.f;
            f20 f20Var = this.g;
            Object obj = this.h;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = an1.a;
            f20 f20VarL = an1Var.L(f20Var);
            if (f20VarL == null || !an1Var.Y(cVar, f20VarL, obj)) {
                an1Var.k(an1Var.u(cVar, obj));
            }
        }
    }

    public static final class c implements rh1 {
        private volatile /* synthetic */ Object _rootCause;
        public final s92 a;
        private volatile /* synthetic */ int _isCompleting = 0;
        private volatile /* synthetic */ Object _exceptionsHolder = null;

        public c(s92 s92Var, Throwable th) {
            this.a = s92Var;
            this._rootCause = th;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Throwable th) {
            Throwable th2 = (Throwable) this._rootCause;
            if (th2 == null) {
                this._rootCause = th;
                return;
            }
            if (th == th2) {
                return;
            }
            Object obj = this._exceptionsHolder;
            if (obj == null) {
                this._exceptionsHolder = th;
                return;
            }
            if (obj instanceof Throwable) {
                if (th == obj) {
                    return;
                }
                ArrayList<Throwable> arrayListB = b();
                arrayListB.add(obj);
                arrayListB.add(th);
                this._exceptionsHolder = arrayListB;
                return;
            }
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + obj).toString());
        }

        public final ArrayList<Throwable> b() {
            return new ArrayList<>(4);
        }

        public final Throwable c() {
            return (Throwable) this._rootCause;
        }

        @Override // defpackage.rh1
        public final s92 d() {
            return this.a;
        }

        public final boolean e() {
            return ((Throwable) this._rootCause) != null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean f() {
            return this._isCompleting;
        }

        public final boolean g() {
            return this._exceptionsHolder == a90.h;
        }

        public final List<Throwable> h(Throwable th) {
            ArrayList arrayListB;
            Object obj = this._exceptionsHolder;
            if (obj == null) {
                arrayListB = b();
            } else if (obj instanceof Throwable) {
                ArrayList arrayListB2 = b();
                arrayListB2.add(obj);
                arrayListB = arrayListB2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
                arrayListB = (ArrayList) obj;
            }
            Throwable th2 = (Throwable) this._rootCause;
            if (th2 != null) {
                arrayListB.add(0, th2);
            }
            if (th != null && !kb.a(th, th2)) {
                arrayListB.add(th);
            }
            this._exceptionsHolder = a90.h;
            return arrayListB;
        }

        public final void i() {
            this._isCompleting = 1;
        }

        @Override // defpackage.rh1
        public final boolean isActive() {
            return ((Throwable) this._rootCause) == null;
        }

        public final String toString() {
            StringBuilder sbA = p12.a("Finishing[cancelling=");
            sbA.append(e());
            sbA.append(", completing=");
            sbA.append(f());
            sbA.append(", rootCause=");
            sbA.append((Throwable) this._rootCause);
            sbA.append(", exceptions=");
            sbA.append(this._exceptionsHolder);
            sbA.append(", list=");
            sbA.append(this.a);
            sbA.append(']');
            return sbA.toString();
        }
    }

    public static final class d extends av1.a {
        public final /* synthetic */ an1 d;
        public final /* synthetic */ Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(av1 av1Var, an1 an1Var, Object obj) {
            super(av1Var);
            this.d = an1Var;
            this.e = obj;
        }

        @Override // defpackage.ce
        public final Object c(av1 av1Var) {
            if (this.d.C() == this.e) {
                return null;
            }
            return b50.c;
        }
    }

    public an1(boolean z) {
        this._state = z ? a90.j : a90.i;
        this._parentHandle = null;
    }

    public final s92 A(rh1 rh1Var) {
        s92 s92VarD = rh1Var.d();
        if (s92VarD != null) {
            return s92VarD;
        }
        if (rh1Var instanceof vp0) {
            return new s92();
        }
        if (rh1Var instanceof zm1) {
            Q((zm1) rh1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + rh1Var).toString());
    }

    public final e20 B() {
        return (e20) this._parentHandle;
    }

    public final Object C() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof lc2)) {
                return obj;
            }
            ((lc2) obj).a(this);
        }
    }

    public boolean D(Throwable th) {
        return false;
    }

    @Override // defpackage.g20
    public final void E(ze2 ze2Var) throws Throwable {
        n(ze2Var);
    }

    public void F(Throwable th) throws Throwable {
        throw th;
    }

    public final void G(um1 um1Var) {
        if (um1Var == null) {
            this._parentHandle = t92.a;
            return;
        }
        um1Var.start();
        e20 e20VarA0 = um1Var.a0(this);
        this._parentHandle = e20VarA0;
        if (X()) {
            e20VarA0.dispose();
            this._parentHandle = t92.a;
        }
    }

    public boolean H() {
        return this instanceof em;
    }

    public final Object J(Object obj) throws Throwable {
        Object objW;
        do {
            objW = W(C(), obj);
            if (objW == a90.d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                u60 u60Var = obj instanceof u60 ? (u60) obj : null;
                throw new IllegalStateException(str, u60Var != null ? u60Var.a : null);
            }
        } while (objW == a90.f);
        return objW;
    }

    public String K() {
        return getClass().getSimpleName();
    }

    public final f20 L(av1 av1Var) {
        while (av1Var.n()) {
            av1Var = av1Var.k();
        }
        while (true) {
            av1Var = av1Var.j();
            if (!av1Var.n()) {
                if (av1Var instanceof f20) {
                    return (f20) av1Var;
                }
                if (av1Var instanceof s92) {
                    return null;
                }
            }
        }
    }

    public final void M(s92 s92Var, Throwable th) throws Throwable {
        CompletionHandlerException completionHandlerException = null;
        for (av1 av1VarJ = (av1) s92Var.i(); !kb.a(av1VarJ, s92Var); av1VarJ = av1VarJ.j()) {
            if (av1VarJ instanceof vm1) {
                zm1 zm1Var = (zm1) av1VarJ;
                try {
                    zm1Var.r(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        nu.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + zm1Var + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            F(completionHandlerException);
        }
        p(th);
    }

    public void O(Object obj) {
    }

    public void P() {
    }

    public final void Q(zm1 zm1Var) {
        s92 s92Var = new s92();
        zm1Var.getClass();
        av1.b.lazySet(s92Var, zm1Var);
        av1.a.lazySet(s92Var, zm1Var);
        while (true) {
            boolean z = false;
            if (zm1Var.i() != zm1Var) {
                break;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = av1.a;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(zm1Var, zm1Var, s92Var)) {
                    z = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(zm1Var) != zm1Var) {
                    break;
                }
            }
            if (z) {
                s92Var.h(zm1Var);
                break;
            }
        }
        av1 av1VarJ = zm1Var.j();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
        while (!atomicReferenceFieldUpdater2.compareAndSet(this, zm1Var, av1VarJ) && atomicReferenceFieldUpdater2.get(this) == zm1Var) {
        }
    }

    public final int S(Object obj) {
        boolean z = false;
        if (obj instanceof vp0) {
            if (((vp0) obj).a) {
                return 0;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            vp0 vp0Var = a90.j;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, vp0Var)) {
                    z = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            if (!z) {
                return -1;
            }
            P();
            return 1;
        }
        if (!(obj instanceof qh1)) {
            return 0;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
        s92 s92Var = ((qh1) obj).a;
        while (true) {
            if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, s92Var)) {
                z = true;
                break;
            }
            if (atomicReferenceFieldUpdater2.get(this) != obj) {
                break;
            }
        }
        if (!z) {
            return -1;
        }
        P();
        return 1;
    }

    public final String T(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof rh1 ? ((rh1) obj).isActive() ? "Active" : "New" : obj instanceof u60 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.e() ? "Cancelling" : cVar.f() ? "Completing" : "Active";
    }

    public final CancellationException U(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = q();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    @Override // defpackage.ze2
    public final CancellationException V() {
        Throwable thC;
        Object objC = C();
        if (objC instanceof c) {
            thC = ((c) objC).c();
        } else if (objC instanceof u60) {
            thC = ((u60) objC).a;
        } else {
            if (objC instanceof rh1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objC).toString());
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        StringBuilder sbA = p12.a("Parent job is ");
        sbA.append(T(objC));
        return new JobCancellationException(sbA.toString(), thC, this);
    }

    public final Object W(Object obj, Object obj2) throws Throwable {
        boolean z;
        if (!(obj instanceof rh1)) {
            return a90.d;
        }
        boolean z2 = false;
        if (((obj instanceof vp0) || (obj instanceof zm1)) && !(obj instanceof f20) && !(obj2 instanceof u60)) {
            rh1 rh1Var = (rh1) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            Object sh1Var = obj2 instanceof rh1 ? new sh1((rh1) obj2) : obj2;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, rh1Var, sh1Var)) {
                    z = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != rh1Var) {
                    z = false;
                    break;
                }
            }
            if (z) {
                O(obj2);
                s(rh1Var, obj2);
                z2 = true;
            }
            return z2 ? obj2 : a90.f;
        }
        rh1 rh1Var2 = (rh1) obj;
        s92 s92VarA = A(rh1Var2);
        if (s92VarA == null) {
            return a90.f;
        }
        f20 f20VarL = null;
        c cVar = rh1Var2 instanceof c ? (c) rh1Var2 : null;
        if (cVar == null) {
            cVar = new c(s92VarA, null);
        }
        synchronized (cVar) {
            if (cVar.f()) {
                return a90.d;
            }
            cVar.i();
            if (cVar != rh1Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, rh1Var2, cVar)) {
                        z2 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater2.get(this) != rh1Var2) {
                        break;
                    }
                }
                if (!z2) {
                    return a90.f;
                }
            }
            boolean zE = cVar.e();
            u60 u60Var = obj2 instanceof u60 ? (u60) obj2 : null;
            if (u60Var != null) {
                cVar.a(u60Var.a);
            }
            Throwable thC = cVar.c();
            if (!Boolean.valueOf(!zE).booleanValue()) {
                thC = null;
            }
            if (thC != null) {
                M(s92VarA, thC);
            }
            f20 f20Var = rh1Var2 instanceof f20 ? (f20) rh1Var2 : null;
            if (f20Var == null) {
                s92 s92VarD = rh1Var2.d();
                if (s92VarD != null) {
                    f20VarL = L(s92VarD);
                }
            } else {
                f20VarL = f20Var;
            }
            return (f20VarL == null || !Y(cVar, f20VarL, obj2)) ? u(cVar, obj2) : a90.e;
        }
    }

    @Override // defpackage.um1
    public final boolean X() {
        return !(C() instanceof rh1);
    }

    public final boolean Y(c cVar, f20 f20Var, Object obj) {
        while (um1.a.b(f20Var.e, false, false, new b(this, cVar, f20Var, obj), 1, null) == t92.a) {
            f20Var = L(f20Var);
            if (f20Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.um1
    public void a(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(q(), null, this);
        }
        o(cancellationException);
    }

    @Override // defpackage.um1
    public final e20 a0(g20 g20Var) {
        return (e20) um1.a.b(this, true, false, new f20(g20Var), 2, null);
    }

    public final boolean f(Object obj, s92 s92Var, zm1 zm1Var) {
        int iQ;
        d dVar = new d(zm1Var, this, obj);
        do {
            iQ = s92Var.k().q(zm1Var, s92Var, dVar);
            if (iQ == 1) {
                return true;
            }
        } while (iQ != 2);
        return false;
    }

    @Override // defpackage.qa0
    public final <R> R fold(R r, m41<? super R, ? super qa0.a, ? extends R> m41Var) {
        kb.f(m41Var, "operation");
        return m41Var.mo4invoke(r, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00c2  */
    @Override // defpackage.um1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.ul0 g(boolean r8, boolean r9, defpackage.y31<? super java.lang.Throwable, defpackage.jq3> r10) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an1.g(boolean, boolean, y31):ul0");
    }

    @Override // qa0.a, defpackage.qa0
    public final <E extends qa0.a> E get(qa0.b<E> bVar) {
        return (E) qa0.a.C0171a.a(this, bVar);
    }

    @Override // qa0.a
    public final qa0.b<?> getKey() {
        return um1.b.a;
    }

    @Override // defpackage.um1
    public boolean isActive() {
        Object objC = C();
        return (objC instanceof rh1) && ((rh1) objC).isActive();
    }

    @Override // defpackage.um1
    public final boolean isCancelled() {
        Object objC = C();
        return (objC instanceof u60) || ((objC instanceof c) && ((c) objC).e());
    }

    public void k(Object obj) {
    }

    public final Object m(x90<Object> x90Var) throws Throwable {
        Object objC;
        do {
            objC = C();
            if (!(objC instanceof rh1)) {
                if (objC instanceof u60) {
                    throw ((u60) objC).a;
                }
                return a90.g(objC);
            }
        } while (S(objC) < 0);
        a aVar = new a(je0.t(x90Var), this);
        aVar.u();
        l80.f(aVar, n0(new dy2(aVar)));
        return aVar.t();
    }

    @Override // defpackage.qa0
    public final qa0 minusKey(qa0.b<?> bVar) {
        return qa0.a.C0171a.b(this, bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x003f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an1.n(java.lang.Object):boolean");
    }

    @Override // defpackage.um1
    public final ul0 n0(y31<? super Throwable, jq3> y31Var) {
        return g(false, true, y31Var);
    }

    public void o(Throwable th) throws Throwable {
        n(th);
    }

    public final boolean p(Throwable th) {
        if (H()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        e20 e20Var = (e20) this._parentHandle;
        return (e20Var == null || e20Var == t92.a) ? z : e20Var.c(th) || z;
    }

    @Override // defpackage.qa0
    public final qa0 plus(qa0 qa0Var) {
        return qa0.a.C0171a.c(this, qa0Var);
    }

    public String q() {
        return "Job was cancelled";
    }

    @Override // defpackage.um1
    public final Object q0(x90<? super jq3> x90Var) {
        boolean z;
        while (true) {
            Object objC = C();
            if (!(objC instanceof rh1)) {
                z = false;
                break;
            }
            if (S(objC) >= 0) {
                z = true;
                break;
            }
        }
        if (!z) {
            l.e(x90Var.getContext());
            return jq3.a;
        }
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        l80.f(uuVar, n0(new ey2(uuVar)));
        Object objT = uuVar.t();
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        if (objT != ya0Var) {
            objT = jq3.a;
        }
        return objT == ya0Var ? objT : jq3.a;
    }

    public boolean r(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return n(th) && w();
    }

    public final void s(rh1 rh1Var, Object obj) throws Throwable {
        e20 e20Var = (e20) this._parentHandle;
        if (e20Var != null) {
            e20Var.dispose();
            this._parentHandle = t92.a;
        }
        CompletionHandlerException completionHandlerException = null;
        u60 u60Var = obj instanceof u60 ? (u60) obj : null;
        Throwable th = u60Var != null ? u60Var.a : null;
        if (rh1Var instanceof zm1) {
            try {
                ((zm1) rh1Var).r(th);
                return;
            } catch (Throwable th2) {
                F(new CompletionHandlerException("Exception in completion handler " + rh1Var + " for " + this, th2));
                return;
            }
        }
        s92 s92VarD = rh1Var.d();
        if (s92VarD != null) {
            for (av1 av1VarJ = (av1) s92VarD.i(); !kb.a(av1VarJ, s92VarD); av1VarJ = av1VarJ.j()) {
                if (av1VarJ instanceof zm1) {
                    zm1 zm1Var = (zm1) av1VarJ;
                    try {
                        zm1Var.r(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            nu.a(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + zm1Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                F(completionHandlerException);
            }
        }
    }

    @Override // defpackage.um1
    public final boolean start() {
        int iS;
        do {
            iS = S(C());
            if (iS == 0) {
                return false;
            }
        } while (iS != 1);
        return true;
    }

    public final Throwable t(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(q(), null, this) : th;
        }
        if (obj != null) {
            return ((ze2) obj).V();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(K() + '{' + T(C()) + '}');
        sb.append('@');
        sb.append(je0.s(this));
        return sb.toString();
    }

    public final Object u(c cVar, Object obj) throws Throwable {
        Throwable thV;
        u60 u60Var = obj instanceof u60 ? (u60) obj : null;
        Throwable th = u60Var != null ? u60Var.a : null;
        synchronized (cVar) {
            cVar.e();
            List<Throwable> listH = cVar.h(th);
            thV = v(cVar, listH);
            if (thV != null && listH.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(listH.size()));
                for (Throwable th2 : listH) {
                    if (th2 != thV && th2 != thV && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        nu.a(thV, th2);
                    }
                }
            }
        }
        if (thV != null && thV != th) {
            obj = new u60(thV);
        }
        if (thV != null) {
            if (p(thV) || D(thV)) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
                u60.b.compareAndSet((u60) obj, 0, 1);
            }
        }
        O(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        Object sh1Var = obj instanceof rh1 ? new sh1((rh1) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, cVar, sh1Var) && atomicReferenceFieldUpdater.get(this) == cVar) {
        }
        s(cVar, obj);
        return obj;
    }

    public final Throwable v(c cVar, List<? extends Throwable> list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.e()) {
                return new JobCancellationException(q(), null, this);
            }
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th3 = (Throwable) next2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean w() {
        return true;
    }

    @Override // defpackage.um1
    public final CancellationException x() {
        Object objC = C();
        if (objC instanceof c) {
            Throwable thC = ((c) objC).c();
            if (thC != null) {
                return U(thC, getClass().getSimpleName() + " is cancelling");
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (objC instanceof rh1) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (objC instanceof u60) {
            return U(((u60) objC).a, null);
        }
        return new JobCancellationException(getClass().getSimpleName() + " has completed normally", null, this);
    }

    public boolean z() {
        return this instanceof o60;
    }
}
