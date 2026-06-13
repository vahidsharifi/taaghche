package androidx.paging;

import androidx.annotation.VisibleForTesting;
import defpackage.fp1;
import defpackage.i50;
import defpackage.kb;
import defpackage.w31;
import defpackage.y31;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class InvalidatingPagingSourceFactory<Key, Value> implements w31<PagingSource<Key, Value>> {
    private final w31<PagingSource<Key, Value>> pagingSourceFactory;
    private final CopyOnWriteArrayList<PagingSource<Key, Value>> pagingSources;

    public static final class a extends fp1 implements y31<PagingSource<Key, Value>, Boolean> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.y31
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(((PagingSource) obj).getInvalid());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InvalidatingPagingSourceFactory(w31<? extends PagingSource<Key, Value>> w31Var) {
        kb.f(w31Var, "pagingSourceFactory");
        this.pagingSourceFactory = w31Var;
        this.pagingSources = new CopyOnWriteArrayList<>();
    }

    @VisibleForTesting
    public static /* synthetic */ void getPagingSources$paging_common$annotations() {
    }

    public final CopyOnWriteArrayList<PagingSource<Key, Value>> getPagingSources$paging_common() {
        return this.pagingSources;
    }

    public final void invalidate() {
        for (PagingSource<Key, Value> pagingSource : this.pagingSources) {
            if (!pagingSource.getInvalid()) {
                pagingSource.invalidate();
            }
        }
        i50.u(this.pagingSources, a.a);
    }

    @Override // defpackage.w31
    public PagingSource<Key, Value> invoke() {
        PagingSource<Key, Value> pagingSourceInvoke = this.pagingSourceFactory.invoke();
        getPagingSources$paging_common().add(pagingSourceInvoke);
        return pagingSourceInvoke;
    }
}
