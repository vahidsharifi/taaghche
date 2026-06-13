package defpackage;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class wr extends tr {
    public static int f;
    public RecyclerView c;
    public up d;
    public qm e;

    public wr(MainActivity mainActivity, RecyclerView recyclerView) {
        super(mainActivity, recyclerView);
        if (f == 0) {
            f = (int) recyclerView.getContext().getResources().getDimension(R.dimen.new_medium_padding);
        }
        this.c = recyclerView;
        up upVar = new up(mainActivity, new qm());
        this.d = upVar;
        this.c.setAdapter(upVar);
        this.c.setLayoutManager(new LinearLayoutManager(mainActivity, 0, true));
        this.c.setClickable(true);
        this.c.setHasFixedSize(true);
        this.c.addItemDecoration(new wp(mainActivity));
        this.c.setNestedScrollingEnabled(false);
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
