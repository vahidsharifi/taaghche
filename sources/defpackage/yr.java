package defpackage;

import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class yr extends tr {
    public static int f;
    public RecyclerView c;
    public fq d;
    public qm e;

    public yr(FragmentActivity fragmentActivity, RecyclerView recyclerView) {
        super(fragmentActivity, recyclerView);
        if (f == 0) {
            f = (int) recyclerView.getContext().getResources().getDimension(R.dimen.new_medium_padding);
        }
        this.c = recyclerView;
        fq fqVar = new fq(fragmentActivity, new qm());
        this.d = fqVar;
        this.c.setAdapter(fqVar);
        this.c.setLayoutManager(new LinearLayoutManager(fragmentActivity, 0, true));
        this.c.setClickable(true);
        this.c.setHasFixedSize(true);
        this.c.addItemDecoration(new wp(fragmentActivity));
        qk3.b();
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
