package defpackage;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.i;
import com.google.protobuf.m0;
import com.google.protobuf.n0;
import com.google.protobuf.o0;
import com.google.protobuf.p;

/* JADX INFO: loaded from: classes2.dex */
public final class pq3 extends m0<n0, n0> {
    @Override // com.google.protobuf.m0
    public final void a(n0 n0Var, int i, int i2) {
        n0Var.e((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.protobuf.m0
    public final void b(n0 n0Var, int i, long j) {
        n0Var.e((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.protobuf.m0
    public final void c(n0 n0Var, int i, n0 n0Var2) {
        n0Var.e((i << 3) | 3, n0Var2);
    }

    @Override // com.google.protobuf.m0
    public final void d(n0 n0Var, int i, jt jtVar) {
        n0Var.e((i << 3) | 2, jtVar);
    }

    @Override // com.google.protobuf.m0
    public final void e(n0 n0Var, int i, long j) {
        n0Var.e((i << 3) | 0, Long.valueOf(j));
    }

    @Override // com.google.protobuf.m0
    public final n0 f(Object obj) {
        p pVar = (p) obj;
        n0 n0Var = pVar.unknownFields;
        if (n0Var != n0.f) {
            return n0Var;
        }
        n0 n0Var2 = new n0();
        pVar.unknownFields = n0Var2;
        return n0Var2;
    }

    @Override // com.google.protobuf.m0
    public final n0 g(Object obj) {
        return ((p) obj).unknownFields;
    }

    @Override // com.google.protobuf.m0
    public final int h(n0 n0Var) {
        return n0Var.b();
    }

    @Override // com.google.protobuf.m0
    public final int i(n0 n0Var) {
        n0 n0Var2 = n0Var;
        int i = n0Var2.d;
        if (i != -1) {
            return i;
        }
        int iM = 0;
        for (int i2 = 0; i2 < n0Var2.a; i2++) {
            int i3 = n0Var2.b[i2] >>> 3;
            jt jtVar = (jt) n0Var2.c[i2];
            iM += CodedOutputStream.m(3, jtVar) + CodedOutputStream.H(2, i3) + (CodedOutputStream.G(1) * 2);
        }
        n0Var2.d = iM;
        return iM;
    }

    @Override // com.google.protobuf.m0
    public final void j(Object obj) {
        ((p) obj).unknownFields.e = false;
    }

    @Override // com.google.protobuf.m0
    public final n0 k(n0 n0Var, n0 n0Var2) {
        n0 n0Var3 = n0Var;
        n0 n0Var4 = n0Var2;
        return n0Var4.equals(n0.f) ? n0Var3 : n0.d(n0Var3, n0Var4);
    }

    @Override // com.google.protobuf.m0
    public final n0 m() {
        return new n0();
    }

    @Override // com.google.protobuf.m0
    public final void n(Object obj, n0 n0Var) {
        ((p) obj).unknownFields = n0Var;
    }

    @Override // com.google.protobuf.m0
    public final void o(Object obj, n0 n0Var) {
        ((p) obj).unknownFields = n0Var;
    }

    @Override // com.google.protobuf.m0
    public final void p() {
    }

    @Override // com.google.protobuf.m0
    public final n0 q(n0 n0Var) {
        n0 n0Var2 = n0Var;
        n0Var2.e = false;
        return n0Var2;
    }

    @Override // com.google.protobuf.m0
    public final void r(n0 n0Var, o0 o0Var) {
        n0 n0Var2 = n0Var;
        n0Var2.getClass();
        o0Var.getClass();
        for (int i = 0; i < n0Var2.a; i++) {
            ((i) o0Var).l(n0Var2.b[i] >>> 3, n0Var2.c[i]);
        }
    }

    @Override // com.google.protobuf.m0
    public final void s(n0 n0Var, o0 o0Var) {
        n0Var.g(o0Var);
    }
}
