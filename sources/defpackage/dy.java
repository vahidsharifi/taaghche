package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.Nullable;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.MyCategoriesListAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class dy extends ga1 {
    public static final /* synthetic */ int s = 0;
    public ListView p;
    public MyCategoriesListAdapter q;
    public boolean r = true;

    public class a implements AbsListView.OnScrollListener {
        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
            if (dy.this.p.canScrollVertically(-1)) {
                dy.this.h.a0();
            } else {
                dy.this.h.Z();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i) {
        }
    }

    @Override // defpackage.t42
    public final void J2(boolean z) {
        MyCategoriesListAdapter myCategoriesListAdapter = this.q;
        if (myCategoriesListAdapter.g) {
            return;
        }
        try {
            if (z) {
                myCategoriesListAdapter.i(0, new rx(myCategoriesListAdapter), false);
            } else {
                myCategoriesListAdapter.e(myCategoriesListAdapter.f.get(0));
                myCategoriesListAdapter.d.clear();
                myCategoriesListAdapter.f(0);
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.t42
    public final boolean K2() {
        return true;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ListView listView = new ListView(this.h);
        this.p = listView;
        listView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.p.setDividerHeight(0);
        this.p.setOnScrollListener(new a());
        if (this.r) {
            this.r = false;
            int i = 1;
            this.q = new MyCategoriesListAdapter(this.h, this.p, new so(this, i), new qy1(this, i));
        }
        this.p.setAdapter((ListAdapter) this.q);
        MyCategoriesListAdapter myCategoriesListAdapter = this.q;
        ListView listView2 = this.p;
        myCategoriesListAdapter.l = listView2;
        return listView2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<hy>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList, java.util.List<hy>] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList, java.util.List<hy>] */
    @Override // defpackage.t42
    public final boolean u2() {
        ?? r1;
        MyCategoriesListAdapter myCategoriesListAdapter = this.q;
        boolean z = myCategoriesListAdapter.g;
        if (z) {
            return false;
        }
        if (z || (r1 = myCategoriesListAdapter.c) == 0 || r1.size() == 0 || ((hy) myCategoriesListAdapter.c.get(0)).viewType == 2 || ((hy) myCategoriesListAdapter.c.get(0)).viewType == 3) {
            return true;
        }
        myCategoriesListAdapter.i(0, new qx(myCategoriesListAdapter), false);
        return true;
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        MyCategoriesListAdapter myCategoriesListAdapter = this.q;
        return (myCategoriesListAdapter == null || myCategoriesListAdapter.g) ? getString(R.string.category) : myCategoriesListAdapter.h.title;
    }
}
