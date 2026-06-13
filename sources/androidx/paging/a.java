package androidx.paging;

import androidx.paging.DataSource;
import defpackage.kb;
import defpackage.n41;
import defpackage.w41;
import defpackage.z41;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements DataSource.InvalidatedCallback, w41 {
    public final /* synthetic */ LegacyPagingSource<Object, Object> a;

    public a(LegacyPagingSource<Object, Object> legacyPagingSource) {
        this.a = legacyPagingSource;
    }

    @Override // defpackage.w41
    public final n41<?> a() {
        return new z41(0, this.a, LegacyPagingSource.class, "invalidate", "invalidate()V");
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof DataSource.InvalidatedCallback) && (obj instanceof w41)) {
            return kb.a(a(), ((w41) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    @Override // androidx.paging.DataSource.InvalidatedCallback
    public final void onInvalidated() {
        this.a.invalidate();
    }
}
