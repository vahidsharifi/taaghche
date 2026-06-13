package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class ha3<T> extends k0<ja3> implements v52<T>, wu<T>, b51<T> {
    public final int e;
    public final int f;
    public final gs g;
    public Object[] h;
    public long i;
    public long j;
    public int k;
    public int l;

    public static final class a implements ul0 {
        public final ha3<?> a;
        public long b;
        public final Object c;
        public final x90<jq3> d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ha3<?> ha3Var, long j, Object obj, x90<? super jq3> x90Var) {
            this.a = ha3Var;
            this.b = j;
            this.c = obj;
            this.d = x90Var;
        }

        @Override // defpackage.ul0
        public final void dispose() {
            ha3<?> ha3Var = this.a;
            synchronized (ha3Var) {
                if (this.b < ha3Var.p()) {
                    return;
                }
                Object[] objArr = ha3Var.h;
                kb.c(objArr);
                int i = (int) this.b;
                if (objArr[(objArr.length - 1) & i] != this) {
                    return;
                }
                objArr[i & (objArr.length - 1)] = ia3.a;
                ha3Var.j();
            }
        }
    }

    @ie0(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {373, 380, 383}, m = "collect$suspendImpl")
    public static final class b extends z90 {
        public ha3 a;
        public vz0 b;
        public ja3 c;
        public um1 d;
        public /* synthetic */ Object e;
        public final /* synthetic */ ha3<T> f;
        public int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ha3<T> ha3Var, x90<? super b> x90Var) {
            super(x90Var);
            this.f = ha3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return ha3.k(this.f, null, this);
        }
    }

    public ha3(int i, int i2, gs gsVar) {
        this.e = i;
        this.f = i2;
        this.g = gsVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object k(defpackage.ha3 r8, defpackage.vz0 r9, defpackage.x90 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof ha3.b
            if (r0 == 0) goto L13
            r0 = r10
            ha3$b r0 = (ha3.b) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ha3$b r0 = new ha3$b
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.e
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L56
            if (r2 == r5) goto L44
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            goto L32
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            um1 r8 = r0.d
            ja3 r9 = r0.c
            vz0 r2 = r0.b
            ha3 r5 = r0.a
            defpackage.jk2.r(r10)     // Catch: java.lang.Throwable -> L3e
            goto L89
        L3e:
            r8 = move-exception
        L3f:
            r10 = r9
            r9 = r8
            r8 = r5
            goto Lbc
        L44:
            ja3 r9 = r0.c
            vz0 r8 = r0.b
            ha3 r2 = r0.a
            defpackage.jk2.r(r10)     // Catch: java.lang.Throwable -> L50
            r10 = r8
            r8 = r2
            goto L7a
        L50:
            r8 = move-exception
            r10 = r9
            r9 = r8
            r8 = r2
            goto Lbc
        L56:
            defpackage.jk2.r(r10)
            l0 r10 = r8.d()
            ja3 r10 = (defpackage.ja3) r10
            boolean r2 = r9 instanceof defpackage.qg3     // Catch: java.lang.Throwable -> L75
            if (r2 == 0) goto L77
            r2 = r9
            qg3 r2 = (defpackage.qg3) r2     // Catch: java.lang.Throwable -> L75
            r0.a = r8     // Catch: java.lang.Throwable -> L75
            r0.b = r9     // Catch: java.lang.Throwable -> L75
            r0.c = r10     // Catch: java.lang.Throwable -> L75
            r0.g = r5     // Catch: java.lang.Throwable -> L75
            java.lang.Object r2 = r2.b(r0)     // Catch: java.lang.Throwable -> L75
            if (r2 != r1) goto L77
            return r1
        L75:
            r9 = move-exception
            goto Lbc
        L77:
            r7 = r10
            r10 = r9
            r9 = r7
        L7a:
            qa0 r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lb8
            um1$b r5 = um1.b.a     // Catch: java.lang.Throwable -> Lb8
            qa0$a r2 = r2.get(r5)     // Catch: java.lang.Throwable -> Lb8
            um1 r2 = (defpackage.um1) r2     // Catch: java.lang.Throwable -> Lb8
            r5 = r8
            r8 = r2
            r2 = r10
        L89:
            java.lang.Object r10 = r5.t(r9)     // Catch: java.lang.Throwable -> L3e
            di3 r6 = defpackage.ia3.a     // Catch: java.lang.Throwable -> L3e
            if (r10 != r6) goto La2
            r0.a = r5     // Catch: java.lang.Throwable -> L3e
            r0.b = r2     // Catch: java.lang.Throwable -> L3e
            r0.c = r9     // Catch: java.lang.Throwable -> L3e
            r0.d = r8     // Catch: java.lang.Throwable -> L3e
            r0.g = r4     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r10 = r5.i(r9, r0)     // Catch: java.lang.Throwable -> L3e
            if (r10 != r1) goto L89
            return r1
        La2:
            if (r8 == 0) goto La7
            defpackage.l.f(r8)     // Catch: java.lang.Throwable -> L3e
        La7:
            r0.a = r5     // Catch: java.lang.Throwable -> L3e
            r0.b = r2     // Catch: java.lang.Throwable -> L3e
            r0.c = r9     // Catch: java.lang.Throwable -> L3e
            r0.d = r8     // Catch: java.lang.Throwable -> L3e
            r0.g = r3     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L3e
            if (r10 != r1) goto L89
            return r1
        Lb8:
            r10 = move-exception
            r5 = r8
            r8 = r10
            goto L3f
        Lbc:
            r8.h(r10)
            goto Lc1
        Lc0:
            throw r9
        Lc1:
            goto Lc0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha3.k(ha3, vz0, x90):java.lang.Object");
    }

    @Override // defpackage.v52
    public final void a() {
        synchronized (this) {
            u(o(), this.j, o(), p() + ((long) this.k) + ((long) this.l));
        }
    }

    @Override // defpackage.b51
    public final tz0<T> b(qa0 qa0Var, int i, gs gsVar) {
        return ia3.d(this, qa0Var, i, gsVar);
    }

    @Override // defpackage.v52
    public final boolean c(T t) {
        int i;
        boolean z;
        x90<jq3>[] x90VarArrN = t81.a;
        synchronized (this) {
            if (r(t)) {
                x90VarArrN = n(x90VarArrN);
                z = true;
            } else {
                z = false;
            }
        }
        for (x90<jq3> x90Var : x90VarArrN) {
            if (x90Var != null) {
                x90Var.resumeWith(jq3.a);
            }
        }
        return z;
    }

    @Override // defpackage.ga3, defpackage.tz0
    public final Object collect(vz0<? super T> vz0Var, x90<?> x90Var) {
        return k(this, vz0Var, x90Var);
    }

    @Override // defpackage.k0
    public final l0 e() {
        return new ja3();
    }

    @Override // defpackage.v52, defpackage.vz0
    public final Object emit(T t, x90<? super jq3> x90Var) {
        x90<jq3>[] x90VarArrN;
        a aVar;
        if (c(t)) {
            return jq3.a;
        }
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        x90<jq3>[] x90VarArrN2 = t81.a;
        synchronized (this) {
            if (r(t)) {
                uuVar.resumeWith(jq3.a);
                x90VarArrN = n(x90VarArrN2);
                aVar = null;
            } else {
                a aVar2 = new a(this, ((long) (this.k + this.l)) + p(), t, uuVar);
                m(aVar2);
                this.l++;
                if (this.f == 0) {
                    x90VarArrN2 = n(x90VarArrN2);
                }
                x90VarArrN = x90VarArrN2;
                aVar = aVar2;
            }
        }
        if (aVar != null) {
            l80.f(uuVar, aVar);
        }
        for (x90<jq3> x90Var2 : x90VarArrN) {
            if (x90Var2 != null) {
                x90Var2.resumeWith(jq3.a);
            }
        }
        Object objT = uuVar.t();
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        if (objT != ya0Var) {
            objT = jq3.a;
        }
        return objT == ya0Var ? objT : jq3.a;
    }

    @Override // defpackage.k0
    public final l0[] f() {
        return new ja3[2];
    }

    public final Object i(ja3 ja3Var, x90<? super jq3> x90Var) {
        jq3 jq3Var;
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        synchronized (this) {
            if (s(ja3Var) < 0) {
                ja3Var.b = uuVar;
            } else {
                uuVar.resumeWith(jq3.a);
            }
            jq3Var = jq3.a;
        }
        Object objT = uuVar.t();
        return objT == ya0.COROUTINE_SUSPENDED ? objT : jq3Var;
    }

    public final void j() {
        if (this.f != 0 || this.l > 1) {
            Object[] objArr = this.h;
            kb.c(objArr);
            while (this.l > 0) {
                long jP = p();
                int i = this.k;
                int i2 = this.l;
                if (objArr[(objArr.length - 1) & ((int) ((jP + ((long) (i + i2))) - 1))] != ia3.a) {
                    return;
                }
                this.l = i2 - 1;
                objArr[(objArr.length - 1) & ((int) (p() + ((long) (this.k + this.l))))] = null;
            }
        }
    }

    public final void l() {
        Object[] objArr;
        Object[] objArr2 = this.h;
        kb.c(objArr2);
        objArr2[(objArr2.length - 1) & ((int) p())] = null;
        this.k--;
        long jP = p() + 1;
        if (this.i < jP) {
            this.i = jP;
        }
        if (this.j < jP) {
            if (this.b != 0 && (objArr = this.a) != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        ja3 ja3Var = (ja3) obj;
                        long j = ja3Var.a;
                        if (j >= 0 && j < jP) {
                            ja3Var.a = jP;
                        }
                    }
                }
            }
            this.j = jP;
        }
    }

    public final void m(Object obj) {
        int i = this.k + this.l;
        Object[] objArrQ = this.h;
        if (objArrQ == null) {
            objArrQ = q(null, 0, 2);
        } else if (i >= objArrQ.length) {
            objArrQ = q(objArrQ, i, objArrQ.length * 2);
        }
        objArrQ[((int) (p() + ((long) i))) & (objArrQ.length - 1)] = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [x90<jq3>[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final x90<jq3>[] n(x90<jq3>[] x90VarArr) {
        Object[] objArr;
        ja3 ja3Var;
        x90<? super jq3> x90Var;
        int length = x90VarArr.length;
        if (this.b != 0 && (objArr = this.a) != null) {
            int i = 0;
            int length2 = objArr.length;
            x90VarArr = x90VarArr;
            while (i < length2) {
                Object obj = objArr[i];
                if (obj != null && (x90Var = (ja3Var = (ja3) obj).b) != null && s(ja3Var) >= 0) {
                    int length3 = x90VarArr.length;
                    x90VarArr = x90VarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) x90VarArr, Math.max(2, x90VarArr.length * 2));
                        kb.e(objArrCopyOf, "copyOf(this, newSize)");
                        x90VarArr = objArrCopyOf;
                    }
                    ((x90[]) x90VarArr)[length] = x90Var;
                    ja3Var.b = null;
                    length++;
                }
                i++;
                x90VarArr = x90VarArr;
            }
        }
        return (x90[]) x90VarArr;
    }

    public final long o() {
        return p() + ((long) this.k);
    }

    public final long p() {
        return Math.min(this.j, this.i);
    }

    public final Object[] q(Object[] objArr, int i, int i2) {
        if (!(i2 > 0)) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i2];
        this.h = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jP = p();
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = (int) (((long) i3) + jP);
            objArr2[i4 & (i2 - 1)] = objArr[(objArr.length - 1) & i4];
        }
        return objArr2;
    }

    public final boolean r(T t) {
        if (this.b == 0) {
            if (this.e != 0) {
                m(t);
                int i = this.k + 1;
                this.k = i;
                if (i > this.e) {
                    l();
                }
                this.j = p() + ((long) this.k);
            }
            return true;
        }
        if (this.k >= this.f && this.j <= this.i) {
            int iOrdinal = this.g.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 2) {
                return true;
            }
        }
        m(t);
        int i2 = this.k + 1;
        this.k = i2;
        if (i2 > this.f) {
            l();
        }
        long jP = p() + ((long) this.k);
        long j = this.i;
        if (((int) (jP - j)) > this.e) {
            u(j + 1, this.j, o(), ((long) this.l) + p() + ((long) this.k));
        }
        return true;
    }

    public final long s(ja3 ja3Var) {
        long j = ja3Var.a;
        if (j < o()) {
            return j;
        }
        if (this.f <= 0 && j <= p() && this.l != 0) {
            return j;
        }
        return -1L;
    }

    public final Object t(ja3 ja3Var) {
        Object obj;
        x90<jq3>[] x90VarArrV = t81.a;
        synchronized (this) {
            long jS = s(ja3Var);
            if (jS < 0) {
                obj = ia3.a;
            } else {
                long j = ja3Var.a;
                Object[] objArr = this.h;
                kb.c(objArr);
                Object obj2 = objArr[((int) jS) & (objArr.length - 1)];
                if (obj2 instanceof a) {
                    obj2 = ((a) obj2).c;
                }
                ja3Var.a = jS + 1;
                Object obj3 = obj2;
                x90VarArrV = v(j);
                obj = obj3;
            }
        }
        for (x90<jq3> x90Var : x90VarArrV) {
            if (x90Var != null) {
                x90Var.resumeWith(jq3.a);
            }
        }
        return obj;
    }

    public final void u(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jP = p(); jP < jMin; jP++) {
            Object[] objArr = this.h;
            kb.c(objArr);
            objArr[((int) jP) & (objArr.length - 1)] = null;
        }
        this.i = j;
        this.j = j2;
        this.k = (int) (j3 - jMin);
        this.l = (int) (j4 - j3);
    }

    public final x90<jq3>[] v(long j) {
        long j2;
        long j3;
        long j4;
        Object[] objArr;
        if (j > this.j) {
            return t81.a;
        }
        long jP = p();
        long j5 = ((long) this.k) + jP;
        if (this.f == 0 && this.l > 0) {
            j5++;
        }
        if (this.b != 0 && (objArr = this.a) != null) {
            for (Object obj : objArr) {
                if (obj != null) {
                    long j6 = ((ja3) obj).a;
                    if (j6 >= 0 && j6 < j5) {
                        j5 = j6;
                    }
                }
            }
        }
        if (j5 <= this.j) {
            return t81.a;
        }
        long jO = o();
        int iMin = this.b > 0 ? Math.min(this.l, this.f - ((int) (jO - j5))) : this.l;
        x90<jq3>[] x90VarArr = t81.a;
        long j7 = ((long) this.l) + jO;
        if (iMin > 0) {
            x90VarArr = new x90[iMin];
            Object[] objArr2 = this.h;
            kb.c(objArr2);
            long j8 = jO;
            int i = 0;
            while (true) {
                if (jO >= j7) {
                    j2 = j5;
                    j3 = j7;
                    break;
                }
                int i2 = (int) jO;
                j2 = j5;
                Object obj2 = objArr2[(objArr2.length - 1) & i2];
                di3 di3Var = ia3.a;
                if (obj2 == di3Var) {
                    j3 = j7;
                    j4 = 1;
                } else {
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    }
                    a aVar = (a) obj2;
                    j3 = j7;
                    int i3 = i + 1;
                    x90VarArr[i] = aVar.d;
                    objArr2[i2 & (objArr2.length - 1)] = di3Var;
                    objArr2[((int) j8) & (objArr2.length - 1)] = aVar.c;
                    j4 = 1;
                    j8++;
                    if (i3 >= iMin) {
                        break;
                    }
                    i = i3;
                }
                jO += j4;
                j5 = j2;
                j7 = j3;
            }
            jO = j8;
        } else {
            j2 = j5;
            j3 = j7;
        }
        int i4 = (int) (jO - jP);
        long j9 = this.b == 0 ? jO : j2;
        long jMax = Math.max(this.i, jO - ((long) Math.min(this.e, i4)));
        if (this.f == 0 && jMax < j3) {
            Object[] objArr3 = this.h;
            kb.c(objArr3);
            if (kb.a(objArr3[((int) jMax) & (objArr3.length - 1)], ia3.a)) {
                jO++;
                jMax++;
            }
        }
        u(jMax, j9, jO, j3);
        j();
        return (x90VarArr.length == 0) ^ true ? n(x90VarArr) : x90VarArr;
    }
}
