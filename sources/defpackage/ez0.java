package defpackage;

import androidx.paging.FlattenedPageEventStorage;

/* JADX INFO: loaded from: classes.dex */
public final class ez0<T> {
    public final FlattenedPageEventStorage<T> a = new FlattenedPageEventStorage<>();
    public final y52 b = (y52) oa0.b();
    public int c = -1;

    @ie0(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", l = {262}, m = "getStateAsEvents")
    public static final class a extends z90 {
        public ez0 a;
        public y52 b;
        public /* synthetic */ Object c;
        public final /* synthetic */ ez0<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ez0<T> ez0Var, x90<? super a> x90Var) {
            super(x90Var);
            this.d = ez0Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.a(this);
        }
    }

    @ie0(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", l = {262}, m = "record")
    public static final class b extends z90 {
        public ez0 a;
        public xh1 b;
        public y52 c;
        public /* synthetic */ Object d;
        public final /* synthetic */ ez0<T> e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ez0<T> ez0Var, x90<? super b> x90Var) {
            super(x90Var);
            this.e = ez0Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return this.e.b(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.x90<? super java.util.List<? extends defpackage.xh1<? extends androidx.paging.PageEvent<T>>>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof ez0.a
            if (r0 == 0) goto L13
            r0 = r9
            ez0$a r0 = (ez0.a) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ez0$a r0 = new ez0$a
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.c
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            y52 r1 = r0.b
            ez0 r0 = r0.a
            defpackage.jk2.r(r9)
            goto L47
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L33:
            defpackage.jk2.r(r9)
            y52 r9 = r8.b
            r0.a = r8
            r0.b = r9
            r0.e = r3
            java.lang.Object r0 = r9.a(r0)
            if (r0 != r1) goto L45
            return r1
        L45:
            r0 = r8
            r1 = r9
        L47:
            r9 = 0
            androidx.paging.FlattenedPageEventStorage<T> r2 = r0.a     // Catch: java.lang.Throwable -> L89
            java.util.List r2 = r2.getAsEvents()     // Catch: java.lang.Throwable -> L89
            int r0 = r0.c     // Catch: java.lang.Throwable -> L89
            int r4 = r2.size()     // Catch: java.lang.Throwable -> L89
            int r0 = r0 - r4
            int r0 = r0 + r3
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L89
            r4 = 10
            int r4 = defpackage.g50.s(r2, r4)     // Catch: java.lang.Throwable -> L89
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L89
            r4 = 0
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L89
        L66:
            boolean r5 = r2.hasNext()     // Catch: java.lang.Throwable -> L89
            if (r5 == 0) goto L85
            java.lang.Object r5 = r2.next()     // Catch: java.lang.Throwable -> L89
            int r6 = r4 + 1
            if (r4 < 0) goto L81
            androidx.paging.PageEvent r5 = (androidx.paging.PageEvent) r5     // Catch: java.lang.Throwable -> L89
            xh1 r7 = new xh1     // Catch: java.lang.Throwable -> L89
            int r4 = r4 + r0
            r7.<init>(r4, r5)     // Catch: java.lang.Throwable -> L89
            r3.add(r7)     // Catch: java.lang.Throwable -> L89
            r4 = r6
            goto L66
        L81:
            defpackage.fm1.q()     // Catch: java.lang.Throwable -> L89
            throw r9     // Catch: java.lang.Throwable -> L89
        L85:
            r1.b(r9)
            return r3
        L89:
            r0 = move-exception
            r1.b(r9)
            goto L8f
        L8e:
            throw r0
        L8f:
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez0.a(x90):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.xh1<? extends androidx.paging.PageEvent<T>> r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ez0.b
            if (r0 == 0) goto L13
            r0 = r7
            ez0$b r0 = (ez0.b) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ez0$b r0 = new ez0$b
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.d
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            y52 r6 = r0.c
            xh1 r1 = r0.b
            ez0 r0 = r0.a
            defpackage.jk2.r(r7)
            r7 = r6
            r6 = r1
            goto L4d
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            defpackage.jk2.r(r7)
            y52 r7 = r5.b
            r0.a = r5
            r0.b = r6
            r0.c = r7
            r0.f = r4
            java.lang.Object r0 = r7.a(r0)
            if (r0 != r1) goto L4c
            return r1
        L4c:
            r0 = r5
        L4d:
            int r1 = r6.a     // Catch: java.lang.Throwable -> L60
            r0.c = r1     // Catch: java.lang.Throwable -> L60
            androidx.paging.FlattenedPageEventStorage<T> r0 = r0.a     // Catch: java.lang.Throwable -> L60
            T r6 = r6.b     // Catch: java.lang.Throwable -> L60
            androidx.paging.PageEvent r6 = (androidx.paging.PageEvent) r6     // Catch: java.lang.Throwable -> L60
            r0.add(r6)     // Catch: java.lang.Throwable -> L60
            jq3 r6 = defpackage.jq3.a     // Catch: java.lang.Throwable -> L60
            r7.b(r3)
            return r6
        L60:
            r6 = move-exception
            r7.b(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez0.b(xh1, x90):java.lang.Object");
    }
}
