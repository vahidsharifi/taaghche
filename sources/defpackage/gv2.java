package defpackage;

import androidx.media.AudioAttributesCompat;
import androidx.paging.AccessorState;
import androidx.paging.LoadState;
import androidx.paging.LoadType;
import androidx.paging.PagingState;
import androidx.paging.RemoteMediator;
import androidx.paging.RemoteMediatorAccessImpl;
import androidx.paging.SingleRunner;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1", f = "RemoteMediatorAccessor.kt", l = {266}, m = "invokeSuspend")
public final class gv2 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public xs2 a;
    public int b;
    public final /* synthetic */ RemoteMediatorAccessImpl<Object, Object> c;

    @ie0(c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1", f = "RemoteMediatorAccessor.kt", l = {AudioAttributesCompat.FLAG_ALL_PUBLIC}, m = "invokeSuspend")
    public static final class a extends xh3 implements y31<x90<? super jq3>, Object> {
        public RemoteMediatorAccessImpl a;
        public xs2 b;
        public int c;
        public final /* synthetic */ RemoteMediatorAccessImpl<Object, Object> d;
        public final /* synthetic */ xs2 e;

        /* JADX INFO: renamed from: gv2$a$a, reason: collision with other inner class name */
        public static final class C0137a extends fp1 implements y31<AccessorState<Object, Object>, Boolean> {
            public final /* synthetic */ RemoteMediator.MediatorResult a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0137a(RemoteMediator.MediatorResult mediatorResult) {
                super(1);
                this.a = mediatorResult;
            }

            @Override // defpackage.y31
            public final Boolean invoke(AccessorState<Object, Object> accessorState) {
                AccessorState<Object, Object> accessorState2 = accessorState;
                kb.f(accessorState2, "it");
                LoadType loadType = LoadType.REFRESH;
                accessorState2.a(loadType);
                if (((RemoteMediator.MediatorResult.Success) this.a).endOfPaginationReached()) {
                    AccessorState.BlockState blockState = AccessorState.BlockState.COMPLETED;
                    accessorState2.e(loadType, blockState);
                    accessorState2.e(LoadType.PREPEND, blockState);
                    accessorState2.e(LoadType.APPEND, blockState);
                    accessorState2.c.clear();
                } else {
                    LoadType loadType2 = LoadType.PREPEND;
                    AccessorState.BlockState blockState2 = AccessorState.BlockState.UNBLOCKED;
                    accessorState2.e(loadType2, blockState2);
                    accessorState2.e(LoadType.APPEND, blockState2);
                }
                accessorState2.f(LoadType.PREPEND, null);
                accessorState2.f(LoadType.APPEND, null);
                return Boolean.valueOf(accessorState2.d() != null);
            }
        }

        public static final class b extends fp1 implements y31<AccessorState<Object, Object>, Boolean> {
            public final /* synthetic */ RemoteMediator.MediatorResult a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(RemoteMediator.MediatorResult mediatorResult) {
                super(1);
                this.a = mediatorResult;
            }

            @Override // defpackage.y31
            public final Boolean invoke(AccessorState<Object, Object> accessorState) {
                AccessorState<Object, Object> accessorState2 = accessorState;
                kb.f(accessorState2, "it");
                LoadType loadType = LoadType.REFRESH;
                accessorState2.a(loadType);
                accessorState2.f(loadType, new LoadState.Error(((RemoteMediator.MediatorResult.Error) this.a).getThrowable()));
                return Boolean.valueOf(accessorState2.d() != null);
            }
        }

        public static final class c extends fp1 implements y31<AccessorState<Object, Object>, PagingState<Object, Object>> {
            public static final c a = new c();

            public c() {
                super(1);
            }

            @Override // defpackage.y31
            public final PagingState<Object, Object> invoke(AccessorState<Object, Object> accessorState) {
                AccessorState.PendingRequest<Object, Object> next;
                AccessorState<Object, Object> accessorState2 = accessorState;
                kb.f(accessorState2, "it");
                Iterator<AccessorState.PendingRequest<Object, Object>> it = accessorState2.c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.getLoadType() == LoadType.REFRESH) {
                        break;
                    }
                }
                AccessorState.PendingRequest<Object, Object> pendingRequest = next;
                if (pendingRequest == null) {
                    return null;
                }
                return pendingRequest.getPagingState();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RemoteMediatorAccessImpl<Object, Object> remoteMediatorAccessImpl, xs2 xs2Var, x90<? super a> x90Var) {
            super(1, x90Var);
            this.d = remoteMediatorAccessImpl;
            this.e = xs2Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return new a(this.d, this.e, x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super jq3> x90Var) {
            return ((a) create(x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            RemoteMediatorAccessImpl<Object, Object> remoteMediatorAccessImpl;
            xs2 xs2Var;
            boolean zBooleanValue;
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.c;
            if (i == 0) {
                jk2.r(obj);
                PagingState<Object, Object> pagingState = (PagingState) this.d.c.a(c.a);
                if (pagingState != null) {
                    remoteMediatorAccessImpl = this.d;
                    xs2 xs2Var2 = this.e;
                    RemoteMediator<Object, Object> remoteMediator = remoteMediatorAccessImpl.b;
                    LoadType loadType = LoadType.REFRESH;
                    this.a = remoteMediatorAccessImpl;
                    this.b = xs2Var2;
                    this.c = 1;
                    obj = remoteMediator.load(loadType, pagingState, this);
                    if (obj == ya0Var) {
                        return ya0Var;
                    }
                    xs2Var = xs2Var2;
                }
                return jq3.a;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xs2Var = this.b;
            remoteMediatorAccessImpl = this.a;
            jk2.r(obj);
            RemoteMediator.MediatorResult mediatorResult = (RemoteMediator.MediatorResult) obj;
            if (mediatorResult instanceof RemoteMediator.MediatorResult.Success) {
                zBooleanValue = ((Boolean) remoteMediatorAccessImpl.c.a(new C0137a(mediatorResult))).booleanValue();
            } else {
                if (!(mediatorResult instanceof RemoteMediator.MediatorResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                zBooleanValue = ((Boolean) remoteMediatorAccessImpl.c.a(new b(mediatorResult))).booleanValue();
            }
            xs2Var.a = zBooleanValue;
            return jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv2(RemoteMediatorAccessImpl<Object, Object> remoteMediatorAccessImpl, x90<? super gv2> x90Var) {
        super(2, x90Var);
        this.c = remoteMediatorAccessImpl;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new gv2(this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((gv2) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        xs2 xs2Var;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.b;
        if (i == 0) {
            jk2.r(obj);
            xs2 xs2Var2 = new xs2();
            RemoteMediatorAccessImpl<Object, Object> remoteMediatorAccessImpl = this.c;
            SingleRunner singleRunner = remoteMediatorAccessImpl.d;
            a aVar = new a(remoteMediatorAccessImpl, xs2Var2, null);
            this.a = xs2Var2;
            this.b = 1;
            if (singleRunner.runInIsolation(2, aVar, this) == ya0Var) {
                return ya0Var;
            }
            xs2Var = xs2Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xs2Var = this.a;
            jk2.r(obj);
        }
        if (xs2Var.a) {
            RemoteMediatorAccessImpl<Object, Object> remoteMediatorAccessImpl2 = this.c;
            m80.f(remoteMediatorAccessImpl2.a, null, 0, new fv2(remoteMediatorAccessImpl2, null), 3);
        }
        return jq3.a;
    }
}
