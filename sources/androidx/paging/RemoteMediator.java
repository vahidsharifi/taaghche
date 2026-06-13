package androidx.paging;

import defpackage.ah0;
import defpackage.kb;
import defpackage.x90;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalPagingApi
public abstract class RemoteMediator<Key, Value> {

    public enum InitializeAction {
        LAUNCH_INITIAL_REFRESH,
        SKIP_INITIAL_REFRESH
    }

    public static abstract class MediatorResult {

        public static final class Error extends MediatorResult {
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(Throwable th) {
                super(null);
                kb.f(th, "throwable");
                this.throwable = th;
            }

            public final Throwable getThrowable() {
                return this.throwable;
            }
        }

        public static final class Success extends MediatorResult {
            private final boolean endOfPaginationReached;

            public Success(boolean z) {
                super(null);
                this.endOfPaginationReached = z;
            }

            public final boolean endOfPaginationReached() {
                return this.endOfPaginationReached;
            }
        }

        private MediatorResult() {
        }

        public /* synthetic */ MediatorResult(ah0 ah0Var) {
            this();
        }
    }

    public static /* synthetic */ Object initialize$suspendImpl(RemoteMediator remoteMediator, x90 x90Var) {
        return InitializeAction.LAUNCH_INITIAL_REFRESH;
    }

    public Object initialize(x90<? super InitializeAction> x90Var) {
        return initialize$suspendImpl(this, x90Var);
    }

    public abstract Object load(LoadType loadType, PagingState<Key, Value> pagingState, x90<? super MediatorResult> x90Var);
}
