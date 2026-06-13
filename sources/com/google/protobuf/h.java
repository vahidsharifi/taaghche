package com.google.protobuf;

import com.google.protobuf.InvalidProtocolBufferException;
import defpackage.jq1;
import defpackage.jt;
import defpackage.rl2;
import defpackage.xw3;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements h0 {
    public final g a;
    public int b;
    public int c;
    public int d = 0;

    public h(g gVar) {
        Charset charset = r.a;
        if (gVar == null) {
            throw new NullPointerException("input");
        }
        this.a = gVar;
        gVar.d = this;
    }

    @Override // com.google.protobuf.h0
    public final <T> T A(Class<T> cls, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(3);
        return (T) R(rl2.c.a(cls), kVar);
    }

    @Override // com.google.protobuf.h0
    public final int B() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.A();
        }
        int i2 = this.b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    @Override // com.google.protobuf.h0
    public final void C(List<String> list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        T(list, false);
    }

    @Override // com.google.protobuf.h0
    public final <T> T D(i0<T> i0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return (T) S(i0Var, kVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <K, V> void E(java.util.Map<K, V> r8, com.google.protobuf.x.a<K, V> r9, com.google.protobuf.k r10) throws com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException {
        /*
            r7 = this;
            r0 = 2
            r7.V(r0)
            com.google.protobuf.g r1 = r7.a
            int r1 = r1.B()
            com.google.protobuf.g r2 = r7.a
            int r1 = r2.j(r1)
            K r2 = r9.b
            V r3 = r9.d
        L14:
            int r4 = r7.B()     // Catch: java.lang.Throwable -> L65
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5c
            com.google.protobuf.g r5 = r7.a     // Catch: java.lang.Throwable -> L65
            boolean r5 = r5.e()     // Catch: java.lang.Throwable -> L65
            if (r5 == 0) goto L26
            goto L5c
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L47
            if (r4 == r0) goto L3a
            boolean r4 = r7.J()     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            if (r4 == 0) goto L34
            goto L14
        L34:
            com.google.protobuf.InvalidProtocolBufferException r4 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            r4.<init>(r6)     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            throw r4     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
        L3a:
            xw3 r4 = r9.c     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            V r5 = r9.d     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            java.lang.Class r5 = r5.getClass()     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            java.lang.Object r3 = r7.Q(r4, r5, r10)     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            goto L14
        L47:
            xw3 r4 = r9.a     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            r5 = 0
            java.lang.Object r2 = r7.Q(r4, r5, r5)     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            goto L14
        L4f:
            boolean r4 = r7.J()     // Catch: java.lang.Throwable -> L65
            if (r4 == 0) goto L56
            goto L14
        L56:
            com.google.protobuf.InvalidProtocolBufferException r8 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L65
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L65
            throw r8     // Catch: java.lang.Throwable -> L65
        L5c:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L65
            com.google.protobuf.g r8 = r7.a
            r8.i(r1)
            return
        L65:
            r8 = move-exception
            com.google.protobuf.g r9 = r7.a
            r9.i(r1)
            goto L6d
        L6c:
            throw r8
        L6d:
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.h.E(java.util.Map, com.google.protobuf.x$a, com.google.protobuf.k):void");
    }

    @Override // com.google.protobuf.h0
    public final void F(List<String> list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        T(list, true);
    }

    @Override // com.google.protobuf.h0
    public final jt G() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return this.a.l();
    }

    @Override // com.google.protobuf.h0
    public final void H(List<Float> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof o)) {
            int i = this.b & 7;
            if (i == 2) {
                int iB = this.a.B();
                W(iB);
                int iD = this.a.d() + iB;
                do {
                    list.add(Float.valueOf(this.a.q()));
                } while (this.a.d() < iD);
                return;
            }
            if (i != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                list.add(Float.valueOf(this.a.q()));
                if (this.a.e()) {
                    return;
                } else {
                    iA = this.a.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        o oVar = (o) list;
        int i2 = this.b & 7;
        if (i2 == 2) {
            int iB2 = this.a.B();
            W(iB2);
            int iD2 = this.a.d() + iB2;
            do {
                oVar.b(this.a.q());
            } while (this.a.d() < iD2);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            oVar.b(this.a.q());
            if (this.a.e()) {
                return;
            } else {
                iA2 = this.a.A();
            }
        } while (iA2 == this.b);
        this.d = iA2;
    }

    @Override // com.google.protobuf.h0
    public final int I() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.r();
    }

    @Override // com.google.protobuf.h0
    public final boolean J() {
        int i;
        if (this.a.e() || (i = this.b) == this.c) {
            return false;
        }
        return this.a.D(i);
    }

    @Override // com.google.protobuf.h0
    public final int K() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(5);
        return this.a.u();
    }

    @Override // com.google.protobuf.h0
    public final void L(List<jt> list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iA;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            list.add(G());
            if (this.a.e()) {
                return;
            } else {
                iA = this.a.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    @Override // com.google.protobuf.h0
    public final void M(List<Double> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof j)) {
            int i = this.b & 7;
            if (i == 1) {
                do {
                    list.add(Double.valueOf(this.a.m()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iB = this.a.B();
            X(iB);
            int iD = this.a.d() + iB;
            do {
                list.add(Double.valueOf(this.a.m()));
            } while (this.a.d() < iD);
            return;
        }
        j jVar = (j) list;
        int i2 = this.b & 7;
        if (i2 == 1) {
            do {
                jVar.b(this.a.m());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iB2 = this.a.B();
        X(iB2);
        int iD2 = this.a.d() + iB2;
        do {
            jVar.b(this.a.m());
        } while (this.a.d() < iD2);
    }

    @Override // com.google.protobuf.h0
    public final long N() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.s();
    }

    @Override // com.google.protobuf.h0
    public final String O() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return this.a.z();
    }

    @Override // com.google.protobuf.h0
    public final void P(List<Long> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof w)) {
            int i = this.b & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.a.p()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iB = this.a.B();
            X(iB);
            int iD = this.a.d() + iB;
            do {
                list.add(Long.valueOf(this.a.p()));
            } while (this.a.d() < iD);
            return;
        }
        w wVar = (w) list;
        int i2 = this.b & 7;
        if (i2 == 1) {
            do {
                wVar.b(this.a.p());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iB2 = this.a.B();
        X(iB2);
        int iD2 = this.a.d() + iB2;
        do {
            wVar.b(this.a.p());
        } while (this.a.d() < iD2);
    }

    public final Object Q(xw3 xw3Var, Class<?> cls, k kVar) {
        switch (xw3Var.ordinal()) {
            case 0:
                return Double.valueOf(readDouble());
            case 1:
                return Float.valueOf(readFloat());
            case 2:
                return Long.valueOf(N());
            case 3:
                return Long.valueOf(b());
            case 4:
                return Integer.valueOf(I());
            case 5:
                return Long.valueOf(c());
            case 6:
                return Integer.valueOf(j());
            case 7:
                return Boolean.valueOf(k());
            case 8:
                return O();
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return i(cls, kVar);
            case 11:
                return G();
            case 12:
                return Integer.valueOf(p());
            case 13:
                return Integer.valueOf(u());
            case 14:
                return Integer.valueOf(K());
            case 15:
                return Long.valueOf(m());
            case 16:
                return Integer.valueOf(w());
            case 17:
                return Long.valueOf(x());
        }
    }

    public final <T> T R(i0<T> i0Var, k kVar) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            T tB = i0Var.b();
            i0Var.h(tB, this, kVar);
            i0Var.f(tB);
            if (this.b == this.c) {
                return tB;
            }
            throw InvalidProtocolBufferException.i();
        } finally {
            this.c = i;
        }
    }

    public final <T> T S(i0<T> i0Var, k kVar) throws InvalidProtocolBufferException {
        int iB = this.a.B();
        g gVar = this.a;
        if (gVar.a >= gVar.b) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iJ = gVar.j(iB);
        T tB = i0Var.b();
        this.a.a++;
        i0Var.h(tB, this, kVar);
        i0Var.f(tB);
        this.a.a(0);
        r5.a--;
        this.a.i(iJ);
        return tB;
    }

    public final void T(List<String> list, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iA;
        int iA2;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.d();
        }
        if (!(list instanceof jq1) || z) {
            do {
                list.add(z ? O() : z());
                if (this.a.e()) {
                    return;
                } else {
                    iA = this.a.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        jq1 jq1Var = (jq1) list;
        do {
            jq1Var.a0(G());
            if (this.a.e()) {
                return;
            } else {
                iA2 = this.a.A();
            }
        } while (iA2 == this.b);
        this.d = iA2;
    }

    public final void U(int i) throws InvalidProtocolBufferException {
        if (this.a.d() != i) {
            throw InvalidProtocolBufferException.j();
        }
    }

    public final void V(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i) {
            throw InvalidProtocolBufferException.d();
        }
    }

    public final void W(int i) throws InvalidProtocolBufferException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.i();
        }
    }

    public final void X(int i) throws InvalidProtocolBufferException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.i();
        }
    }

    @Override // com.google.protobuf.h0
    public final void a(List<Integer> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof q)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.a.w()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.a.d() + this.a.B();
            do {
                list.add(Integer.valueOf(this.a.w()));
            } while (this.a.d() < iD);
            U(iD);
            return;
        }
        q qVar = (q) list;
        int i2 = this.b & 7;
        if (i2 == 0) {
            do {
                qVar.b(this.a.w());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.a.d() + this.a.B();
        do {
            qVar.b(this.a.w());
        } while (this.a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.h0
    public final long b() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.C();
    }

    @Override // com.google.protobuf.h0
    public final long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(1);
        return this.a.p();
    }

    @Override // com.google.protobuf.h0
    public final void d(List<Integer> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof q)) {
            int i = this.b & 7;
            if (i == 2) {
                int iB = this.a.B();
                W(iB);
                int iD = this.a.d() + iB;
                do {
                    list.add(Integer.valueOf(this.a.u()));
                } while (this.a.d() < iD);
                return;
            }
            if (i != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                list.add(Integer.valueOf(this.a.u()));
                if (this.a.e()) {
                    return;
                } else {
                    iA = this.a.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        q qVar = (q) list;
        int i2 = this.b & 7;
        if (i2 == 2) {
            int iB2 = this.a.B();
            W(iB2);
            int iD2 = this.a.d() + iB2;
            do {
                qVar.b(this.a.u());
            } while (this.a.d() < iD2);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            qVar.b(this.a.u());
            if (this.a.e()) {
                return;
            } else {
                iA2 = this.a.A();
            }
        } while (iA2 == this.b);
        this.d = iA2;
    }

    @Override // com.google.protobuf.h0
    public final int e() {
        return this.b;
    }

    @Override // com.google.protobuf.h0
    public final void f(List<Long> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof w)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.a.x()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.a.d() + this.a.B();
            do {
                list.add(Long.valueOf(this.a.x()));
            } while (this.a.d() < iD);
            U(iD);
            return;
        }
        w wVar = (w) list;
        int i2 = this.b & 7;
        if (i2 == 0) {
            do {
                wVar.b(this.a.x());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.a.d() + this.a.B();
        do {
            wVar.b(this.a.x());
        } while (this.a.d() < iD2);
        U(iD2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.h0
    public final <T> void g(List<T> list, i0<T> i0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iA;
        int i = this.b;
        if ((i & 7) != 3) {
            int i2 = InvalidProtocolBufferException.a;
            throw new InvalidProtocolBufferException.InvalidWireTypeException();
        }
        do {
            list.add(R(i0Var, kVar));
            if (this.a.e() || this.d != 0) {
                return;
            } else {
                iA = this.a.A();
            }
        } while (iA == i);
        this.d = iA;
    }

    @Override // com.google.protobuf.h0
    public final void h(List<Integer> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof q)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.a.B()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.a.d() + this.a.B();
            do {
                list.add(Integer.valueOf(this.a.B()));
            } while (this.a.d() < iD);
            U(iD);
            return;
        }
        q qVar = (q) list;
        int i2 = this.b & 7;
        if (i2 == 0) {
            do {
                qVar.b(this.a.B());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.a.d() + this.a.B();
        do {
            qVar.b(this.a.B());
        } while (this.a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.h0
    public final <T> T i(Class<T> cls, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return (T) S(rl2.c.a(cls), kVar);
    }

    @Override // com.google.protobuf.h0
    public final int j() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(5);
        return this.a.o();
    }

    @Override // com.google.protobuf.h0
    public final boolean k() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.h0
    public final <T> void l(List<T> list, i0<T> i0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iA;
        int i = this.b;
        if ((i & 7) != 2) {
            int i2 = InvalidProtocolBufferException.a;
            throw new InvalidProtocolBufferException.InvalidWireTypeException();
        }
        do {
            list.add(S(i0Var, kVar));
            if (this.a.e() || this.d != 0) {
                return;
            } else {
                iA = this.a.A();
            }
        } while (iA == i);
        this.d = iA;
    }

    @Override // com.google.protobuf.h0
    public final long m() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(1);
        return this.a.v();
    }

    @Override // com.google.protobuf.h0
    public final void n(List<Long> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof w)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.a.C()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.a.d() + this.a.B();
            do {
                list.add(Long.valueOf(this.a.C()));
            } while (this.a.d() < iD);
            U(iD);
            return;
        }
        w wVar = (w) list;
        int i2 = this.b & 7;
        if (i2 == 0) {
            do {
                wVar.b(this.a.C());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.a.d() + this.a.B();
        do {
            wVar.b(this.a.C());
        } while (this.a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.h0
    public final <T> T o(i0<T> i0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(3);
        return (T) R(i0Var, kVar);
    }

    @Override // com.google.protobuf.h0
    public final int p() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.B();
    }

    @Override // com.google.protobuf.h0
    public final void q(List<Long> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof w)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.a.s()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.a.d() + this.a.B();
            do {
                list.add(Long.valueOf(this.a.s()));
            } while (this.a.d() < iD);
            U(iD);
            return;
        }
        w wVar = (w) list;
        int i2 = this.b & 7;
        if (i2 == 0) {
            do {
                wVar.b(this.a.s());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.a.d() + this.a.B();
        do {
            wVar.b(this.a.s());
        } while (this.a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.h0
    public final void r(List<Long> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof w)) {
            int i = this.b & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.a.v()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iB = this.a.B();
            X(iB);
            int iD = this.a.d() + iB;
            do {
                list.add(Long.valueOf(this.a.v()));
            } while (this.a.d() < iD);
            return;
        }
        w wVar = (w) list;
        int i2 = this.b & 7;
        if (i2 == 1) {
            do {
                wVar.b(this.a.v());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iB2 = this.a.B();
        X(iB2);
        int iD2 = this.a.d() + iB2;
        do {
            wVar.b(this.a.v());
        } while (this.a.d() < iD2);
    }

    @Override // com.google.protobuf.h0
    public final double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(1);
        return this.a.m();
    }

    @Override // com.google.protobuf.h0
    public final float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(5);
        return this.a.q();
    }

    @Override // com.google.protobuf.h0
    public final void s(List<Integer> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof q)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.a.r()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.a.d() + this.a.B();
            do {
                list.add(Integer.valueOf(this.a.r()));
            } while (this.a.d() < iD);
            U(iD);
            return;
        }
        q qVar = (q) list;
        int i2 = this.b & 7;
        if (i2 == 0) {
            do {
                qVar.b(this.a.r());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.a.d() + this.a.B();
        do {
            qVar.b(this.a.r());
        } while (this.a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.h0
    public final void t(List<Integer> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof q)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.a.n()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.a.d() + this.a.B();
            do {
                list.add(Integer.valueOf(this.a.n()));
            } while (this.a.d() < iD);
            U(iD);
            return;
        }
        q qVar = (q) list;
        int i2 = this.b & 7;
        if (i2 == 0) {
            do {
                qVar.b(this.a.n());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.a.d() + this.a.B();
        do {
            qVar.b(this.a.n());
        } while (this.a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.h0
    public final int u() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.n();
    }

    @Override // com.google.protobuf.h0
    public final void v(List<Integer> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof q)) {
            int i = this.b & 7;
            if (i == 2) {
                int iB = this.a.B();
                W(iB);
                int iD = this.a.d() + iB;
                do {
                    list.add(Integer.valueOf(this.a.o()));
                } while (this.a.d() < iD);
                return;
            }
            if (i != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                list.add(Integer.valueOf(this.a.o()));
                if (this.a.e()) {
                    return;
                } else {
                    iA = this.a.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        q qVar = (q) list;
        int i2 = this.b & 7;
        if (i2 == 2) {
            int iB2 = this.a.B();
            W(iB2);
            int iD2 = this.a.d() + iB2;
            do {
                qVar.b(this.a.o());
            } while (this.a.d() < iD2);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.d();
        }
        do {
            qVar.b(this.a.o());
            if (this.a.e()) {
                return;
            } else {
                iA2 = this.a.A();
            }
        } while (iA2 == this.b);
        this.d = iA2;
    }

    @Override // com.google.protobuf.h0
    public final int w() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.w();
    }

    @Override // com.google.protobuf.h0
    public final long x() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.x();
    }

    @Override // com.google.protobuf.h0
    public final void y(List<Boolean> list) throws InvalidProtocolBufferException {
        int iA;
        int iA2;
        if (!(list instanceof f)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Boolean.valueOf(this.a.k()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iA = this.a.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iD = this.a.d() + this.a.B();
            do {
                list.add(Boolean.valueOf(this.a.k()));
            } while (this.a.d() < iD);
            U(iD);
            return;
        }
        f fVar = (f) list;
        int i2 = this.b & 7;
        if (i2 == 0) {
            do {
                fVar.b(this.a.k());
                if (this.a.e()) {
                    return;
                } else {
                    iA2 = this.a.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.d();
        }
        int iD2 = this.a.d() + this.a.B();
        do {
            fVar.b(this.a.k());
        } while (this.a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.h0
    public final String z() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return this.a.y();
    }
}
