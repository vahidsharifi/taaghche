package defpackage;

import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class gd<E> extends k<E> {
    public final int d;
    public final gs e;
    public final ReentrantLock f;
    public Object[] g;
    public int h;
    private volatile /* synthetic */ int size;

    public gd(int i, gs gsVar, y31<? super E, jq3> y31Var) {
        super(y31Var);
        this.d = i;
        this.e = gsVar;
        if (!(i >= 1)) {
            throw new IllegalArgumentException(it1.a("ArrayChannel capacity must be at least 1, but ", i, " was specified").toString());
        }
        this.f = new ReentrantLock();
        int iMin = Math.min(i, 8);
        Object[] objArr = new Object[iMin];
        Arrays.fill(objArr, 0, iMin, l.a);
        this.g = objArr;
        this.size = 0;
    }

    @Override // defpackage.j0
    public final Object c(s63 s63Var) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.c(s63Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.j0
    public final String d() {
        StringBuilder sbA = p12.a("(buffer:capacity=");
        sbA.append(this.d);
        sbA.append(",size=");
        return ui1.a(sbA, this.size, ')');
    }

    @Override // defpackage.j0
    public final boolean h() {
        return false;
    }

    @Override // defpackage.j0
    public final boolean i() {
        return this.size == this.d && this.e == gs.SUSPEND;
    }

    @Override // defpackage.j0
    public final Object j(E e) {
        ds2<E> ds2VarK;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            n40<?> n40VarF = f();
            if (n40VarF != null) {
                return n40VarF;
            }
            di3 di3Var = null;
            if (i < this.d) {
                this.size = i + 1;
            } else {
                int iOrdinal = this.e.ordinal();
                if (iOrdinal == 0) {
                    di3Var = l.c;
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    di3Var = l.b;
                }
            }
            if (di3Var != null) {
                return di3Var;
            }
            if (i == 0) {
                do {
                    ds2VarK = k();
                    if (ds2VarK != null) {
                        if (ds2VarK instanceof n40) {
                            this.size = i;
                            return ds2VarK;
                        }
                    }
                } while (ds2VarK.a(e) == null);
                this.size = i;
                reentrantLock.unlock();
                ds2VarK.e(e);
                return ds2VarK.b();
            }
            t(i, e);
            return l.b;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.k
    public final boolean m(bs2<? super E> bs2Var) {
        ReentrantLock reentrantLock = this.f;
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
        return this.size == 0;
    }

    @Override // defpackage.k
    public final boolean p() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.p();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.k
    public final void q(boolean z) {
        y31<E, jq3> y31Var = this.a;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            UndeliveredElementException undeliveredElementExceptionA = null;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = this.g[this.h];
                if (y31Var != null && obj != l.a) {
                    undeliveredElementExceptionA = b50.a(y31Var, obj, undeliveredElementExceptionA);
                }
                Object[] objArr = this.g;
                int i3 = this.h;
                objArr[i3] = l.a;
                this.h = (i3 + 1) % objArr.length;
            }
            this.size = 0;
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
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object objF = f();
                if (objF == null) {
                    objF = l.d;
                }
                return objF;
            }
            Object[] objArr = this.g;
            int i2 = this.h;
            Object obj = objArr[i2];
            s63 s63Var = null;
            objArr[i2] = null;
            this.size = i - 1;
            Object objS = l.d;
            boolean z = false;
            if (i == this.d) {
                while (true) {
                    s63 s63VarL = l();
                    if (s63VarL == null) {
                        break;
                    }
                    if (s63VarL.u() != null) {
                        objS = s63VarL.s();
                        s63Var = s63VarL;
                        z = true;
                        break;
                    }
                    s63VarL.v();
                    s63Var = s63VarL;
                }
            }
            if (objS != l.d && !(objS instanceof n40)) {
                this.size = i;
                Object[] objArr2 = this.g;
                objArr2[(this.h + i) % objArr2.length] = objS;
            }
            this.h = (this.h + 1) % this.g.length;
            if (z) {
                kb.c(s63Var);
                s63Var.r();
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void t(int i, E e) {
        int i2 = this.d;
        if (i >= i2) {
            Object[] objArr = this.g;
            int i3 = this.h;
            objArr[i3 % objArr.length] = null;
            objArr[(i + i3) % objArr.length] = e;
            this.h = (i3 + 1) % objArr.length;
            return;
        }
        Object[] objArr2 = this.g;
        if (i >= objArr2.length) {
            int iMin = Math.min(objArr2.length * 2, i2);
            Object[] objArr3 = new Object[iMin];
            for (int i4 = 0; i4 < i; i4++) {
                Object[] objArr4 = this.g;
                objArr3[i4] = objArr4[(this.h + i4) % objArr4.length];
            }
            Arrays.fill(objArr3, i, iMin, l.a);
            this.g = objArr3;
            this.h = 0;
        }
        Object[] objArr5 = this.g;
        objArr5[(this.h + i) % objArr5.length] = e;
    }
}
