package com.google.protobuf;

import defpackage.jt;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m0<T, B> {
    public abstract void a(B b, int i, int i2);

    public abstract void b(B b, int i, long j);

    public abstract void c(B b, int i, T t);

    public abstract void d(B b, int i, jt jtVar);

    public abstract void e(B b, int i, long j);

    public abstract B f(Object obj);

    public abstract T g(Object obj);

    public abstract int h(T t);

    public abstract int i(T t);

    public abstract void j(Object obj);

    public abstract T k(T t, T t2);

    public final boolean l(B b, h0 h0Var) throws InvalidProtocolBufferException {
        int iE = h0Var.e();
        int i = iE >>> 3;
        int i2 = iE & 7;
        if (i2 == 0) {
            e(b, i, h0Var.N());
            return true;
        }
        if (i2 == 1) {
            b(b, i, h0Var.c());
            return true;
        }
        if (i2 == 2) {
            d(b, i, h0Var.G());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            a(b, i, h0Var.j());
            return true;
        }
        B bM = m();
        int i3 = 4 | (i << 3);
        while (h0Var.B() != Integer.MAX_VALUE && l(bM, h0Var)) {
        }
        if (i3 != h0Var.e()) {
            throw InvalidProtocolBufferException.a();
        }
        c(b, i, q(bM));
        return true;
    }

    public abstract B m();

    public abstract void n(Object obj, B b);

    public abstract void o(Object obj, T t);

    public abstract void p();

    public abstract T q(B b);

    public abstract void r(T t, o0 o0Var);

    public abstract void s(T t, o0 o0Var);
}
