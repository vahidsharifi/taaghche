package defpackage;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.recyclerview.layoutmanager.BaseLinearLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class i32 extends tr {
    public final MainActivity c;
    public final View d;
    public bb3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i32(MainActivity mainActivity, View view) {
        super(mainActivity, (RecyclerView) view.getRootView().findViewById(R.id.rvItemBooksBox));
        kb.f(mainActivity, "activity");
        kb.f(view, "itemView");
        this.c = mainActivity;
        this.d = view;
        BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(mainActivity, 2, true, true);
        bb3 bb3Var = new bb3(null);
        this.e = bb3Var;
        RecyclerView recyclerView = this.b;
        kb.e(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(baseLinearLayoutManager);
        recyclerView.setItemViewCacheSize(30);
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(bb3Var);
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.d;
    }

    @Override // defpackage.tr
    public final void c(Parcelable parcelable) {
    }
}
