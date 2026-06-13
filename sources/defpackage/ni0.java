package defpackage;

import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final class ni0 extends cj {

    @ie0(c = "ir.taaghche.repository.dao.search.DefaultSearchInputHistoryDao", f = "DefaultSearchInputHistoryDao.kt", l = {107}, m = "addItem")
    public static final class a extends z90 {
        public ni0 a;
        public h43 b;
        public x52 c;
        public /* synthetic */ Object d;
        public int f;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return ni0.this.b(null, this);
        }
    }

    @ie0(c = "ir.taaghche.repository.dao.search.DefaultSearchInputHistoryDao", f = "DefaultSearchInputHistoryDao.kt", l = {107}, m = "clearAll")
    public static final class b extends z90 {
        public ni0 a;
        public x52 b;
        public /* synthetic */ Object c;
        public int e;

        public b(x90<? super b> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return ni0.this.e(this);
        }
    }

    @ie0(c = "ir.taaghche.repository.dao.search.DefaultSearchInputHistoryDao", f = "DefaultSearchInputHistoryDao.kt", l = {107}, m = "getItems")
    public static final class c extends z90 {
        public ni0 a;
        public x52 b;
        public /* synthetic */ Object c;
        public int e;

        public c(x90<? super c> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return ni0.this.f(this);
        }
    }

    public ni0() {
        super(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.h43 r8, defpackage.x90<? super defpackage.jq3> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ni0.a
            if (r0 == 0) goto L13
            r0 = r9
            ni0$a r0 = (ni0.a) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ni0$a r0 = new ni0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.d
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            x52 r8 = r0.c
            h43 r1 = r0.b
            ni0 r0 = r0.a
            defpackage.jk2.r(r9)
            goto L51
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            defpackage.jk2.r(r9)
            x52 r9 = r7.g()
            r0.a = r7
            r0.b = r8
            r0.c = r9
            r0.f = r4
            y52 r9 = (defpackage.y52) r9
            java.lang.Object r0 = r9.a(r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            r0 = r7
            r1 = r8
            r8 = r9
        L51:
            io.realm.l r9 = io.realm.l.g0()     // Catch: java.lang.Throwable -> L99
            r9.beginTransaction()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            vr2 r2 = r0.k(r9)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            long r5 = r2.d()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            int r2 = (int) r5     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r5 = 5
            if (r2 != r5) goto L65
            goto L66
        L65:
            r4 = 0
        L66:
            if (r4 == 0) goto L6b
            r0.l(r9)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
        L6b:
            vr2 r2 = r0.k(r9)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.Number r2 = r2.u()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            int r2 = defpackage.as2.increment(r2)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r1.setId(r2)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r9.j0(r1)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r9.g()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            goto L8c
        L81:
            r0 = move-exception
            goto L95
        L83:
            r1 = move-exception
            java.lang.String r2 = "realm"
            defpackage.kb.e(r9, r2)     // Catch: java.lang.Throwable -> L81
            r0.d(r9, r1)     // Catch: java.lang.Throwable -> L81
        L8c:
            r9.close()     // Catch: java.lang.Throwable -> L99
            jq3 r9 = defpackage.jq3.a     // Catch: java.lang.Throwable -> L99
            r8.b(r3)
            return r9
        L95:
            r9.close()     // Catch: java.lang.Throwable -> L99
            throw r0     // Catch: java.lang.Throwable -> L99
        L99:
            r9 = move-exception
            r8.b(r3)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni0.b(h43, x90):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [cj] */
    /* JADX WARN: Type inference failed for: r6v5, types: [io.realm.a, io.realm.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [io.realm.a] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, jq3] */
    @Override // defpackage.cj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ni0.b
            if (r0 == 0) goto L13
            r0 = r6
            ni0$b r0 = (ni0.b) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ni0$b r0 = new ni0$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.c
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            x52 r1 = r0.b
            ni0 r0 = r0.a
            defpackage.jk2.r(r6)
            goto L4c
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            defpackage.jk2.r(r6)
            x52 r6 = r5.g()
            r0.a = r5
            r0.b = r6
            r0.e = r4
            y52 r6 = (defpackage.y52) r6
            java.lang.Object r0 = r6.a(r0)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = r5
            r1 = r6
        L4c:
            io.realm.l r6 = io.realm.l.g0()     // Catch: java.lang.Throwable -> L7a
            r6.beginTransaction()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            vr2 r2 = r0.k(r6)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            wr2 r2 = r2.m()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r2.a()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r6.g()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            goto L6d
        L62:
            r0 = move-exception
            goto L76
        L64:
            r2 = move-exception
            java.lang.String r4 = "realm"
            defpackage.kb.e(r6, r4)     // Catch: java.lang.Throwable -> L62
            r0.d(r6, r2)     // Catch: java.lang.Throwable -> L62
        L6d:
            r6.close()     // Catch: java.lang.Throwable -> L7a
            jq3 r6 = defpackage.jq3.a     // Catch: java.lang.Throwable -> L7a
            r1.b(r3)
            return r6
        L76:
            r6.close()     // Catch: java.lang.Throwable -> L7a
            throw r0     // Catch: java.lang.Throwable -> L7a
        L7a:
            r6 = move-exception
            r1.b(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni0.e(x90):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.cj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(defpackage.x90<? super java.util.List<? extends defpackage.h43>> r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "realm"
            boolean r1 = r9 instanceof ni0.c
            if (r1 == 0) goto L15
            r1 = r9
            ni0$c r1 = (ni0.c) r1
            int r2 = r1.e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.e = r2
            goto L1a
        L15:
            ni0$c r1 = new ni0$c
            r1.<init>(r9)
        L1a:
            java.lang.Object r9 = r1.c
            ya0 r2 = defpackage.ya0.COROUTINE_SUSPENDED
            int r3 = r1.e
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L36
            if (r3 != r5) goto L2e
            x52 r2 = r1.b
            ni0 r1 = r1.a
            defpackage.jk2.r(r9)
            goto L4e
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L36:
            defpackage.jk2.r(r9)
            x52 r9 = r8.g()
            r1.a = r8
            r1.b = r9
            r1.e = r5
            y52 r9 = (defpackage.y52) r9
            java.lang.Object r1 = r9.a(r1)
            if (r1 != r2) goto L4c
            return r2
        L4c:
            r1 = r8
            r2 = r9
        L4e:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L88
            r9.<init>()     // Catch: java.lang.Throwable -> L88
            io.realm.l r3 = io.realm.l.g0()     // Catch: java.lang.Throwable -> L88
            defpackage.kb.e(r3, r0)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            vr2 r5 = r1.k(r3)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.lang.String r6 = "id"
            cd3 r7 = defpackage.cd3.DESCENDING     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            wr2 r5 = r5.n(r6, r7)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r3.beginTransaction()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.util.List r5 = r3.a0(r5)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r9.addAll(r5)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r3.g()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            goto L7d
        L74:
            r9 = move-exception
            goto L84
        L76:
            r5 = move-exception
            defpackage.kb.e(r3, r0)     // Catch: java.lang.Throwable -> L74
            r1.d(r3, r5)     // Catch: java.lang.Throwable -> L74
        L7d:
            r3.close()     // Catch: java.lang.Throwable -> L88
            r2.b(r4)
            return r9
        L84:
            r3.close()     // Catch: java.lang.Throwable -> L88
            throw r9     // Catch: java.lang.Throwable -> L88
        L88:
            r9 = move-exception
            r2.b(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni0.f(x90):java.lang.Object");
    }

    public final void l(l lVar) {
        Number numberV = k(lVar).v();
        int iIntValue = numberV != null ? numberV.intValue() : 1;
        vr2 vr2VarM0 = lVar.m0(h43.class);
        vr2VarM0.h("id", Integer.valueOf(iIntValue));
        h43 h43Var = (h43) vr2VarM0.p();
        if (h43Var != null) {
            h43Var.deleteFromRealm();
        }
    }
}
