package defpackage;

import android.os.Parcelable;
import android.view.View;
import android.widget.ListView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class vr extends tr {
    public static int i;
    public final RecyclerView c;
    public final vp d;
    public final LinearLayoutManager e;
    public final pk2 f;
    public final MainActivity g;
    public qm h;

    public vr(MainActivity mainActivity, RecyclerView recyclerView, ListView listView, pk2 pk2Var) {
        super(mainActivity, recyclerView);
        if (i == 0) {
            i = (int) recyclerView.getContext().getResources().getDimension(R.dimen.new_medium_padding);
        }
        this.c = recyclerView;
        vp vpVar = new vp(mainActivity, new qm());
        this.d = vpVar;
        this.f = pk2Var;
        this.g = mainActivity;
        recyclerView.setAdapter(vpVar);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(mainActivity, 0, true);
        this.e = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setClickable(true);
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new wp(mainActivity));
        if (pk2Var.a.getBoolean("PREFS_LONG_PRESS_RECOMMENDATION_FEATURE_DISCOVERY_FLAG", false)) {
            return;
        }
        listView.setOnScrollListener(new ur(this, listView));
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.c;
    }

    @Override // defpackage.tr
    public final void c(Parcelable parcelable) {
        this.h.scrollValue = parcelable;
    }
}
