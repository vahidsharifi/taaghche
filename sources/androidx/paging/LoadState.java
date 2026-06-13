package androidx.paging;

import com.google.firebase.messaging.Constants;
import defpackage.ah0;
import defpackage.kb;
import defpackage.p12;

/* JADX INFO: loaded from: classes.dex */
public abstract class LoadState {
    private final boolean endOfPaginationReached;

    public static final class Error extends LoadState {
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Throwable th) {
            super(false, null);
            kb.f(th, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            this.error = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof Error) {
                Error error = (Error) obj;
                if (getEndOfPaginationReached() == error.getEndOfPaginationReached() && kb.a(this.error, error.error)) {
                    return true;
                }
            }
            return false;
        }

        public final Throwable getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode() + (getEndOfPaginationReached() ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sbA = p12.a("Error(endOfPaginationReached=");
            sbA.append(getEndOfPaginationReached());
            sbA.append(", error=");
            sbA.append(this.error);
            sbA.append(')');
            return sbA.toString();
        }
    }

    public static final class Loading extends LoadState {
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(false, null);
        }

        public boolean equals(Object obj) {
            return (obj instanceof Loading) && getEndOfPaginationReached() == ((Loading) obj).getEndOfPaginationReached();
        }

        public int hashCode() {
            return getEndOfPaginationReached() ? 1231 : 1237;
        }

        public String toString() {
            StringBuilder sbA = p12.a("Loading(endOfPaginationReached=");
            sbA.append(getEndOfPaginationReached());
            sbA.append(')');
            return sbA.toString();
        }
    }

    public static final class NotLoading extends LoadState {
        public static final Companion Companion = new Companion(null);
        private static final NotLoading Complete = new NotLoading(true);
        private static final NotLoading Incomplete = new NotLoading(false);

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(ah0 ah0Var) {
                this();
            }

            public final NotLoading getComplete$paging_common() {
                return NotLoading.Complete;
            }

            public final NotLoading getIncomplete$paging_common() {
                return NotLoading.Incomplete;
            }
        }

        public NotLoading(boolean z) {
            super(z, null);
        }

        public boolean equals(Object obj) {
            return (obj instanceof NotLoading) && getEndOfPaginationReached() == ((NotLoading) obj).getEndOfPaginationReached();
        }

        public int hashCode() {
            return getEndOfPaginationReached() ? 1231 : 1237;
        }

        public String toString() {
            StringBuilder sbA = p12.a("NotLoading(endOfPaginationReached=");
            sbA.append(getEndOfPaginationReached());
            sbA.append(')');
            return sbA.toString();
        }
    }

    private LoadState(boolean z) {
        this.endOfPaginationReached = z;
    }

    public /* synthetic */ LoadState(boolean z, ah0 ah0Var) {
        this(z);
    }

    public final boolean getEndOfPaginationReached() {
        return this.endOfPaginationReached;
    }
}
