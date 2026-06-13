package androidx.paging;

import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.m80;
import defpackage.ta0;
import defpackage.w31;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;

/* JADX INFO: loaded from: classes.dex */
public final class SuspendingPagingSourceFactory<Key, Value> implements w31<PagingSource<Key, Value>> {
    private final w31<PagingSource<Key, Value>> delegate;
    private final ta0 dispatcher;

    @ie0(c = "androidx.paging.SuspendingPagingSourceFactory$create$2", f = "SuspendingPagingSourceFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super PagingSource<Key, Value>>, Object> {
        public final /* synthetic */ SuspendingPagingSourceFactory<Key, Value> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SuspendingPagingSourceFactory<Key, Value> suspendingPagingSourceFactory, x90<? super a> x90Var) {
            super(2, x90Var);
            this.a = suspendingPagingSourceFactory;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.a, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, Object obj) {
            return ((a) create(xa0Var, (x90) obj)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            return ((SuspendingPagingSourceFactory) this.a).delegate.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SuspendingPagingSourceFactory(ta0 ta0Var, w31<? extends PagingSource<Key, Value>> w31Var) {
        kb.f(ta0Var, "dispatcher");
        kb.f(w31Var, "delegate");
        this.dispatcher = ta0Var;
        this.delegate = w31Var;
    }

    public final Object create(x90<? super PagingSource<Key, Value>> x90Var) {
        return m80.k(this.dispatcher, new a(this, null), x90Var);
    }

    @Override // defpackage.w31
    public PagingSource<Key, Value> invoke() {
        return this.delegate.invoke();
    }
}
