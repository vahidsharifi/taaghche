package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.checkInBox.a;
import ir.mservices.mybook.checkInBox.b;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j10 extends RecyclerView.OnScrollListener {
    public final /* synthetic */ b a;

    public j10(b bVar) {
        this.a = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
        List<zc> list;
        View viewFindSnapView;
        zc3 zc3Var = this.a.d;
        zc3Var.getClass();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int position = (layoutManager == null || (viewFindSnapView = zc3Var.findSnapView(layoutManager)) == null) ? 0 : layoutManager.getPosition(viewFindSnapView);
        if (!(position != -1) || (list = this.a.b) == null || list.size() == 0 || this.a.b.get(position) == null || this.a.b.get(position).center == null) {
            return;
        }
        a aVarA = a.a();
        b bVar = this.a;
        aVarA.b(b.a(bVar, bVar.b.get(position).center));
    }
}
