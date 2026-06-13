package defpackage;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class k32 extends tr {
    public static int f;
    public static int g;
    public final RecyclerView c;
    public final j32 d;
    public hi e;

    /* JADX WARN: Illegal instructions before constructor call */
    public k32(View view, MainActivity mainActivity) {
        RecyclerView recyclerView = (RecyclerView) view;
        super(mainActivity, recyclerView);
        this.c = recyclerView;
        if (f == 0) {
            f = view.getContext().getResources().getDimensionPixelSize(R.dimen.new_medium_padding);
            g = view.getContext().getResources().getDimensionPixelOffset(R.dimen.new_large_padding) - view.getContext().getResources().getDimensionPixelOffset(R.dimen.new_half_large_padding);
        }
        j32 j32Var = new j32(mainActivity, new hi());
        this.d = j32Var;
        recyclerView.setAdapter(j32Var);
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
