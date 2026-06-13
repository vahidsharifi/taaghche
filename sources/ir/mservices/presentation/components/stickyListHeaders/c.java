package ir.mservices.presentation.components.stickyListHeaders;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnLongClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public c(a aVar, int i) {
        this.b = aVar;
        this.a = i;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        a aVar = this.b;
        if (aVar.g == null || this.a >= aVar.getCount()) {
            return false;
        }
        this.b.b.b(this.a);
        return StickyListHeadersListView.this.y.a();
    }
}
