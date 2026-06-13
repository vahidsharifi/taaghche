package androidx.paging;

import androidx.paging.LoadState;
import defpackage.fp1;
import defpackage.hd;
import defpackage.i50;
import defpackage.kb;
import defpackage.qe2;
import defpackage.y31;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public final class AccessorState<Key, Value> {
    public final BlockState[] a;
    public final LoadState.Error[] b;
    public final hd<PendingRequest<Key, Value>> c;

    public enum BlockState {
        UNBLOCKED,
        COMPLETED,
        REQUIRES_REFRESH
    }

    public static final class PendingRequest<Key, Value> {
        private final LoadType loadType;
        private PagingState<Key, Value> pagingState;

        public PendingRequest(LoadType loadType, PagingState<Key, Value> pagingState) {
            kb.f(loadType, "loadType");
            kb.f(pagingState, "pagingState");
            this.loadType = loadType;
            this.pagingState = pagingState;
        }

        public final LoadType getLoadType() {
            return this.loadType;
        }

        public final PagingState<Key, Value> getPagingState() {
            return this.pagingState;
        }

        public final void setPagingState(PagingState<Key, Value> pagingState) {
            kb.f(pagingState, "<set-?>");
            this.pagingState = pagingState;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BlockState.values().length];
            iArr[BlockState.COMPLETED.ordinal()] = 1;
            iArr[BlockState.REQUIRES_REFRESH.ordinal()] = 2;
            iArr[BlockState.UNBLOCKED.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LoadType.values().length];
            iArr2[LoadType.REFRESH.ordinal()] = 1;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final class a extends fp1 implements y31<PendingRequest<Key, Value>, Boolean> {
        public final /* synthetic */ LoadType a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LoadType loadType) {
            super(1);
            this.a = loadType;
        }

        @Override // defpackage.y31
        public final Boolean invoke(Object obj) {
            PendingRequest pendingRequest = (PendingRequest) obj;
            kb.f(pendingRequest, "it");
            return Boolean.valueOf(pendingRequest.getLoadType() == this.a);
        }
    }

    public AccessorState() {
        int length = LoadType.values().length;
        BlockState[] blockStateArr = new BlockState[length];
        for (int i = 0; i < length; i++) {
            blockStateArr[i] = BlockState.UNBLOCKED;
        }
        this.a = blockStateArr;
        int length2 = LoadType.values().length;
        LoadState.Error[] errorArr = new LoadState.Error[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            errorArr[i2] = null;
        }
        this.b = errorArr;
        this.c = new hd<>();
    }

    public final void a(LoadType loadType) {
        kb.f(loadType, "loadType");
        i50.u(this.c, new a(loadType));
    }

    public final LoadStates b() {
        return new LoadStates(c(LoadType.REFRESH), c(LoadType.PREPEND), c(LoadType.APPEND));
    }

    public final LoadState c(LoadType loadType) {
        BlockState blockState = this.a[loadType.ordinal()];
        hd<PendingRequest<Key, Value>> hdVar = this.c;
        boolean z = false;
        if (!(hdVar instanceof Collection) || !hdVar.isEmpty()) {
            Iterator<PendingRequest<Key, Value>> it = hdVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().getLoadType() == loadType) {
                    z = true;
                    break;
                }
            }
        }
        if (z && blockState != BlockState.REQUIRES_REFRESH) {
            return LoadState.Loading.INSTANCE;
        }
        LoadState.Error error = this.b[loadType.ordinal()];
        if (error != null) {
            return error;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[blockState.ordinal()];
        if (i == 1) {
            return WhenMappings.$EnumSwitchMapping$1[loadType.ordinal()] == 1 ? LoadState.NotLoading.Companion.getIncomplete$paging_common() : LoadState.NotLoading.Companion.getComplete$paging_common();
        }
        if (i == 2) {
            return LoadState.NotLoading.Companion.getIncomplete$paging_common();
        }
        if (i == 3) {
            return LoadState.NotLoading.Companion.getIncomplete$paging_common();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final qe2<LoadType, PagingState<Key, Value>> d() {
        PendingRequest<Key, Value> next;
        Iterator<PendingRequest<Key, Value>> it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            PendingRequest<Key, Value> pendingRequest = next;
            if (pendingRequest.getLoadType() != LoadType.REFRESH && this.a[pendingRequest.getLoadType().ordinal()] == BlockState.UNBLOCKED) {
                break;
            }
        }
        PendingRequest<Key, Value> pendingRequest2 = next;
        if (pendingRequest2 == null) {
            return null;
        }
        return new qe2<>(pendingRequest2.getLoadType(), pendingRequest2.getPagingState());
    }

    public final void e(LoadType loadType, BlockState blockState) {
        kb.f(loadType, "loadType");
        kb.f(blockState, "state");
        this.a[loadType.ordinal()] = blockState;
    }

    public final void f(LoadType loadType, LoadState.Error error) {
        kb.f(loadType, "loadType");
        this.b[loadType.ordinal()] = error;
    }
}
