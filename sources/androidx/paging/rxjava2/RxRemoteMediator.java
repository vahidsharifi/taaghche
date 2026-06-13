package androidx.paging.rxjava2;

import androidx.paging.ExperimentalPagingApi;
import androidx.paging.LoadType;
import androidx.paging.PagingState;
import androidx.paging.RemoteMediator;
import defpackage.ie0;
import defpackage.ob3;
import defpackage.tb3;
import defpackage.x90;
import defpackage.z90;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalPagingApi
public abstract class RxRemoteMediator<Key, Value> extends RemoteMediator<Key, Value> {

    @ie0(c = "androidx.paging.rxjava2.RxRemoteMediator", f = "RxRemoteMediator.kt", l = {97}, m = "initialize")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public final /* synthetic */ RxRemoteMediator<Key, Value> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RxRemoteMediator<Key, Value> rxRemoteMediator, x90<? super a> x90Var) {
            super(x90Var);
            this.b = rxRemoteMediator;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.initialize(this);
        }
    }

    @ie0(c = "androidx.paging.rxjava2.RxRemoteMediator", f = "RxRemoteMediator.kt", l = {93}, m = "load")
    public static final class b extends z90 {
        public /* synthetic */ Object a;
        public final /* synthetic */ RxRemoteMediator<Key, Value> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(RxRemoteMediator<Key, Value> rxRemoteMediator, x90<? super b> x90Var) {
            super(x90Var);
            this.b = rxRemoteMediator;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.load(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.paging.RemoteMediator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object initialize(defpackage.x90<? super androidx.paging.RemoteMediator.InitializeAction> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.paging.rxjava2.RxRemoteMediator.a
            if (r0 == 0) goto L13
            r0 = r5
            androidx.paging.rxjava2.RxRemoteMediator$a r0 = (androidx.paging.rxjava2.RxRemoteMediator.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            androidx.paging.rxjava2.RxRemoteMediator$a r0 = new androidx.paging.rxjava2.RxRemoteMediator$a
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.jk2.r(r5)
            goto L3f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            defpackage.jk2.r(r5)
            ob3 r5 = r4.initializeSingle()
            r0.c = r3
            java.lang.Object r5 = defpackage.c03.a(r5, r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            java.lang.String r0 = "initializeSingle().await()"
            defpackage.kb.e(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.rxjava2.RxRemoteMediator.initialize(x90):java.lang.Object");
    }

    public ob3<RemoteMediator.InitializeAction> initializeSingle() {
        RemoteMediator.InitializeAction initializeAction = RemoteMediator.InitializeAction.LAUNCH_INITIAL_REFRESH;
        if (initializeAction != null) {
            return new tb3(initializeAction);
        }
        throw new NullPointerException("item is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.paging.RemoteMediator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object load(androidx.paging.LoadType r5, androidx.paging.PagingState<Key, Value> r6, defpackage.x90<? super androidx.paging.RemoteMediator.MediatorResult> r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.paging.rxjava2.RxRemoteMediator.b
            if (r0 == 0) goto L13
            r0 = r7
            androidx.paging.rxjava2.RxRemoteMediator$b r0 = (androidx.paging.rxjava2.RxRemoteMediator.b) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            androidx.paging.rxjava2.RxRemoteMediator$b r0 = new androidx.paging.rxjava2.RxRemoteMediator$b
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.jk2.r(r7)
            goto L3f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            defpackage.jk2.r(r7)
            ob3 r5 = r4.loadSingle(r5, r6)
            r0.c = r3
            java.lang.Object r7 = defpackage.c03.a(r5, r0)
            if (r7 != r1) goto L3f
            return r1
        L3f:
            java.lang.String r5 = "loadSingle(loadType, state).await()"
            defpackage.kb.e(r7, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.rxjava2.RxRemoteMediator.load(androidx.paging.LoadType, androidx.paging.PagingState, x90):java.lang.Object");
    }

    public abstract ob3<RemoteMediator.MediatorResult> loadSingle(LoadType loadType, PagingState<Key, Value> pagingState);
}
