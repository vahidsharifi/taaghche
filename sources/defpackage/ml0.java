package defpackage;

import defpackage.um1;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ml0<T> extends oj3 {
    public int c;

    public ml0(int i) {
        this.c = i;
    }

    public void a(Object obj, Throwable th) {
    }

    public abstract x90<T> c();

    public Throwable e(Object obj) {
        u60 u60Var = obj instanceof u60 ? (u60) obj : null;
        if (u60Var != null) {
            return u60Var.a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T f(Object obj) {
        return obj;
    }

    public final void g(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            nu.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kb.c(th);
        y53.g(c().getContext(), new cb0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object k();

    @Override // java.lang.Runnable
    public final void run() {
        Object objK;
        um1 um1Var;
        pj3 pj3Var = this.b;
        try {
            kl0 kl0Var = (kl0) c();
            x90<T> x90Var = kl0Var.e;
            Object obj = kl0Var.g;
            qa0 context = x90Var.getContext();
            Object objC = tk3.c(context, obj);
            gq3<?> gq3VarD = objC != tk3.a ? sa0.d(x90Var, context, objC) : null;
            try {
                qa0 context2 = x90Var.getContext();
                Object objK2 = k();
                Throwable thE = e(objK2);
                if (thE == null && m80.c(this.c)) {
                    int i = um1.w;
                    um1Var = (um1) context2.get(um1.b.a);
                } else {
                    um1Var = null;
                }
                if (um1Var != null && !um1Var.isActive()) {
                    CancellationException cancellationExceptionX = um1Var.x();
                    a(objK2, cancellationExceptionX);
                    x90Var.resumeWith(jk2.k(cancellationExceptionX));
                } else if (thE != null) {
                    x90Var.resumeWith(jk2.k(thE));
                } else {
                    x90Var.resumeWith(f(objK2));
                }
                Object objK3 = jq3.a;
                if (gq3VarD == null || gq3VarD.e0()) {
                    tk3.a(context, objC);
                }
                try {
                    pj3Var.a();
                } catch (Throwable th) {
                    objK3 = jk2.k(th);
                }
                g(null, ay2.a(objK3));
            } catch (Throwable th2) {
                if (gq3VarD == null || gq3VarD.e0()) {
                    tk3.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                pj3Var.a();
                objK = jq3.a;
            } catch (Throwable th4) {
                objK = jk2.k(th4);
            }
            g(th3, ay2.a(objK));
        }
    }
}
