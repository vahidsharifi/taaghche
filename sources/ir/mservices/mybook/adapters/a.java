package ir.mservices.mybook.adapters;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import defpackage.ew2;
import defpackage.gt2;
import defpackage.hy;
import defpackage.ic;
import defpackage.ma0;
import defpackage.mx;
import defpackage.nx;
import defpackage.oi3;
import defpackage.pk0;
import defpackage.px;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.um1;
import defpackage.wv2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.MyCategoriesListAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends BaseAdapter {
    public oi3 a;
    public final Activity b;
    public SparseArray<hy> f;
    public um1 j;
    public final Stack<Integer> d = new Stack<>();
    public boolean e = false;
    public boolean g = true;
    public hy h = null;
    public boolean i = false;
    public List<hy> c = new ArrayList();

    public a(Activity activity, oi3 oi3Var, SparseArray<hy> sparseArray) {
        this.b = activity;
        this.a = oi3Var;
        this.f = sparseArray;
        this.a = oi3Var;
        c();
        d();
        this.j = this.a.j.b(gt2.class).a(new mx(this, 0));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hy>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<hy>] */
    public final void c() {
        ?? r0 = this.c;
        if (r0 == 0) {
            this.c = new ArrayList();
        } else {
            r0.clear();
        }
        this.c.add(new hy(0, new pk0(), 0, null, null, null, 2));
        notifyDataSetChanged();
    }

    public final void d() {
        if (this.f == null) {
            this.f = new SparseArray<>();
        }
        if (this.f.size() != 0) {
            e(this.f.get(0));
        } else if (wv2.m()) {
            this.a.b.q(new px(this));
        } else {
            g();
        }
    }

    public abstract void e(hy hyVar);

    public abstract void f(int i);

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hy>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<hy>] */
    public final void g() {
        ?? r0 = this.c;
        if (r0 == 0) {
            this.c = new ArrayList();
        } else {
            r0.clear();
        }
        this.c.add(new hy(0, new pk0(), 0, null, null, null, 3));
        notifyDataSetChanged();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hy>] */
    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.size();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hy>] */
    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.c.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hy>] */
    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        return ((hy) this.c.get(i)).viewType;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.ArrayList, java.util.List<hy>] */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        MyCategoriesListAdapter.CategoryViewHolder categoryViewHolder;
        hy hyVar = (hy) this.c.get(i);
        int itemViewType = getItemViewType(i);
        MyCategoriesListAdapter myCategoriesListAdapter = (MyCategoriesListAdapter) this;
        int i2 = 0;
        if (itemViewType == 0) {
            if (view != null) {
                categoryViewHolder = (MyCategoriesListAdapter.CategoryViewHolder) view.getTag();
            } else {
                view = LayoutInflater.from(myCategoriesListAdapter.k).inflate(R.layout.item_categories, (ViewGroup) null, false);
                categoryViewHolder = new MyCategoriesListAdapter.CategoryViewHolder(myCategoriesListAdapter, view);
                view.setTag(categoryViewHolder);
            }
            categoryViewHolder.categoryTitle.setText(hyVar.title);
            if (hyVar.children != null) {
                categoryViewHolder.categoryArrow.setVisibility(0);
                String str = hyVar.color;
                if (str != null) {
                    categoryViewHolder.categoryArrow.setColorFilter(ma0.o(str));
                } else {
                    categoryViewHolder.categoryArrow.setColorFilter(qk3.b().Q1(myCategoriesListAdapter.k));
                }
            } else {
                categoryViewHolder.categoryArrow.setVisibility(8);
            }
            String str2 = hyVar.color;
            if (str2 != null) {
                categoryViewHolder.categoryTitle.setTextColor(ma0.o(str2));
            } else {
                categoryViewHolder.categoryTitle.setTextColor(qk3.b().Q1(myCategoriesListAdapter.k));
            }
            categoryViewHolder.icon.setVisibility(0);
            String str3 = hyVar.color;
            if (str3 != null) {
                categoryViewHolder.icon.setColorFilter(ma0.o(str3));
            } else {
                categoryViewHolder.icon.setColorFilter(qk3.b().Q1(myCategoriesListAdapter.k));
            }
            if (ma0.m(hyVar.iconUrl)) {
                categoryViewHolder.icon.setVisibility(8);
            } else {
                ew2<Drawable> ew2VarN = qk2.f(myCategoriesListAdapter.k).n(ma0.e(hyVar.iconUrl, 0, qk2.c(25.0f, myCategoriesListAdapter.k)));
                ma0.e(hyVar.iconUrl, 0, qk2.c(25.0f, myCategoriesListAdapter.k));
                ew2VarN.q(ic.g()).B(categoryViewHolder.icon);
            }
        } else if (itemViewType == 2) {
            view = LayoutInflater.from(myCategoriesListAdapter.k).inflate(R.layout.row_loading_big_dark, (ViewGroup) null, false);
            view.setLayoutParams(new AbsListView.LayoutParams(-1, (int) (qk2.g(myCategoriesListAdapter.k) - myCategoriesListAdapter.k.getResources().getDimension(R.dimen.tab_bar_height))));
        } else if (itemViewType == 3) {
            view = LayoutInflater.from(myCategoriesListAdapter.k).inflate(R.layout.item_categories_error, (ViewGroup) null, false);
            view.setLayoutParams(new AbsListView.LayoutParams(-1, (int) (qk2.g(myCategoriesListAdapter.k) - myCategoriesListAdapter.k.getResources().getDimension(R.dimen.tab_bar_height))));
        }
        view.setClickable(true);
        view.setOnClickListener(new nx(this, i, i2));
        if (this.e) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 4;
    }

    public abstract void h(boolean z);

    public abstract void i(int i, Runnable runnable, boolean z);
}
