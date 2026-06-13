package defpackage;

import androidx.paging.AccessorState;
import androidx.paging.LoadState;
import androidx.paging.LoadType;
import androidx.paging.PagingState;
import androidx.paging.RemoteMediator;
import androidx.paging.RemoteMediatorAccessImpl;
import androidx.paging.SingleRunner;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.RemoteMediatorAccessImpl$launchBoundary$1", f = "RemoteMediatorAccessor.kt", l = {338}, m = "invokeSuspend")
public final class fv2 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ RemoteMediatorAccessImpl<Object, Object> b;

    @ie0(c = "androidx.paging.RemoteMediatorAccessImpl$launchBoundary$1$1", f = "RemoteMediatorAccessor.kt", l = {345}, m = "invokeSuspend")
    public static final class a extends xh3 implements y31<x90<? super jq3>, Object> {
        public LoadType a;
        public int b;
        public final /* synthetic */ RemoteMediatorAccessImpl<Object, Object> c;

        /* JADX INFO: renamed from: fv2$a$a, reason: collision with other inner class name */
        public static final class C0135a extends fp1 implements y31<AccessorState<Object, Object>, qe2<? extends LoadType, ? extends PagingState<Object, Object>>> {
            public static final C0135a a = new C0135a();

            public C0135a() {
                super(1);
            }

            @Override // defpackage.y31
            public final qe2<? extends LoadType, ? extends PagingState<Object, Object>> invoke(AccessorState<Object, Object> accessorState) {
                AccessorState<Object, Object> accessorState2 = accessorState;
                kb.f(accessorState2, "it");
                return accessorState2.d();
            }
        }

        public static final class b extends fp1 implements y31<AccessorState<Object, Object>, jq3> {
            public final /* synthetic */ LoadType a;
            public final /* synthetic */ RemoteMediator.MediatorResult b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(LoadType loadType, RemoteMediator.MediatorResult mediatorResult) {
                super(1);
                this.a = loadType;
                this.b = mediatorResult;
            }

            @Override // defpackage.y31
            public final jq3 invoke(AccessorState<Object, Object> accessorState) {
                AccessorState<Object, Object> accessorState2 = accessorState;
                kb.f(accessorState2, "it");
                accessorState2.a(this.a);
                if (((RemoteMediator.MediatorResult.Success) this.b).endOfPaginationReached()) {
                    accessorState2.e(this.a, AccessorState.BlockState.COMPLETED);
                }
                return jq3.a;
            }
        }

        public static final class c extends fp1 implements y31<AccessorState<Object, Object>, jq3> {
            public final /* synthetic */ LoadType a;
            public final /* synthetic */ RemoteMediator.MediatorResult b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(LoadType loadType, RemoteMediator.MediatorResult mediatorResult) {
                super(1);
                this.a = loadType;
                this.b = mediatorResult;
            }

            @Override // defpackage.y31
            public final jq3 invoke(AccessorState<Object, Object> accessorState) {
                AccessorState<Object, Object> accessorState2 = accessorState;
                kb.f(accessorState2, "it");
                accessorState2.a(this.a);
                accessorState2.f(this.a, new LoadState.Error(((RemoteMediator.MediatorResult.Error) this.b).getThrowable()));
                return jq3.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RemoteMediatorAccessImpl<Object, Object> remoteMediatorAccessImpl, x90<? super a> x90Var) {
            super(1, x90Var);
            this.c = remoteMediatorAccessImpl;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return new a(this.c, x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super jq3> x90Var) {
            return ((a) create(x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0046 -> B:17:0x004a). Please report as a decompilation issue!!! */
        @Override // defpackage.zi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                r7 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r7.b
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L12
                androidx.paging.LoadType r1 = r7.a
                defpackage.jk2.r(r8)
                r3 = r1
                r1 = r0
                r0 = r7
                goto L4a
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                defpackage.jk2.r(r8)
                r8 = r7
            L1e:
                androidx.paging.RemoteMediatorAccessImpl<java.lang.Object, java.lang.Object> r1 = r8.c
                q0 r1 = r1.c
                fv2$a$a r3 = fv2.a.C0135a.a
                java.lang.Object r1 = r1.a(r3)
                qe2 r1 = (defpackage.qe2) r1
                if (r1 != 0) goto L2f
                jq3 r8 = defpackage.jq3.a
                return r8
            L2f:
                A r3 = r1.a
                androidx.paging.LoadType r3 = (androidx.paging.LoadType) r3
                B r1 = r1.b
                androidx.paging.PagingState r1 = (androidx.paging.PagingState) r1
                androidx.paging.RemoteMediatorAccessImpl<java.lang.Object, java.lang.Object> r4 = r8.c
                androidx.paging.RemoteMediator<Key, Value> r4 = r4.b
                r8.a = r3
                r8.b = r2
                java.lang.Object r1 = r4.load(r3, r1, r8)
                if (r1 != r0) goto L46
                return r0
            L46:
                r6 = r0
                r0 = r8
                r8 = r1
                r1 = r6
            L4a:
                androidx.paging.RemoteMediator$MediatorResult r8 = (androidx.paging.RemoteMediator.MediatorResult) r8
                boolean r4 = r8 instanceof androidx.paging.RemoteMediator.MediatorResult.Success
                if (r4 == 0) goto L5d
                androidx.paging.RemoteMediatorAccessImpl<java.lang.Object, java.lang.Object> r4 = r0.c
                q0 r4 = r4.c
                fv2$a$b r5 = new fv2$a$b
                r5.<init>(r3, r8)
                r4.a(r5)
                goto L6d
            L5d:
                boolean r4 = r8 instanceof androidx.paging.RemoteMediator.MediatorResult.Error
                if (r4 == 0) goto L6d
                androidx.paging.RemoteMediatorAccessImpl<java.lang.Object, java.lang.Object> r4 = r0.c
                q0 r4 = r4.c
                fv2$a$c r5 = new fv2$a$c
                r5.<init>(r3, r8)
                r4.a(r5)
            L6d:
                r8 = r0
                r0 = r1
                goto L1e
            */
            throw new UnsupportedOperationException("Method not decompiled: fv2.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv2(RemoteMediatorAccessImpl<Object, Object> remoteMediatorAccessImpl, x90<? super fv2> x90Var) {
        super(2, x90Var);
        this.b = remoteMediatorAccessImpl;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new fv2(this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((fv2) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            RemoteMediatorAccessImpl<Object, Object> remoteMediatorAccessImpl = this.b;
            SingleRunner singleRunner = remoteMediatorAccessImpl.d;
            a aVar = new a(remoteMediatorAccessImpl, null);
            this.a = 1;
            if (singleRunner.runInIsolation(1, aVar, this) == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jk2.r(obj);
        }
        return jq3.a;
    }
}
