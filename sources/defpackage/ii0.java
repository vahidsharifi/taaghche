package defpackage;

import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final class ii0 extends cj {

    @ie0(c = "ir.taaghche.repository.dao.search.DefaultSearchBookHistoryDao", f = "DefaultSearchBookHistoryDao.kt", l = {174}, m = "addItem")
    public static final class a extends z90 {
        public ii0 a;
        public jp b;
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
            return ii0.this.a(null, this);
        }
    }

    @ie0(c = "ir.taaghche.repository.dao.search.DefaultSearchBookHistoryDao", f = "DefaultSearchBookHistoryDao.kt", l = {174}, m = "clearAll")
    public static final class b extends z90 {
        public ii0 a;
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
            return ii0.this.e(this);
        }
    }

    @ie0(c = "ir.taaghche.repository.dao.search.DefaultSearchBookHistoryDao", f = "DefaultSearchBookHistoryDao.kt", l = {174}, m = "getItems")
    public static final class c extends z90 {
        public ii0 a;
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
            return ii0.this.f(this);
        }
    }

    public ii0() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.cj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.jp r10, defpackage.x90<? super defpackage.jq3> r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii0.a(jp, x90):java.lang.Object");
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
            boolean r0 = r6 instanceof ii0.b
            if (r0 == 0) goto L13
            r0 = r6
            ii0$b r0 = (ii0.b) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ii0$b r0 = new ii0$b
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
            ii0 r0 = r0.a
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii0.e(x90):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(defpackage.x90<? super java.util.List<? extends defpackage.u23>> r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r10 instanceof ii0.c
            if (r0 == 0) goto L13
            r0 = r10
            ii0$c r0 = (ii0.c) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ii0$c r0 = new ii0$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.c
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            x52 r1 = r0.b
            ii0 r0 = r0.a
            defpackage.jk2.r(r10)
            goto L4c
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L34:
            defpackage.jk2.r(r10)
            x52 r10 = r9.g()
            r0.a = r9
            r0.b = r10
            r0.e = r4
            y52 r10 = (defpackage.y52) r10
            java.lang.Object r0 = r10.a(r0)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = r9
            r1 = r10
        L4c:
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Laa
            r10.<init>()     // Catch: java.lang.Throwable -> Laa
            io.realm.l r2 = io.realm.l.g0()     // Catch: java.lang.Throwable -> Laa
            r2.beginTransaction()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            vr2 r5 = r0.k(r2)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            java.lang.String r6 = "id"
            cd3 r7 = defpackage.cd3.DESCENDING     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            wr2 r5 = r5.n(r6, r7)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            java.util.List r5 = r2.a0(r5)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            r6.<init>()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
        L71:
            boolean r7 = r5.hasNext()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            if (r7 == 0) goto L8d
            java.lang.Object r7 = r5.next()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            r8 = r7
            u23 r8 = (defpackage.u23) r8     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            jp r8 = r8.getBook()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            if (r8 == 0) goto L86
            r8 = 1
            goto L87
        L86:
            r8 = 0
        L87:
            if (r8 == 0) goto L71
            r6.add(r7)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            goto L71
        L8d:
            r10.addAll(r6)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            r2.g()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L96
            goto L9f
        L94:
            r10 = move-exception
            goto La6
        L96:
            r4 = move-exception
            java.lang.String r5 = "realm"
            defpackage.kb.e(r2, r5)     // Catch: java.lang.Throwable -> L94
            r0.d(r2, r4)     // Catch: java.lang.Throwable -> L94
        L9f:
            r2.close()     // Catch: java.lang.Throwable -> Laa
            r1.b(r3)
            return r10
        La6:
            r2.close()     // Catch: java.lang.Throwable -> Laa
            throw r10     // Catch: java.lang.Throwable -> Laa
        Laa:
            r10 = move-exception
            r1.b(r3)
            goto Lb0
        Laf:
            throw r10
        Lb0:
            goto Laf
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii0.f(x90):java.lang.Object");
    }

    public final void l(l lVar) {
        Number numberV = k(lVar).v();
        int iIntValue = numberV != null ? numberV.intValue() : 1;
        vr2 vr2VarM0 = lVar.m0(u23.class);
        vr2VarM0.h("id", Integer.valueOf(iIntValue));
        u23 u23Var = (u23) vr2VarM0.p();
        if (u23Var != null) {
            u23Var.deleteFromRealm();
        }
    }
}
