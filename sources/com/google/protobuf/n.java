package com.google.protobuf;

import com.google.protobuf.b0;
import com.google.protobuf.n.a;
import com.google.protobuf.p;
import com.google.protobuf.r;
import com.google.protobuf.s;
import defpackage.jt;
import defpackage.xw3;
import defpackage.yw3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class n<T extends a<T>> {
    public static final n d = new n(true);
    public final l0<T, Object> a;
    public boolean b;
    public boolean c;

    public interface a<T extends a<T>> extends Comparable<T> {
        xw3 E();

        yw3 K0();

        boolean M0();

        b0.a N(b0.a aVar, b0 b0Var);

        boolean g();

        int getNumber();
    }

    public n() {
        int i = l0.g;
        this.a = new k0(16);
    }

    public static Object c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int d(xw3 xw3Var, int i, Object obj) {
        int iG = CodedOutputStream.G(i);
        if (xw3Var == xw3.l) {
            iG *= 2;
        }
        return e(xw3Var, obj) + iG;
    }

    public static int e(xw3 xw3Var, Object obj) {
        switch (xw3Var.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                Logger logger = CodedOutputStream.c;
                return 8;
            case 1:
                ((Float) obj).floatValue();
                Logger logger2 = CodedOutputStream.c;
                return 4;
            case 2:
                return CodedOutputStream.K(((Long) obj).longValue());
            case 3:
                return CodedOutputStream.K(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.v(((Integer) obj).intValue());
            case 5:
                ((Long) obj).longValue();
                Logger logger3 = CodedOutputStream.c;
                return 8;
            case 6:
                ((Integer) obj).intValue();
                Logger logger4 = CodedOutputStream.c;
                return 4;
            case 7:
                ((Boolean) obj).booleanValue();
                Logger logger5 = CodedOutputStream.c;
                return 1;
            case 8:
                return obj instanceof jt ? CodedOutputStream.n((jt) obj) : CodedOutputStream.F((String) obj);
            case 9:
                Logger logger6 = CodedOutputStream.c;
                return ((b0) obj).getSerializedSize();
            case 10:
                if (obj instanceof s) {
                    return CodedOutputStream.x((s) obj);
                }
                Logger logger7 = CodedOutputStream.c;
                int serializedSize = ((b0) obj).getSerializedSize();
                return CodedOutputStream.I(serializedSize) + serializedSize;
            case 11:
                if (obj instanceof jt) {
                    return CodedOutputStream.n((jt) obj);
                }
                Logger logger8 = CodedOutputStream.c;
                int length = ((byte[]) obj).length;
                return CodedOutputStream.I(length) + length;
            case 12:
                return CodedOutputStream.I(((Integer) obj).intValue());
            case 13:
                return obj instanceof r.c ? CodedOutputStream.v(((r.c) obj).getNumber()) : CodedOutputStream.v(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).intValue();
                Logger logger9 = CodedOutputStream.c;
                return 4;
            case 15:
                ((Long) obj).longValue();
                Logger logger10 = CodedOutputStream.c;
                return 8;
            case 16:
                return CodedOutputStream.B(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.D(((Long) obj).longValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(a<?> aVar, Object obj) {
        xw3 xw3VarE = aVar.E();
        int number = aVar.getNumber();
        if (!aVar.g()) {
            return d(xw3VarE, number, obj);
        }
        int iD = 0;
        if (!aVar.M0()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iD += d(xw3VarE, number, it.next());
            }
            return iD;
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iD += e(xw3VarE, it2.next());
        }
        return CodedOutputStream.I(iD) + CodedOutputStream.G(number) + iD;
    }

    public static <T extends a<T>> boolean k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.K0() == yw3.MESSAGE) {
            if (key.g()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((b0) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof b0)) {
                    if (value instanceof s) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((b0) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void q(CodedOutputStream codedOutputStream, xw3 xw3Var, int i, Object obj) {
        if (xw3Var == xw3.l) {
            codedOutputStream.e0(i, 3);
            ((b0) obj).writeTo(codedOutputStream);
            codedOutputStream.e0(i, 4);
            return;
        }
        codedOutputStream.e0(i, xw3Var.b);
        switch (xw3Var.ordinal()) {
            case 0:
                codedOutputStream.V(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                codedOutputStream.T(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                codedOutputStream.i0(((Long) obj).longValue());
                break;
            case 3:
                codedOutputStream.i0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.X(((Integer) obj).intValue());
                break;
            case 5:
                codedOutputStream.V(((Long) obj).longValue());
                break;
            case 6:
                codedOutputStream.T(((Integer) obj).intValue());
                break;
            case 7:
                codedOutputStream.N(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof jt)) {
                    codedOutputStream.d0((String) obj);
                } else {
                    codedOutputStream.R((jt) obj);
                }
                break;
            case 9:
                ((b0) obj).writeTo(codedOutputStream);
                break;
            case 10:
                codedOutputStream.Z((b0) obj);
                break;
            case 11:
                if (!(obj instanceof jt)) {
                    byte[] bArr = (byte[]) obj;
                    codedOutputStream.P(bArr, bArr.length);
                } else {
                    codedOutputStream.R((jt) obj);
                }
                break;
            case 12:
                codedOutputStream.g0(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof r.c)) {
                    codedOutputStream.X(((Integer) obj).intValue());
                } else {
                    codedOutputStream.X(((r.c) obj).getNumber());
                }
                break;
            case 14:
                codedOutputStream.T(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.V(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                codedOutputStream.g0((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                codedOutputStream.i0(CodedOutputStream.L(((Long) obj).longValue()));
                break;
        }
    }

    public final void a(T t, Object obj) {
        List arrayList;
        if (!((p.d) t).d) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        p(((p.d) t).c, obj);
        Object objG = g(t);
        if (objG == null) {
            arrayList = new ArrayList();
            this.a.put(t, arrayList);
        } else {
            arrayList = (List) objG;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final n<T> clone() {
        n<T> nVar = new n<>();
        for (int i = 0; i < this.a.d(); i++) {
            Map.Entry<K, Object> entryC = this.a.c(i);
            nVar.o((a) entryC.getKey(), entryC.getValue());
        }
        Iterator it = this.a.e().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            nVar.o((a) entry.getKey(), entry.getValue());
        }
        nVar.c = this.c;
        return nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            return this.a.equals(((n) obj).a);
        }
        return false;
    }

    public final Object g(T t) {
        Object obj = this.a.get(t);
        return obj instanceof s ? ((s) obj).a(null) : obj;
    }

    public final int h(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.K0() != yw3.MESSAGE || key.g() || key.M0()) {
            return f(key, value);
        }
        if (value instanceof s) {
            int number = entry.getKey().getNumber();
            return CodedOutputStream.x((s) value) + CodedOutputStream.G(3) + CodedOutputStream.H(2, number) + (CodedOutputStream.G(1) * 2);
        }
        int number2 = entry.getKey().getNumber();
        int iH = CodedOutputStream.H(2, number2) + (CodedOutputStream.G(1) * 2);
        int iG = CodedOutputStream.G(3);
        int serializedSize = ((b0) value).getSerializedSize();
        return CodedOutputStream.I(serializedSize) + serializedSize + iG + iH;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final boolean i() {
        return this.a.isEmpty();
    }

    public final boolean j() {
        for (int i = 0; i < this.a.d(); i++) {
            if (!k(this.a.c(i))) {
                return false;
            }
        }
        Iterator it = this.a.e().iterator();
        while (it.hasNext()) {
            if (!k((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<T, Object>> l() {
        return this.c ? new s.c(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public final void m() {
        if (this.b) {
            return;
        }
        this.a.g();
        this.b = true;
    }

    public final void n(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof s) {
            value = ((s) value).a(null);
        }
        if (key.g()) {
            Object objG = g(key);
            if (objG == null) {
                objG = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objG).add(c(it.next()));
            }
            this.a.put(key, objG);
            return;
        }
        if (key.K0() != yw3.MESSAGE) {
            this.a.put(key, c(value));
            return;
        }
        Object objG2 = g(key);
        if (objG2 == null) {
            this.a.put(key, c(value));
        } else {
            this.a.put(key, key.N(((b0) objG2).toBuilder(), (b0) value).build());
        }
    }

    public final void o(T t, Object obj) {
        if (!t.g()) {
            p(t.E(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                p(t.E(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof s) {
            this.c = true;
        }
        this.a.put(t, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(defpackage.xw3 r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.nio.charset.Charset r0 = com.google.protobuf.r.a
            r4.getClass()
            yw3 r3 = r3.a
            int r3 = r3.ordinal()
            r0 = 1
            r1 = 0
            switch(r3) {
                case 0: goto L3e;
                case 1: goto L3b;
                case 2: goto L38;
                case 3: goto L35;
                case 4: goto L32;
                case 5: goto L2f;
                case 6: goto L23;
                case 7: goto L1a;
                case 8: goto L11;
                default: goto L10;
            }
        L10:
            goto L40
        L11:
            boolean r3 = r4 instanceof com.google.protobuf.b0
            if (r3 != 0) goto L2d
            boolean r3 = r4 instanceof com.google.protobuf.s
            if (r3 == 0) goto L2c
            goto L2d
        L1a:
            boolean r3 = r4 instanceof java.lang.Integer
            if (r3 != 0) goto L2d
            boolean r3 = r4 instanceof com.google.protobuf.r.c
            if (r3 == 0) goto L2c
            goto L2d
        L23:
            boolean r3 = r4 instanceof defpackage.jt
            if (r3 != 0) goto L2d
            boolean r3 = r4 instanceof byte[]
            if (r3 == 0) goto L2c
            goto L2d
        L2c:
            r0 = 0
        L2d:
            r1 = r0
            goto L40
        L2f:
            boolean r1 = r4 instanceof java.lang.String
            goto L40
        L32:
            boolean r1 = r4 instanceof java.lang.Boolean
            goto L40
        L35:
            boolean r1 = r4 instanceof java.lang.Double
            goto L40
        L38:
            boolean r1 = r4 instanceof java.lang.Float
            goto L40
        L3b:
            boolean r1 = r4 instanceof java.lang.Long
            goto L40
        L3e:
            boolean r1 = r4 instanceof java.lang.Integer
        L40:
            if (r1 == 0) goto L43
            return
        L43:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Wrong object type used with protocol message reflection."
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.n.p(xw3, java.lang.Object):void");
    }

    public n(boolean z) {
        int i = l0.g;
        this.a = new k0(0);
        m();
        m();
    }
}
