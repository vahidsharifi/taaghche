package ir.mservices.presentation.components.stickyListHeaders;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public b(a aVar, int i) {
        this.b = aVar;
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a aVar = this.b;
        if (aVar.g == null || this.a >= aVar.getCount()) {
            return;
        }
        this.b.b.b(this.a);
        StickyListHeadersListView.this.y.b();
    }
}
