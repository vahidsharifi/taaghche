package ir.mservices.presentation.components.stickyListHeaders;

import android.view.View;
import ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnLongClickListener {
    public final /* synthetic */ StickyListHeadersListView a;

    public e(StickyListHeadersListView stickyListHeadersListView) {
        this.a = stickyListHeadersListView;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        StickyListHeadersListView stickyListHeadersListView = this.a;
        StickyListHeadersListView.f fVar = stickyListHeadersListView.y;
        stickyListHeadersListView.e.intValue();
        this.a.d.longValue();
        return fVar.a();
    }
}
