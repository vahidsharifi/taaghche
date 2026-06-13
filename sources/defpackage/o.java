package defpackage;

import defpackage.um1;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o<T> extends an1 implements x90<T>, xa0 {
    public final qa0 b;

    public o(qa0 qa0Var, boolean z, boolean z2) {
        super(z2);
        if (z) {
            G((um1) qa0Var.get(um1.b.a));
        }
        this.b = qa0Var.plus(this);
    }

    @Override // defpackage.an1
    public final void F(Throwable th) {
        y53.g(this.b, th);
    }

    @Override // defpackage.an1
    public final String K() {
        return super.K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.an1
    public final void O(Object obj) {
        if (!(obj instanceof u60)) {
            c0(obj);
        } else {
            u60 u60Var = (u60) obj;
            b0(u60Var.a, u60Var.a());
        }
    }

    public void Z(Object obj) {
        k(obj);
    }

    public void b0(Throwable th, boolean z) {
    }

    public void c0(T t) {
    }

    /* JADX WARN: Incorrect types in method signature: <R:Ljava/lang/Object;>(Ljava/lang/Object;TR;Lm41<-TR;-Lx90<-TT;>;+Ljava/lang/Object;>;)V */
    public final void d0(int i, Object obj, m41 m41Var) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            fp0.w(m41Var, obj, this);
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kb.f(m41Var, "<this>");
                je0.t(je0.k(m41Var, obj, this)).resumeWith(jq3.a);
                return;
            }
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            try {
                qa0 qa0Var = this.b;
                Object objC = tk3.c(qa0Var, null);
                try {
                    qp3.b(m41Var, 2);
                    Object objMo4invoke = m41Var.mo4invoke(obj, this);
                    if (objMo4invoke != ya0.COROUTINE_SUSPENDED) {
                        resumeWith(objMo4invoke);
                    }
                } finally {
                    tk3.a(qa0Var, objC);
                }
            } catch (Throwable th) {
                resumeWith(jk2.k(th));
            }
        }
    }

    @Override // defpackage.x90
    public final qa0 getContext() {
        return this.b;
    }

    @Override // defpackage.xa0
    public final qa0 getCoroutineContext() {
        return this.b;
    }

    @Override // defpackage.an1, defpackage.um1
    public boolean isActive() {
        return super.isActive();
    }

    @Override // defpackage.an1
    public final String q() {
        return getClass().getSimpleName() + " was cancelled";
    }

    @Override // defpackage.x90
    public final void resumeWith(Object obj) {
        Object objJ = J(l.l(obj, null));
        if (objJ == a90.e) {
            return;
        }
        Z(objJ);
    }
}
