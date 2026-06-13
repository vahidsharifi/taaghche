package androidx.paging;

import defpackage.ah0;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.tz0;
import defpackage.w31;
import defpackage.x90;
import defpackage.xh3;
import defpackage.y31;
import defpackage.z41;

/* JADX INFO: loaded from: classes.dex */
public final class Pager<Key, Value> {
    private final tz0<PagingData<Value>> flow;

    public /* synthetic */ class a extends z41 implements y31 {
        public a(Object obj) {
            super(1, obj, SuspendingPagingSourceFactory.class, "create", "create(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
        }

        @Override // defpackage.y31
        public final Object invoke(Object obj) {
            return ((SuspendingPagingSourceFactory) this.b).create((x90) obj);
        }
    }

    @ie0(c = "androidx.paging.Pager$flow$2", f = "Pager.kt", l = {}, m = "invokeSuspend")
    public static final class b extends xh3 implements y31<x90<? super PagingSource<Key, Value>>, Object> {
        public final /* synthetic */ w31<PagingSource<Key, Value>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(w31<? extends PagingSource<Key, Value>> w31Var, x90<? super b> x90Var) {
            super(1, x90Var);
            this.a = w31Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return new b(this.a, x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(Object obj) {
            return ((b) create((x90) obj)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            return this.a.invoke();
        }
    }

    @ExperimentalPagingApi
    public Pager(PagingConfig pagingConfig, Key key, RemoteMediator<Key, Value> remoteMediator, w31<? extends PagingSource<Key, Value>> w31Var) {
        kb.f(pagingConfig, "config");
        kb.f(w31Var, "pagingSourceFactory");
        this.flow = new PageFetcher(w31Var instanceof SuspendingPagingSourceFactory ? new a(w31Var) : new b(w31Var, null), key, pagingConfig, remoteMediator).getFlow();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pager(PagingConfig pagingConfig, w31<? extends PagingSource<Key, Value>> w31Var) {
        this(pagingConfig, null, w31Var, 2, null);
        kb.f(pagingConfig, "config");
        kb.f(w31Var, "pagingSourceFactory");
    }

    public static /* synthetic */ void getFlow$annotations() {
    }

    public final tz0<PagingData<Value>> getFlow() {
        return this.flow;
    }

    public /* synthetic */ Pager(PagingConfig pagingConfig, Object obj, RemoteMediator remoteMediator, w31 w31Var, int i, ah0 ah0Var) {
        this(pagingConfig, (i & 2) != 0 ? null : obj, remoteMediator, w31Var);
    }

    public /* synthetic */ Pager(PagingConfig pagingConfig, Object obj, w31 w31Var, int i, ah0 ah0Var) {
        this(pagingConfig, (i & 2) != 0 ? null : obj, w31Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pager(PagingConfig pagingConfig, Key key, w31<? extends PagingSource<Key, Value>> w31Var) {
        this(pagingConfig, key, null, w31Var);
        kb.f(pagingConfig, "config");
        kb.f(w31Var, "pagingSourceFactory");
    }
}
