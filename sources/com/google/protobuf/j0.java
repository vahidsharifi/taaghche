package com.google.protobuf;

import com.google.protobuf.n;
import com.google.protobuf.r;
import defpackage.jq1;
import defpackage.jt;
import defpackage.pq3;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class j0 {
    public static final Class<?> a;
    public static final m0<?, ?> b;
    public static final m0<?, ?> c;
    public static final m0<?, ?> d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = A(false);
        c = A(true);
        d = new pq3();
    }

    public static m0<?, ?> A(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (m0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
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
    public static <T, FT extends n.a<FT>> void B(l<FT> lVar, T t, T t2) {
        n<T> nVarC = lVar.c(t2);
        if (nVarC.i()) {
            return;
        }
        n<T> nVarD = lVar.d(t);
        nVarD.getClass();
        for (int i = 0; i < nVarC.a.d(); i++) {
            nVarD.n(nVarC.a.c(i));
        }
        Iterator<T> it = nVarC.a.e().iterator();
        while (it.hasNext()) {
            nVarD.n((Map.Entry) it.next());
        }
    }

    public static boolean C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static <UT, UB> UB D(int i, int i2, UB ub, m0<UT, UB> m0Var) {
        if (ub == null) {
            ub = m0Var.m();
        }
        m0Var.e(ub, i, i2);
        return ub;
    }

    public static void E(int i, List<Boolean> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.O(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).booleanValue();
            Logger logger = CodedOutputStream.c;
            i3++;
        }
        iVar.a.g0(i3);
        while (i2 < list.size()) {
            iVar.a.N(list.get(i2).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void F(int i, List<jt> list, o0 o0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            iVar.a.Q(i, list.get(i2));
        }
    }

    public static void G(int i, List<Double> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                CodedOutputStream codedOutputStream = iVar.a;
                double dDoubleValue = list.get(i2).doubleValue();
                codedOutputStream.getClass();
                codedOutputStream.U(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).doubleValue();
            Logger logger = CodedOutputStream.c;
            i3 += 8;
        }
        iVar.a.g0(i3);
        while (i2 < list.size()) {
            CodedOutputStream codedOutputStream2 = iVar.a;
            double dDoubleValue2 = list.get(i2).doubleValue();
            codedOutputStream2.getClass();
            codedOutputStream2.V(Double.doubleToRawLongBits(dDoubleValue2));
            i2++;
        }
    }

    public static void H(int i, List<Integer> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.W(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iV += CodedOutputStream.v(list.get(i3).intValue());
        }
        iVar.a.g0(iV);
        while (i2 < list.size()) {
            iVar.a.X(list.get(i2).intValue());
            i2++;
        }
    }

    public static void I(int i, List<Integer> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.S(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            Logger logger = CodedOutputStream.c;
            i3 += 4;
        }
        iVar.a.g0(i3);
        while (i2 < list.size()) {
            iVar.a.T(list.get(i2).intValue());
            i2++;
        }
    }

    public static void J(int i, List<Long> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.U(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            Logger logger = CodedOutputStream.c;
            i3 += 8;
        }
        iVar.a.g0(i3);
        while (i2 < list.size()) {
            iVar.a.V(list.get(i2).longValue());
            i2++;
        }
    }

    public static void K(int i, List<Float> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                CodedOutputStream codedOutputStream = iVar.a;
                float fFloatValue = list.get(i2).floatValue();
                codedOutputStream.getClass();
                codedOutputStream.S(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).floatValue();
            Logger logger = CodedOutputStream.c;
            i3 += 4;
        }
        iVar.a.g0(i3);
        while (i2 < list.size()) {
            CodedOutputStream codedOutputStream2 = iVar.a;
            float fFloatValue2 = list.get(i2).floatValue();
            codedOutputStream2.getClass();
            codedOutputStream2.T(Float.floatToRawIntBits(fFloatValue2));
            i2++;
        }
    }

    public static void L(int i, List<?> list, o0 o0Var, i0 i0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            iVar.h(i, list.get(i2), i0Var);
        }
    }

    public static void M(int i, List<Integer> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.W(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iV += CodedOutputStream.v(list.get(i3).intValue());
        }
        iVar.a.g0(iV);
        while (i2 < list.size()) {
            iVar.a.X(list.get(i2).intValue());
            i2++;
        }
    }

    public static void N(int i, List<Long> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.h0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iK += CodedOutputStream.K(list.get(i3).longValue());
        }
        iVar.a.g0(iK);
        while (i2 < list.size()) {
            iVar.a.i0(list.get(i2).longValue());
            i2++;
        }
    }

    public static void O(int i, List<?> list, o0 o0Var, i0 i0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            iVar.k(i, list.get(i2), i0Var);
        }
    }

    public static void P(int i, List<Integer> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.S(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            Logger logger = CodedOutputStream.c;
            i3 += 4;
        }
        iVar.a.g0(i3);
        while (i2 < list.size()) {
            iVar.a.T(list.get(i2).intValue());
            i2++;
        }
    }

    public static void Q(int i, List<Long> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.U(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            Logger logger = CodedOutputStream.c;
            i3 += 8;
        }
        iVar.a.g0(i3);
        while (i2 < list.size()) {
            iVar.a.V(list.get(i2).longValue());
            i2++;
        }
    }

    public static void R(int i, List<Integer> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                CodedOutputStream codedOutputStream = iVar.a;
                int iIntValue = list.get(i2).intValue();
                codedOutputStream.f0(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += CodedOutputStream.B(list.get(i3).intValue());
        }
        iVar.a.g0(iB);
        while (i2 < list.size()) {
            CodedOutputStream codedOutputStream2 = iVar.a;
            int iIntValue2 = list.get(i2).intValue();
            codedOutputStream2.g0((iIntValue2 >> 31) ^ (iIntValue2 << 1));
            i2++;
        }
    }

    public static void S(int i, List<Long> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.h0(i, CodedOutputStream.L(list.get(i2).longValue()));
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD += CodedOutputStream.D(list.get(i3).longValue());
        }
        iVar.a.g0(iD);
        while (i2 < list.size()) {
            iVar.a.i0(CodedOutputStream.L(list.get(i2).longValue()));
            i2++;
        }
    }

    public static void T(int i, List<String> list, o0 o0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!(list instanceof jq1)) {
            while (i2 < list.size()) {
                iVar.a.c0(i, list.get(i2));
                i2++;
            }
            return;
        }
        jq1 jq1Var = (jq1) list;
        while (i2 < list.size()) {
            Object raw = jq1Var.getRaw(i2);
            if (raw instanceof String) {
                iVar.a.c0(i, (String) raw);
            } else {
                iVar.a.Q(i, (jt) raw);
            }
            i2++;
        }
    }

    public static void U(int i, List<Integer> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.f0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int I = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            I += CodedOutputStream.I(list.get(i3).intValue());
        }
        iVar.a.g0(I);
        while (i2 < list.size()) {
            iVar.a.g0(list.get(i2).intValue());
            i2++;
        }
    }

    public static void V(int i, List<Long> list, o0 o0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i iVar = (i) o0Var;
        iVar.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                iVar.a.h0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        iVar.a.e0(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iK += CodedOutputStream.K(list.get(i3).longValue());
        }
        iVar.a.g0(iK);
        while (i2 < list.size()) {
            iVar.a.i0(list.get(i2).longValue());
            i2++;
        }
    }

    public static int a(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return CodedOutputStream.l(i) * size;
    }

    public static int b(int i, List<jt> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = CodedOutputStream.G(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iG += CodedOutputStream.n(list.get(i2));
        }
        return iG;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.G(i) * size) + d(list);
    }

    public static int d(List<Integer> list) {
        int iV;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof q) {
            q qVar = (q) list;
            iV = 0;
            while (i < size) {
                iV += CodedOutputStream.v(qVar.d(i));
                i++;
            }
        } else {
            iV = 0;
            while (i < size) {
                iV += CodedOutputStream.v(list.get(i).intValue());
                i++;
            }
        }
        return iV;
    }

    public static int e(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return CodedOutputStream.q(i) * size;
    }

    public static int f(List<?> list) {
        return list.size() * 4;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return CodedOutputStream.r(i) * size;
    }

    public static int h(List<?> list) {
        return list.size() * 8;
    }

    public static int i(int i, List<b0> list, i0 i0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iT += CodedOutputStream.t(i, list.get(i2), i0Var);
        }
        return iT;
    }

    public static int j(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.G(i) * size) + k(list);
    }

    public static int k(List<Integer> list) {
        int iV;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof q) {
            q qVar = (q) list;
            iV = 0;
            while (i < size) {
                iV += CodedOutputStream.v(qVar.d(i));
                i++;
            }
        } else {
            iV = 0;
            while (i < size) {
                iV += CodedOutputStream.v(list.get(i).intValue());
                i++;
            }
        }
        return iV;
    }

    public static int l(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (CodedOutputStream.G(i) * list.size()) + m(list);
    }

    public static int m(List<Long> list) {
        int iK;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iK = 0;
            while (i < size) {
                iK += CodedOutputStream.K(wVar.d(i));
                i++;
            }
        } else {
            iK = 0;
            while (i < size) {
                iK += CodedOutputStream.K(list.get(i).longValue());
                i++;
            }
        }
        return iK;
    }

    public static int n(int i, Object obj, i0 i0Var) {
        if (obj instanceof t) {
            return CodedOutputStream.x((t) obj) + CodedOutputStream.G(i);
        }
        int iG = CodedOutputStream.G(i);
        int serializedSize = ((a) ((b0) obj)).getSerializedSize(i0Var);
        return CodedOutputStream.I(serializedSize) + serializedSize + iG;
    }

    public static int o(int i, List<?> list, i0 i0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = CodedOutputStream.G(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof t) {
                iG = CodedOutputStream.x((t) obj) + iG;
            } else {
                int serializedSize = ((a) ((b0) obj)).getSerializedSize(i0Var);
                iG = CodedOutputStream.I(serializedSize) + serializedSize + iG;
            }
        }
        return iG;
    }

    public static int p(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.G(i) * size) + q(list);
    }

    public static int q(List<Integer> list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof q) {
            q qVar = (q) list;
            iB = 0;
            while (i < size) {
                iB += CodedOutputStream.B(qVar.d(i));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                iB += CodedOutputStream.B(list.get(i).intValue());
                i++;
            }
        }
        return iB;
    }

    public static int r(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.G(i) * size) + s(list);
    }

    public static int s(List<Long> list) {
        int iD;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iD = 0;
            while (i < size) {
                iD += CodedOutputStream.D(wVar.d(i));
                i++;
            }
        } else {
            iD = 0;
            while (i < size) {
                iD += CodedOutputStream.D(list.get(i).longValue());
                i++;
            }
        }
        return iD;
    }

    public static int t(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iG = CodedOutputStream.G(i) * size;
        if (list instanceof jq1) {
            jq1 jq1Var = (jq1) list;
            while (i2 < size) {
                Object raw = jq1Var.getRaw(i2);
                iG = (raw instanceof jt ? CodedOutputStream.n((jt) raw) : CodedOutputStream.F((String) raw)) + iG;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iG = (obj instanceof jt ? CodedOutputStream.n((jt) obj) : CodedOutputStream.F((String) obj)) + iG;
                i2++;
            }
        }
        return iG;
    }

    public static int u(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.G(i) * size) + v(list);
    }

    public static int v(List<Integer> list) {
        int I;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof q) {
            q qVar = (q) list;
            I = 0;
            while (i < size) {
                I += CodedOutputStream.I(qVar.d(i));
                i++;
            }
        } else {
            I = 0;
            while (i < size) {
                I += CodedOutputStream.I(list.get(i).intValue());
                i++;
            }
        }
        return I;
    }

    public static int w(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (CodedOutputStream.G(i) * size) + x(list);
    }

    public static int x(List<Long> list) {
        int iK;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iK = 0;
            while (i < size) {
                iK += CodedOutputStream.K(wVar.d(i));
                i++;
            }
        } else {
            iK = 0;
            while (i < size) {
                iK += CodedOutputStream.K(list.get(i).longValue());
                i++;
            }
        }
        return iK;
    }

    public static <UT, UB> UB y(int i, List<Integer> list, r.d<?> dVar, UB ub, m0<UT, UB> m0Var) {
        if (dVar == null) {
            return ub;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iIntValue = list.get(i3).intValue();
            if (dVar.findValueByNumber(iIntValue) != null) {
                if (i3 != i2) {
                    list.set(i2, Integer.valueOf(iIntValue));
                }
                i2++;
            } else {
                ub = (UB) D(i, iIntValue, ub, m0Var);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return ub;
    }

    public static <UT, UB> UB z(int i, List<Integer> list, r.e eVar, UB ub, m0<UT, UB> m0Var) {
        if (eVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (eVar.isInRange(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) D(i, iIntValue, ub, m0Var);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!eVar.isInRange(iIntValue2)) {
                    ub = (UB) D(i, iIntValue2, ub, m0Var);
                    it.remove();
                }
            }
        }
        return ub;
    }
}
