package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class ex extends RecyclerView.OnScrollListener {
    public boolean a;
    public final /* synthetic */ gx b;

    public ex(gx gxVar) {
        this.b = gxVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        kb.f(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            gx gxVar = this.b;
            if (jCurrentTimeMillis - gxVar.j > 500) {
                int iA = gxVar.a();
                gx gxVar2 = this.b;
                if (iA < gxVar2.g) {
                    recyclerView.post(new dx(gxVar2, 0));
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Parcelable parcelableOnSaveInstanceState;
        kb.f(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 == 0) {
            return;
        }
        int iFindFirstVisibleItemPosition = this.b.d.findFirstVisibleItemPosition();
        if (!recyclerView.canScrollVertically(1) && iFindFirstVisibleItemPosition > 0 && !this.a) {
            this.a = true;
            gx gxVar = this.b;
            gxVar.b.k(gxVar.m);
        } else if (!this.b.n) {
            this.a = false;
        }
        gx gxVar2 = this.b;
        kx kxVar = gxVar2.b;
        gxVar2.a();
        j1 j1Var = this.b.k;
        vs2 vs2Var = null;
        kxVar.q(recyclerView);
        gx gxVar3 = this.b;
        int iA = gxVar3.a();
        gxVar3.c(iA);
        boolean zE = gxVar3.e(iA);
        SparseArray<vs2> sparseArray = gxVar3.b.c;
        int i3 = gxVar3.m;
        RecyclerView.LayoutManager layoutManager = gxVar3.i.getLayoutManager();
        if (layoutManager != null && (parcelableOnSaveInstanceState = layoutManager.onSaveInstanceState()) != null) {
            vs2Var = new vs2(parcelableOnSaveInstanceState, gxVar3.l, gxVar3.n, zE);
        }
        sparseArray.put(i3, vs2Var);
    }
}
