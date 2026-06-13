package com.google.protobuf;

import defpackage.jt;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements o0 {
    public final CodedOutputStream a;

    public i(CodedOutputStream codedOutputStream) {
        Charset charset = r.a;
        if (codedOutputStream == null) {
            throw new NullPointerException("output");
        }
        this.a = codedOutputStream;
        codedOutputStream.b = this;
    }

    public final void a(int i, boolean z) {
        this.a.O(i, z);
    }

    public final void b(int i, jt jtVar) {
        this.a.Q(i, jtVar);
    }

    public final void c(int i, double d) {
        CodedOutputStream codedOutputStream = this.a;
        codedOutputStream.getClass();
        codedOutputStream.U(i, Double.doubleToRawLongBits(d));
    }

    public final void d(int i, int i2) {
        this.a.W(i, i2);
    }

    public final void e(int i, int i2) {
        this.a.S(i, i2);
    }

    public final void f(int i, long j) {
        this.a.U(i, j);
    }

    public final void g(int i, float f) {
        CodedOutputStream codedOutputStream = this.a;
        codedOutputStream.getClass();
        codedOutputStream.S(i, Float.floatToRawIntBits(f));
    }

    public final void h(int i, Object obj, i0 i0Var) {
        CodedOutputStream codedOutputStream = this.a;
        codedOutputStream.e0(i, 3);
        i0Var.e((b0) obj, codedOutputStream.b);
        codedOutputStream.e0(i, 4);
    }

    public final void i(int i, int i2) {
        this.a.W(i, i2);
    }

    public final void j(int i, long j) {
        this.a.h0(i, j);
    }

    public final void k(int i, Object obj, i0 i0Var) {
        this.a.Y(i, (b0) obj, i0Var);
    }

    public final void l(int i, Object obj) {
        if (obj instanceof jt) {
            this.a.b0(i, (jt) obj);
        } else {
            this.a.a0(i, (b0) obj);
        }
    }

    public final void m(int i, int i2) {
        this.a.S(i, i2);
    }

    public final void n(int i, long j) {
        this.a.U(i, j);
    }

    public final void o(int i, int i2) {
        this.a.f0(i, (i2 >> 31) ^ (i2 << 1));
    }

    public final void p(int i, long j) {
        this.a.h0(i, CodedOutputStream.L(j));
    }

    public final void q(int i, int i2) {
        this.a.f0(i, i2);
    }

    public final void r(int i, long j) {
        this.a.h0(i, j);
    }
}
