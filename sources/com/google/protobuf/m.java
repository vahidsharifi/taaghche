package com.google.protobuf;

import com.google.protobuf.e;
import com.google.protobuf.k;
import com.google.protobuf.p;
import defpackage.jt;
import defpackage.p12;
import defpackage.rl2;
import defpackage.xw3;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends l<p.d> {
    @Override // com.google.protobuf.l
    public final int a(Map.Entry<?, ?> entry) {
        return ((p.d) entry.getKey()).b;
    }

    @Override // com.google.protobuf.l
    public final Object b(k kVar, b0 b0Var, int i) {
        return kVar.a.get(new k.a(b0Var, i));
    }

    @Override // com.google.protobuf.l
    public final n<p.d> c(Object obj) {
        return ((p.c) obj).extensions;
    }

    @Override // com.google.protobuf.l
    public final n<p.d> d(Object obj) {
        return ((p.c) obj).a();
    }

    @Override // com.google.protobuf.l
    public final boolean e(b0 b0Var) {
        return b0Var instanceof p.c;
    }

    @Override // com.google.protobuf.l
    public final void f(Object obj) {
        ((p.c) obj).extensions.m();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.l
    public final <UT, UB> UB g(h0 h0Var, Object obj, k kVar, n<p.d> nVar, UB ub, m0<UT, UB> m0Var) {
        Object objG;
        ArrayList arrayList;
        p.e eVar = (p.e) obj;
        p.d dVar = eVar.d;
        int i = dVar.b;
        if (dVar.d && dVar.e) {
            switch (dVar.c.ordinal()) {
                case 0:
                    arrayList = new ArrayList();
                    h0Var.M(arrayList);
                    break;
                case 1:
                    arrayList = new ArrayList();
                    h0Var.H(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    h0Var.q(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    h0Var.n(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    h0Var.s(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    h0Var.P(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    h0Var.v(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    h0Var.y(arrayList);
                    break;
                case 8:
                case 9:
                case 10:
                case 11:
                default:
                    StringBuilder sbA = p12.a("Type cannot be packed: ");
                    sbA.append(eVar.d.c);
                    throw new IllegalStateException(sbA.toString());
                case 12:
                    arrayList = new ArrayList();
                    h0Var.h(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    h0Var.t(arrayList);
                    ub = (UB) j0.y(i, arrayList, eVar.d.a, ub, m0Var);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    h0Var.d(arrayList);
                    break;
                case 15:
                    arrayList = new ArrayList();
                    h0Var.r(arrayList);
                    break;
                case 16:
                    arrayList = new ArrayList();
                    h0Var.a(arrayList);
                    break;
                case 17:
                    arrayList = new ArrayList();
                    h0Var.f(arrayList);
                    break;
            }
            nVar.o(eVar.d, arrayList);
        } else {
            Object objValueOf = null;
            xw3 xw3Var = dVar.c;
            if (xw3Var != xw3.p) {
                switch (xw3Var.ordinal()) {
                    case 0:
                        objValueOf = Double.valueOf(h0Var.readDouble());
                        break;
                    case 1:
                        objValueOf = Float.valueOf(h0Var.readFloat());
                        break;
                    case 2:
                        objValueOf = Long.valueOf(h0Var.N());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(h0Var.b());
                        break;
                    case 4:
                        objValueOf = Integer.valueOf(h0Var.I());
                        break;
                    case 5:
                        objValueOf = Long.valueOf(h0Var.c());
                        break;
                    case 6:
                        objValueOf = Integer.valueOf(h0Var.j());
                        break;
                    case 7:
                        objValueOf = Boolean.valueOf(h0Var.k());
                        break;
                    case 8:
                        objValueOf = h0Var.z();
                        break;
                    case 9:
                        objValueOf = h0Var.A(eVar.c.getClass(), kVar);
                        break;
                    case 10:
                        objValueOf = h0Var.i(eVar.c.getClass(), kVar);
                        break;
                    case 11:
                        objValueOf = h0Var.G();
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(h0Var.p());
                        break;
                    case 13:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 14:
                        objValueOf = Integer.valueOf(h0Var.K());
                        break;
                    case 15:
                        objValueOf = Long.valueOf(h0Var.m());
                        break;
                    case 16:
                        objValueOf = Integer.valueOf(h0Var.w());
                        break;
                    case 17:
                        objValueOf = Long.valueOf(h0Var.x());
                        break;
                }
            } else {
                int I = h0Var.I();
                if (eVar.d.a.findValueByNumber(I) == null) {
                    return (UB) j0.D(i, I, ub, m0Var);
                }
                objValueOf = Integer.valueOf(I);
            }
            p.d dVar2 = eVar.d;
            if (dVar2.d) {
                nVar.a(dVar2, objValueOf);
            } else {
                int iOrdinal = dVar2.c.ordinal();
                if ((iOrdinal == 9 || iOrdinal == 10) && (objG = nVar.g(eVar.d)) != null) {
                    objValueOf = r.c(objG, objValueOf);
                }
                nVar.o(eVar.d, objValueOf);
            }
        }
        return ub;
    }

    @Override // com.google.protobuf.l
    public final void h(h0 h0Var, Object obj, k kVar, n<p.d> nVar) {
        p.e eVar = (p.e) obj;
        nVar.o(eVar.d, h0Var.i(eVar.c.getClass(), kVar));
    }

    @Override // com.google.protobuf.l
    public final void i(jt jtVar, Object obj, k kVar, n<p.d> nVar) throws InvalidProtocolBufferException {
        p.e eVar = (p.e) obj;
        b0 b0VarBuildPartial = eVar.c.newBuilderForType().buildPartial();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(jtVar.R());
        if (!byteBufferWrap.hasArray()) {
            throw new IllegalArgumentException("Direct buffers not yet supported");
        }
        e.a aVar = new e.a(byteBufferWrap);
        rl2 rl2Var = rl2.c;
        rl2Var.getClass();
        rl2Var.a(b0VarBuildPartial.getClass()).h(b0VarBuildPartial, aVar, kVar);
        nVar.o(eVar.d, b0VarBuildPartial);
        if (aVar.B() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.a();
        }
    }

    @Override // com.google.protobuf.l
    public final void j(o0 o0Var, Map.Entry<?, ?> entry) {
        p.d dVar = (p.d) entry.getKey();
        if (dVar.d) {
            switch (dVar.c.ordinal()) {
                case 0:
                    j0.G(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 1:
                    j0.K(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 2:
                    j0.N(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 3:
                    j0.V(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 4:
                    j0.M(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 5:
                    j0.J(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 6:
                    j0.I(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 7:
                    j0.E(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 8:
                    j0.T(dVar.b, (List) entry.getValue(), o0Var);
                    break;
                case 9:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        j0.L(dVar.b, (List) entry.getValue(), o0Var, rl2.c.a(list.get(0).getClass()));
                        break;
                    }
                    break;
                case 10:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        j0.O(dVar.b, (List) entry.getValue(), o0Var, rl2.c.a(list2.get(0).getClass()));
                        break;
                    }
                    break;
                case 11:
                    j0.F(dVar.b, (List) entry.getValue(), o0Var);
                    break;
                case 12:
                    j0.U(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 13:
                    j0.M(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 14:
                    j0.P(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 15:
                    j0.Q(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 16:
                    j0.R(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
                case 17:
                    j0.S(dVar.b, (List) entry.getValue(), o0Var, dVar.e);
                    break;
            }
        }
        switch (dVar.c.ordinal()) {
            case 0:
                ((i) o0Var).c(dVar.b, ((Double) entry.getValue()).doubleValue());
                break;
            case 1:
                ((i) o0Var).g(dVar.b, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                ((i) o0Var).j(dVar.b, ((Long) entry.getValue()).longValue());
                break;
            case 3:
                ((i) o0Var).r(dVar.b, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((i) o0Var).i(dVar.b, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                ((i) o0Var).f(dVar.b, ((Long) entry.getValue()).longValue());
                break;
            case 6:
                ((i) o0Var).e(dVar.b, ((Integer) entry.getValue()).intValue());
                break;
            case 7:
                ((i) o0Var).a(dVar.b, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 8:
                ((i) o0Var).a.c0(dVar.b, (String) entry.getValue());
                break;
            case 9:
                ((i) o0Var).h(dVar.b, entry.getValue(), rl2.c.a(entry.getValue().getClass()));
                break;
            case 10:
                ((i) o0Var).k(dVar.b, entry.getValue(), rl2.c.a(entry.getValue().getClass()));
                break;
            case 11:
                ((i) o0Var).b(dVar.b, (jt) entry.getValue());
                break;
            case 12:
                ((i) o0Var).q(dVar.b, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                ((i) o0Var).i(dVar.b, ((Integer) entry.getValue()).intValue());
                break;
            case 14:
                ((i) o0Var).m(dVar.b, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                ((i) o0Var).n(dVar.b, ((Long) entry.getValue()).longValue());
                break;
            case 16:
                ((i) o0Var).o(dVar.b, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                ((i) o0Var).p(dVar.b, ((Long) entry.getValue()).longValue());
                break;
        }
    }
}
