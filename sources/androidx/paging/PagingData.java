package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PageEvent;
import defpackage.ah0;
import defpackage.fm1;
import defpackage.kb;
import defpackage.tz0;
import defpackage.xz0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PagingData<T> {
    public static final Companion Companion = new Companion(null);
    private static final PagingData<Object> EMPTY;
    private static final UiReceiver NOOP_RECEIVER;
    private final tz0<PageEvent<T>> flow;
    private final UiReceiver receiver;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ah0 ah0Var) {
            this();
        }

        public static /* synthetic */ void getEMPTY$paging_common$annotations() {
        }

        public final <T> PagingData<T> empty() {
            return (PagingData<T>) getEMPTY$paging_common();
        }

        public final <T> PagingData<T> from(List<? extends T> list) {
            kb.f(list, "data");
            PageEvent.Insert.Companion companion = PageEvent.Insert.Companion;
            List listL = fm1.l(new TransformablePage(0, list));
            LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.Companion;
            return new PagingData<>(new xz0(PageEvent.Insert.Companion.Refresh$default(companion, listL, 0, 0, new LoadStates(companion2.getIncomplete$paging_common(), companion2.getComplete$paging_common(), companion2.getComplete$paging_common()), null, 16, null)), getNOOP_RECEIVER$paging_common());
        }

        public final PagingData<Object> getEMPTY$paging_common() {
            return PagingData.EMPTY;
        }

        public final UiReceiver getNOOP_RECEIVER$paging_common() {
            return PagingData.NOOP_RECEIVER;
        }
    }

    static {
        UiReceiver uiReceiver = new UiReceiver() { // from class: androidx.paging.PagingData$Companion$NOOP_RECEIVER$1
            @Override // androidx.paging.UiReceiver
            public void accessHint(ViewportHint viewportHint) {
                kb.f(viewportHint, "viewportHint");
            }

            @Override // androidx.paging.UiReceiver
            public void refresh() {
            }

            @Override // androidx.paging.UiReceiver
            public void retry() {
            }
        };
        NOOP_RECEIVER = uiReceiver;
        EMPTY = new PagingData<>(new xz0(PageEvent.Insert.Companion.getEMPTY_REFRESH_LOCAL()), uiReceiver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PagingData(tz0<? extends PageEvent<T>> tz0Var, UiReceiver uiReceiver) {
        kb.f(tz0Var, "flow");
        kb.f(uiReceiver, "receiver");
        this.flow = tz0Var;
        this.receiver = uiReceiver;
    }

    public static final <T> PagingData<T> empty() {
        return Companion.empty();
    }

    public static final <T> PagingData<T> from(List<? extends T> list) {
        return Companion.from(list);
    }

    public final tz0<PageEvent<T>> getFlow$paging_common() {
        return this.flow;
    }

    public final UiReceiver getReceiver$paging_common() {
        return this.receiver;
    }
}
