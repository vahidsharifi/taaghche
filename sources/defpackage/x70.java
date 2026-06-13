package defpackage;

import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class x70<E> extends k<E> {
    public final ReentrantLock d;
    public Object e;

    public x70(y31<? super E, jq3> y31Var) {
        super(y31Var);
        this.d = new ReentrantLock();
        this.e = l.a;
    }

    @Override // defpackage.j0
    public final String d() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return "(value=" + this.e + ')';
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.j0
    public final boolean h() {
        return false;
    }

    @Override // defpackage.j0
    public final boolean i() {
        return false;
    }

    @Override // defpackage.j0
    public final Object j(E e) {
        y31<E, jq3> y31Var;
        ds2<E> ds2VarK;
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            n40<?> n40VarF = f();
            if (n40VarF != null) {
                return n40VarF;
            }
            if (this.e == l.a) {
                do {
                    ds2VarK = k();
                    if (ds2VarK != null) {
                        if (ds2VarK instanceof n40) {
                            return ds2VarK;
                        }
                    }
                } while (ds2VarK.a(e) == null);
                reentrantLock.unlock();
                ds2VarK.e(e);
                return ds2VarK.b();
            }
            Object obj = this.e;
            UndeliveredElementException undeliveredElementExceptionA = null;
            if (obj != l.a && (y31Var = this.a) != null) {
                undeliveredElementExceptionA = b50.a(y31Var, obj, null);
            }
            this.e = e;
            if (undeliveredElementExceptionA == null) {
                return l.b;
            }
            throw undeliveredElementExceptionA;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.k
    public final boolean m(bs2<? super E> bs2Var) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return super.m(bs2Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.k
    public final boolean n() {
        return false;
    }

    @Override // defpackage.k
    public final boolean o() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return this.e == l.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.k
    public final void q(boolean z) {
        y31<E, jq3> y31Var;
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            di3 di3Var = l.a;
            Object obj = this.e;
            UndeliveredElementException undeliveredElementExceptionA = null;
            if (obj != di3Var && (y31Var = this.a) != null) {
                undeliveredElementExceptionA = b50.a(y31Var, obj, null);
            }
            this.e = di3Var;
            reentrantLock.unlock();
            super.q(z);
            if (undeliveredElementExceptionA != null) {
                throw undeliveredElementExceptionA;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.k
    public final Object s() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            Object obj = this.e;
            di3 di3Var = l.a;
            if (obj != di3Var) {
                this.e = di3Var;
                return obj;
            }
            Object objF = f();
            if (objF == null) {
                objF = l.d;
            }
            return objF;
        } finally {
            reentrantLock.unlock();
        }
    }
}
