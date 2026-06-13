package androidx.paging.rxjava2;

import androidx.paging.PagingSource;
import defpackage.ie0;
import defpackage.ob3;
import defpackage.x90;
import defpackage.z90;

/* JADX INFO: loaded from: classes.dex */
public abstract class RxPagingSource<Key, Value> extends PagingSource<Key, Value> {

    @ie0(c = "androidx.paging.rxjava2.RxPagingSource", f = "RxPagingSource.kt", l = {37}, m = "load")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public final /* synthetic */ RxPagingSource<Key, Value> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RxPagingSource<Key, Value> rxPagingSource, x90<? super a> x90Var) {
            super(x90Var);
            this.b = rxPagingSource;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.load(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.paging.PagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object load(androidx.paging.PagingSource.LoadParams<Key> r5, defpackage.x90<? super androidx.paging.PagingSource.LoadResult<Key, Value>> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.paging.rxjava2.RxPagingSource.a
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.rxjava2.RxPagingSource$a r0 = (androidx.paging.rxjava2.RxPagingSource.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            androidx.paging.rxjava2.RxPagingSource$a r0 = new androidx.paging.rxjava2.RxPagingSource$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.jk2.r(r6)
            goto L3f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            defpackage.jk2.r(r6)
            ob3 r5 = r4.loadSingle(r5)
            r0.c = r3
            java.lang.Object r6 = defpackage.c03.a(r5, r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            java.lang.String r5 = "loadSingle(params).await()"
            defpackage.kb.e(r6, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.rxjava2.RxPagingSource.load(androidx.paging.PagingSource$LoadParams, x90):java.lang.Object");
    }

    public abstract ob3<PagingSource.LoadResult<Key, Value>> loadSingle(PagingSource.LoadParams<Key> loadParams);
}
