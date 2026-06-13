package com.google.protobuf;

import com.google.protobuf.n;
import com.google.protobuf.s;
import defpackage.jt;
import defpackage.yw3;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class e0<T> implements i0<T> {
    public final b0 a;
    public final m0<?, ?> b;
    public final boolean c;
    public final l<?> d;

    public e0(m0<?, ?> m0Var, l<?> lVar, b0 b0Var) {
        this.b = m0Var;
        this.c = lVar.e(b0Var);
        this.d = lVar;
        this.a = b0Var;
    }

    @Override // com.google.protobuf.i0
    public final boolean a(T t, T t2) {
        if (!this.b.g(t).equals(this.b.g(t2))) {
            return false;
        }
        if (this.c) {
            return this.d.c(t).equals(this.d.c(t2));
        }
        return true;
    }

    @Override // com.google.protobuf.i0
    public final T b() {
        return (T) this.a.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.i0
    public final int c(T t) {
        int iHashCode = this.b.g(t).hashCode();
        return this.c ? (iHashCode * 53) + this.d.c(t).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.i0
    public final void d(T t, T t2) {
        m0<?, ?> m0Var = this.b;
        Class<?> cls = j0.a;
        m0Var.o(t, m0Var.k(m0Var.g(t), m0Var.g(t2)));
        if (this.c) {
            j0.B(this.d, t, t2);
        }
    }

    @Override // com.google.protobuf.i0
    public final void e(T t, o0 o0Var) {
        Iterator itL = this.d.c(t).l();
        while (itL.hasNext()) {
            Map.Entry entry = (Map.Entry) itL.next();
            n.a aVar = (n.a) entry.getKey();
            if (aVar.K0() != yw3.MESSAGE || aVar.g() || aVar.M0()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof s.b) {
                ((i) o0Var).l(aVar.getNumber(), ((s.b) entry).a.getValue().b());
            } else {
                ((i) o0Var).l(aVar.getNumber(), entry.getValue());
            }
        }
        m0<?, ?> m0Var = this.b;
        m0Var.r(m0Var.g(t), o0Var);
    }

    @Override // com.google.protobuf.i0
    public final void f(T t) {
        this.b.j(t);
        this.d.f(t);
    }

    @Override // com.google.protobuf.i0
    public final boolean g(T t) {
        return this.d.c(t).j();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.protobuf.i0
    public final void h(T t, h0 h0Var, k kVar) {
        m0<?, ?> m0Var = this.b;
        l<?> lVar = this.d;
        Object objF = m0Var.f(t);
        n nVarD = lVar.d(t);
        while (h0Var.B() != Integer.MAX_VALUE && k(h0Var, kVar, lVar, nVarD, m0Var, objF)) {
            try {
            } finally {
                m0Var.n(t, (Object) objF);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba A[EDGE_INSN: B:59:0x00ba->B:34:0x00ba BREAK  A[LOOP:1: B:18:0x0064->B:62:0x0064], SYNTHETIC] */
    @Override // com.google.protobuf.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(T r11, byte[] r12, int r13, int r14, com.google.protobuf.d.a r15) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.e0.i(java.lang.Object, byte[], int, int, com.google.protobuf.d$a):void");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.protobuf.i0
    public final int j(T t) {
        m0<?, ?> m0Var = this.b;
        int i = m0Var.i(m0Var.g(t)) + 0;
        if (!this.c) {
            return i;
        }
        n<T> nVarC = this.d.c(t);
        int iH = 0;
        for (int i2 = 0; i2 < nVarC.a.d(); i2++) {
            iH += nVarC.h(nVarC.a.c(i2));
        }
        Iterator<T> it = nVarC.a.e().iterator();
        while (it.hasNext()) {
            iH += nVarC.h((Map.Entry) it.next());
        }
        return i + iH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <UT, UB, ET extends n.a<ET>> boolean k(h0 h0Var, k kVar, l<ET> lVar, n<ET> nVar, m0<UT, UB> m0Var, UB ub) throws InvalidProtocolBufferException {
        int iE = h0Var.e();
        if (iE != 11) {
            if ((iE & 7) != 2) {
                return h0Var.J();
            }
            Object objB = lVar.b(kVar, this.a, iE >>> 3);
            if (objB == null) {
                return m0Var.l(ub, h0Var);
            }
            lVar.h(h0Var, objB, kVar, nVar);
            return true;
        }
        int iP = 0;
        Object objB2 = null;
        jt jtVarG = null;
        while (h0Var.B() != Integer.MAX_VALUE) {
            int iE2 = h0Var.e();
            if (iE2 == 16) {
                iP = h0Var.p();
                objB2 = lVar.b(kVar, this.a, iP);
            } else if (iE2 == 26) {
                if (objB2 != null) {
                    lVar.h(h0Var, objB2, kVar, nVar);
                } else {
                    jtVarG = h0Var.G();
                }
            } else if (!h0Var.J()) {
                break;
            }
        }
        if (h0Var.e() != 12) {
            throw InvalidProtocolBufferException.a();
        }
        if (jtVarG != null) {
            if (objB2 != null) {
                lVar.i(jtVarG, objB2, kVar, nVar);
            } else {
                m0Var.d(ub, iP, jtVarG);
            }
        }
        return true;
    }
}
