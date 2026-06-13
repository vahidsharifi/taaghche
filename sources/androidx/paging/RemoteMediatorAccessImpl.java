package androidx.paging;

import androidx.paging.AccessorState;
import androidx.paging.LoadState;
import defpackage.ah0;
import defpackage.fp1;
import defpackage.fv2;
import defpackage.gv2;
import defpackage.ie0;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m80;
import defpackage.q0;
import defpackage.ue3;
import defpackage.w52;
import defpackage.x90;
import defpackage.xa0;
import defpackage.y31;
import defpackage.z90;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteMediatorAccessImpl<Key, Value> implements RemoteMediatorAccessor<Key, Value> {
    public final xa0 a;
    public final RemoteMediator<Key, Value> b;
    public final q0 c;
    public final SingleRunner d;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ah0 ah0Var) {
            this();
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.REFRESH.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @ie0(c = "androidx.paging.RemoteMediatorAccessImpl", f = "RemoteMediatorAccessor.kt", l = {397}, m = "initialize")
    public static final class a extends z90 {
        public RemoteMediatorAccessImpl a;
        public /* synthetic */ Object b;
        public final /* synthetic */ RemoteMediatorAccessImpl<Key, Value> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RemoteMediatorAccessImpl<Key, Value> remoteMediatorAccessImpl, x90<? super a> x90Var) {
            super(x90Var);
            this.c = remoteMediatorAccessImpl;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.initialize(this);
        }
    }

    public static final class b extends fp1 implements y31<AccessorState<Key, Value>, jq3> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.y31
        public final jq3 invoke(Object obj) {
            AccessorState accessorState = (AccessorState) obj;
            kb.f(accessorState, "it");
            LoadType loadType = LoadType.APPEND;
            AccessorState.BlockState blockState = AccessorState.BlockState.REQUIRES_REFRESH;
            accessorState.e(loadType, blockState);
            accessorState.e(LoadType.PREPEND, blockState);
            return jq3.a;
        }
    }

    public static final class c extends fp1 implements y31<AccessorState<Key, Value>, Boolean> {
        public final /* synthetic */ LoadType a;
        public final /* synthetic */ PagingState<Key, Value> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LoadType loadType, PagingState<Key, Value> pagingState) {
            super(1);
            this.a = loadType;
            this.b = pagingState;
        }

        @Override // defpackage.y31
        public final Boolean invoke(Object obj) {
            boolean z;
            boolean z2;
            AccessorState.PendingRequest<Key, Value> next;
            AccessorState accessorState = (AccessorState) obj;
            kb.f(accessorState, "it");
            LoadType loadType = this.a;
            PagingState<Key, Value> pagingState = this.b;
            kb.f(loadType, "loadType");
            kb.f(pagingState, "pagingState");
            Iterator<AccessorState.PendingRequest<Key, Value>> it = accessorState.c.iterator();
            while (true) {
                z = true;
                z2 = false;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getLoadType() == loadType) {
                    break;
                }
            }
            AccessorState.PendingRequest<Key, Value> pendingRequest = next;
            if (pendingRequest != null) {
                pendingRequest.setPagingState(pagingState);
            } else {
                AccessorState.BlockState blockState = accessorState.a[loadType.ordinal()];
                if (blockState == AccessorState.BlockState.REQUIRES_REFRESH && loadType != LoadType.REFRESH) {
                    accessorState.c.b(new AccessorState.PendingRequest<>(loadType, pagingState));
                } else if (blockState == AccessorState.BlockState.UNBLOCKED || loadType == LoadType.REFRESH) {
                    LoadType loadType2 = LoadType.REFRESH;
                    if (loadType == loadType2) {
                        accessorState.f(loadType2, null);
                    }
                    if (accessorState.b[loadType.ordinal()] == null) {
                        accessorState.c.b(new AccessorState.PendingRequest<>(loadType, pagingState));
                    } else {
                        z = false;
                    }
                    z2 = z;
                }
            }
            return Boolean.valueOf(z2);
        }
    }

    public static final class d extends fp1 implements y31<AccessorState<Key, Value>, jq3> {
        public final /* synthetic */ List<LoadType> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<LoadType> list) {
            super(1);
            this.a = list;
        }

        @Override // defpackage.y31
        public final jq3 invoke(Object obj) {
            AccessorState accessorState = (AccessorState) obj;
            kb.f(accessorState, "accessorState");
            LoadStates loadStatesB = accessorState.b();
            boolean z = loadStatesB.getRefresh() instanceof LoadState.Error;
            int length = accessorState.b.length - 1;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    accessorState.b[i] = null;
                    if (i2 > length) {
                        break;
                    }
                    i = i2;
                }
            }
            if (z) {
                List<LoadType> list = this.a;
                LoadType loadType = LoadType.REFRESH;
                list.add(loadType);
                accessorState.e(loadType, AccessorState.BlockState.UNBLOCKED);
            }
            if (loadStatesB.getAppend() instanceof LoadState.Error) {
                if (!z) {
                    this.a.add(LoadType.APPEND);
                }
                accessorState.a(LoadType.APPEND);
            }
            if (loadStatesB.getPrepend() instanceof LoadState.Error) {
                if (!z) {
                    this.a.add(LoadType.PREPEND);
                }
                accessorState.a(LoadType.PREPEND);
            }
            return jq3.a;
        }
    }

    static {
        new Companion(null);
    }

    public RemoteMediatorAccessImpl(xa0 xa0Var, RemoteMediator<Key, Value> remoteMediator) {
        kb.f(xa0Var, "scope");
        kb.f(remoteMediator, "remoteMediator");
        this.a = xa0Var;
        this.b = remoteMediator;
        this.c = new q0();
        this.d = new SingleRunner(false);
    }

    @Override // androidx.paging.RemoteMediatorAccessor
    public final ue3<LoadStates> getState() {
        return (w52) this.c.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.paging.RemoteMediatorAccessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object initialize(defpackage.x90<? super androidx.paging.RemoteMediator.InitializeAction> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.paging.RemoteMediatorAccessImpl.a
            if (r0 == 0) goto L13
            r0 = r5
            androidx.paging.RemoteMediatorAccessImpl$a r0 = (androidx.paging.RemoteMediatorAccessImpl.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            androidx.paging.RemoteMediatorAccessImpl$a r0 = new androidx.paging.RemoteMediatorAccessImpl$a
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            androidx.paging.RemoteMediatorAccessImpl r0 = r0.a
            defpackage.jk2.r(r5)
            goto L42
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            defpackage.jk2.r(r5)
            androidx.paging.RemoteMediator<Key, Value> r5 = r4.b
            r0.a = r4
            r0.d = r3
            java.lang.Object r5 = r5.initialize(r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            r0 = r4
        L42:
            r1 = r5
            androidx.paging.RemoteMediator$InitializeAction r1 = (androidx.paging.RemoteMediator.InitializeAction) r1
            androidx.paging.RemoteMediator$InitializeAction r2 = androidx.paging.RemoteMediator.InitializeAction.LAUNCH_INITIAL_REFRESH
            if (r1 != r2) goto L50
            q0 r0 = r0.c
            androidx.paging.RemoteMediatorAccessImpl$b r1 = androidx.paging.RemoteMediatorAccessImpl.b.a
            r0.a(r1)
        L50:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl.initialize(x90):java.lang.Object");
    }

    @Override // androidx.paging.RemoteMediatorConnection
    public final void requestLoad(LoadType loadType, PagingState<Key, Value> pagingState) {
        kb.f(loadType, "loadType");
        kb.f(pagingState, "pagingState");
        if (((Boolean) this.c.a(new c(loadType, pagingState))).booleanValue()) {
            if (WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()] == 1) {
                m80.f(this.a, null, 0, new gv2(this, null), 3);
            } else {
                m80.f(this.a, null, 0, new fv2(this, null), 3);
            }
        }
    }

    @Override // androidx.paging.RemoteMediatorConnection
    public final void retryFailed(PagingState<Key, Value> pagingState) {
        kb.f(pagingState, "pagingState");
        ArrayList arrayList = new ArrayList();
        this.c.a(new d(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            requestLoad((LoadType) it.next(), pagingState);
        }
    }
}
