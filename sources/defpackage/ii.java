package defpackage;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class ii extends tr {
    public static int f;
    public static int g;
    public final RecyclerView c;
    public final gi d;
    public hi e;

    /* JADX WARN: Illegal instructions before constructor call */
    public ii(View view, MainActivity mainActivity) {
        RecyclerView recyclerView = (RecyclerView) view;
        super(mainActivity, recyclerView);
        this.c = recyclerView;
        if (f == 0) {
            f = view.getContext().getResources().getDimensionPixelSize(R.dimen.new_medium_padding);
            g = view.getContext().getResources().getDimensionPixelOffset(R.dimen.new_large_padding) - view.getContext().getResources().getDimensionPixelOffset(R.dimen.new_half_large_padding);
        }
        gi giVar = new gi(mainActivity, new hi());
        this.d = giVar;
        recyclerView.setAdapter(giVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(mainActivity, 0, true));
        recyclerView.setClickable(true);
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new wp(mainActivity));
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.c;
    }

    @Override // defpackage.tr
    public final void c(Parcelable parcelable) {
        this.e.scrollValue = parcelable;
    }
}
