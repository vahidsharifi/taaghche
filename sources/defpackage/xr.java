package defpackage;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class xr extends tr {
    public static int f;
    public RecyclerView c;
    public bq d;
    public qm e;

    public xr(MainActivity mainActivity, RecyclerView recyclerView) {
        super(mainActivity, recyclerView);
        if (f == 0) {
            f = (int) recyclerView.getContext().getResources().getDimension(R.dimen.new_medium_padding);
        }
        this.c = recyclerView;
        bq bqVar = new bq(mainActivity, new qm());
        this.d = bqVar;
        this.c.setAdapter(bqVar);
        this.c.setLayoutManager(new LinearLayoutManager(mainActivity, 0, true));
        this.c.setClickable(true);
        this.c.setHasFixedSize(true);
        this.c.addItemDecoration(new wp(mainActivity));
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
