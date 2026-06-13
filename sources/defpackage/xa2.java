package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xa2<T> implements ib2<T> {
    public static <T> xa2<T> c(fb2<T> fb2Var) {
        return new ya2(fb2Var);
    }

    public final xa2<T> d(v13 v13Var) {
        int i = a11.a;
        jk2.s(i, "bufferSize");
        return new eb2(this, v13Var, i);
    }

    public final sl0 e(r80<? super T> r80Var) {
        gp1 gp1Var = new gp1(r80Var, a51.d);
        f(gp1Var);
        return gp1Var;
    }

    public final void f(lb2<? super T> lb2Var) {
        if (lb2Var == null) {
            throw new NullPointerException("observer is null");
        }
        try {
            g(lb2Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ic.m(th);
            j03.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void g(lb2<? super T> lb2Var);

    public final xa2<T> h(v13 v13Var) {
        if (v13Var != null) {
            return new jb2(this, v13Var);
        }
        throw new NullPointerException("scheduler is null");
    }

    public final xa2 i() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        v13 v13Var = c23.b;
        if (timeUnit == null) {
            throw new NullPointerException("timeUnit is null");
        }
        if (v13Var != null) {
            return new kb2(this, v13Var);
        }
        throw new NullPointerException("scheduler is null");
    }

    public final a11<T> j(ai aiVar) {
        d11 d11Var = new d11(this);
        int iOrdinal = aiVar.ordinal();
        if (iOrdinal == 0) {
            return d11Var;
        }
        if (iOrdinal == 1) {
            return new i11(d11Var);
        }
        if (iOrdinal == 3) {
            return new h11(d11Var);
        }
        if (iOrdinal == 4) {
            return new j11(d11Var);
        }
        int i = a11.a;
        jk2.s(i, "capacity");
        return new g11(d11Var, i);
    }
}
