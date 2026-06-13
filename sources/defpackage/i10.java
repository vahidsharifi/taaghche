package defpackage;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.checkInBox.a;
import ir.mservices.mybook.checkInBox.b;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i10 extends RecyclerView.OnScrollListener {
    public final /* synthetic */ b a;

    public i10(b bVar) {
        this.a = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
        List<zc> list;
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
        if (!(iFindFirstVisibleItemPosition != -1) || (list = this.a.b) == null || list.size() == 0 || this.a.b.get(iFindFirstVisibleItemPosition) == null || this.a.b.get(iFindFirstVisibleItemPosition).center == null) {
            return;
        }
        a aVarA = a.a();
        b bVar = this.a;
        aVarA.b(b.a(bVar, bVar.b.get(iFindFirstVisibleItemPosition).center));
    }
}
