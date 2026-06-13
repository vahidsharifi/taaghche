package defpackage;

import androidx.paging.PagingSource;
import androidx.paging.PagingState;

/* JADX INFO: loaded from: classes3.dex */
public final class on3 extends PagingSource<Integer, cn3> {
    public final w8 a;
    public final int b;

    @ie0(c = "ir.taaghche.repository.datasource.profile.TransactionPagingSource", f = "TransactionPagingSource.kt", l = {22}, m = "load")
    public static final class a extends z90 {
        public on3 a;
        public int b;
        public /* synthetic */ Object c;
        public int e;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return on3.this.load(null, this);
        }
    }

    public on3(w8 w8Var, int i) {
        kb.f(w8Var, "api");
        this.a = w8Var;
        this.b = i;
    }

    @Override // androidx.paging.PagingSource
    public final Integer getRefreshKey(PagingState<Integer, cn3> pagingState) {
        kb.f(pagingState, "state");
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088 A[Catch: HttpException -> 0x00b0, IOException -> 0x00b2, TryCatch #2 {IOException -> 0x00b2, HttpException -> 0x00b0, blocks: (B:12:0x0028, B:24:0x0064, B:26:0x006c, B:28:0x0072, B:33:0x007c, B:35:0x008a, B:39:0x009e, B:43:0x00ac, B:42:0x00a5, B:38:0x0097, B:34:0x0088, B:20:0x0045), top: B:52:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.paging.PagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object load(androidx.paging.PagingSource.LoadParams<java.lang.Integer> r6, defpackage.x90<? super androidx.paging.PagingSource.LoadResult<java.lang.Integer, defpackage.cn3>> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof on3.a
            if (r0 == 0) goto L13
            r0 = r7
            on3$a r0 = (on3.a) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            on3$a r0 = new on3$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.c
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            int r6 = r0.b
            on3 r0 = r0.a
            defpackage.jk2.r(r7)     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            goto L64
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            defpackage.jk2.r(r7)
            java.lang.Object r6 = r6.getKey()
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L44
            int r6 = r6.intValue()
            goto L45
        L44:
            r6 = 0
        L45:
            w8 r7 = r5.a     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            cq1<jl2> r7 = r7.v     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            java.lang.Object r7 = r7.get()     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            java.lang.String r2 = "profileService.get()"
            defpackage.kb.e(r7, r2)     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            jl2 r7 = (defpackage.jl2) r7     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            int r2 = r5.b     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            r0.a = r5     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            r0.b = r6     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            r0.e = r3     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            java.lang.Object r7 = r7.a(r6, r2, r0)     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            if (r7 != r1) goto L63
            return r1
        L63:
            r0 = r5
        L64:
            ox2 r7 = (defpackage.ox2) r7     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            boolean r1 = r7.b()     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            if (r1 == 0) goto L88
            T r1 = r7.b     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            pn3 r1 = (defpackage.pn3) r1     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            if (r1 == 0) goto L79
            int r1 = r1.getStatus()     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            if (r1 != 0) goto L79
            goto L7a
        L79:
            r3 = 0
        L7a:
            if (r3 == 0) goto L88
            T r7 = r7.b     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            defpackage.kb.c(r7)     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            pn3 r7 = (defpackage.pn3) r7     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            java.util.List r7 = r7.getTransactions()     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            goto L8a
        L88:
            bq0 r7 = defpackage.bq0.a     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
        L8a:
            androidx.paging.PagingSource$LoadResult$Page r1 = new androidx.paging.PagingSource$LoadResult$Page     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            defpackage.kb.c(r7)     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            r0.getClass()     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            r0 = 0
            if (r6 != 0) goto L97
            r3 = r0
            goto L9e
        L97:
            int r2 = r6 + (-5)
            java.lang.Integer r3 = new java.lang.Integer     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            r3.<init>(r2)     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
        L9e:
            boolean r2 = r7.isEmpty()     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            if (r2 == 0) goto La5
            goto Lac
        La5:
            int r6 = r6 + 5
            java.lang.Integer r0 = new java.lang.Integer     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            r0.<init>(r6)     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
        Lac:
            r1.<init>(r7, r3, r0)     // Catch: retrofit2.HttpException -> Lb0 java.io.IOException -> Lb2
            goto Lbf
        Lb0:
            r6 = move-exception
            goto Lb4
        Lb2:
            r6 = move-exception
            goto Lba
        Lb4:
            androidx.paging.PagingSource$LoadResult$Error r1 = new androidx.paging.PagingSource$LoadResult$Error
            r1.<init>(r6)
            goto Lbf
        Lba:
            androidx.paging.PagingSource$LoadResult$Error r1 = new androidx.paging.PagingSource$LoadResult$Error
            r1.<init>(r6)
        Lbf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.on3.load(androidx.paging.PagingSource$LoadParams, x90):java.lang.Object");
    }
}
