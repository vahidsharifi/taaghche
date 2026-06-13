package ir.mservices.presentation.components.stickyListHeaders;

import android.view.View;
import ir.mservices.presentation.components.stickyListHeaders.StickyListHeadersListView;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnClickListener {
    public final /* synthetic */ StickyListHeadersListView a;

    public d(StickyListHeadersListView stickyListHeadersListView) {
        this.a = stickyListHeadersListView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StickyListHeadersListView stickyListHeadersListView = this.a;
        StickyListHeadersListView.f fVar = stickyListHeadersListView.y;
        stickyListHeadersListView.e.intValue();
        this.a.d.longValue();
        fVar.b();
    }
}
