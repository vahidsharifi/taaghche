package defpackage;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;
import ir.mservices.presentation.components.CustomListView;
import ir.mservices.presentation.components.CustomSwipeResfresh;
import ir.mservices.presentation.views.ButtonWithLoading;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xq0<Item> extends t42 {
    public static final /* synthetic */ int I = 0;
    public CustomListView k;
    public FrameLayout l;
    public CustomSwipeResfresh m;
    public View n;
    public tq0<Item> o;
    public es<Item> p;
    public List<gv3> q;
    public boolean s;
    public int r = 0;
    public boolean y = true;
    public boolean z = true;
    public boolean A = true;
    public boolean B = true;
    public int C = 0;
    public int D = 0;
    public int E = 0;
    public int F = 0;
    public boolean G = false;
    public b H = new b();

    public class a implements AbsListView.OnScrollListener {
        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
            if (xq0.this.k.canScrollVertically(-1)) {
                xq0.this.h.a0();
            } else {
                xq0.this.h.Z();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i) {
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            xq0 xq0Var = xq0.this;
            if (xq0Var.B) {
                xq0Var.B = false;
                xq0Var.getClass();
                xq0.this.getClass();
            }
            xq0.this.k.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    @Override // defpackage.t42
    public void J2(boolean z) {
        CustomListView customListView = this.k;
        if (customListView == null) {
            return;
        }
        if (z) {
            customListView.smoothScrollToPosition(0);
        } else {
            customListView.setSelection(0);
        }
    }

    public final void O2(View... viewArr) {
        this.G = true;
        this.l.removeAllViews();
        for (View view : viewArr) {
            this.l.addView(view);
        }
        this.l.setVisibility(0);
        this.m.setVisibility(8);
    }

    public final void P2() {
        if (!(this instanceof ch3)) {
            if ((this instanceof bz0) && wv2.l() && this.c.g().readingTimeShow.booleanValue()) {
                return;
            }
            View viewInflate = this.h.getLayoutInflater().inflate(R.layout.fragment_inner_page_no_connection, (ViewGroup) null, false);
            d3(viewInflate);
            O2(viewInflate);
            return;
        }
        View viewInflate2 = this.h.getLayoutInflater().inflate(R.layout.fragment_infinity_page_no_connection, (ViewGroup) null, false);
        ImageView imageView = (ImageView) viewInflate2.findViewById(R.id.arrow);
        ow2 ow2VarF = qk2.f(this.h);
        Drawable drawable = ContextCompat.getDrawable(this.h, R.drawable.arrow_down_gif);
        ew2<Drawable> ew2VarC = ow2VarF.c();
        ew2VarC.K = drawable;
        ew2VarC.M = true;
        ew2VarC.x(sw2.x(el0.a)).B(imageView);
        ((TextView) viewInflate2.findViewById(R.id.txtLibrary)).setTextColor(qk3.b().S(this.h));
        d3(viewInflate2);
        O2(viewInflate2);
    }

    public final void Q2(List<Item> list) {
        CustomSwipeResfresh customSwipeResfresh;
        tq0<Item> tq0Var = this.o;
        tq0Var.getClass();
        if (list == null || list.size() == 0) {
            tq0Var.e(false);
            tq0Var.d();
            tq0Var.f();
        } else {
            ((es) tq0Var.h).c(list);
            tq0Var.d();
            tq0Var.f();
        }
        if (f3() && (customSwipeResfresh = this.m) != null && customSwipeResfresh.isRefreshing()) {
            new Handler().post(new d70(this, 6));
        }
    }

    public int R2() {
        return 0;
    }

    public abstract int S2();

    public View T2(Object obj, View view) {
        return null;
    }

    public View U2() {
        return null;
    }

    public abstract View V2(Item item, View view, int i, int i2, ViewGroup viewGroup);

    public int W2(Item item) {
        return 0;
    }

    public final int X2() {
        return this.o.getCount();
    }

    public View Y2(ViewGroup viewGroup) {
        if (this.o.getCount() != 1) {
            return this.h.n.inflate(R.layout.row_loading_small_dark, viewGroup, false);
        }
        View viewInflate = this.h.n.inflate(R.layout.row_loading_big_dark, viewGroup, false);
        int iG = qk2.g(this.h);
        float dimension = this.h.getResources().getDimension(R.dimen.tab_bar_height);
        float dimension2 = ((((int) this.h.getResources().getDimension(R.dimen.action_bar_height)) + dimension) * 2.0f) + this.h.getResources().getDimension(R.dimen.action_bar_height);
        float dimensionPixelSize = C2() ? 0 : this.h.getResources().getDimensionPixelSize(R.dimen.action_bar_height);
        if (G2()) {
            viewInflate.setLayoutParams(new AbsListView.LayoutParams(-1, (int) (iG - dimension2)));
        } else {
            viewInflate.setLayoutParams(new AbsListView.LayoutParams(-1, (int) ((qk2.g(this.h) - dimension) + dimensionPixelSize)));
        }
        return viewInflate;
    }

    public abstract uq0<Item> Z2();

    public int a3() {
        return 0;
    }

    public View b3(ViewGroup viewGroup) {
        return null;
    }

    public boolean c3() {
        return this.y;
    }

    public final void d3(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.icon);
        final ButtonWithLoading buttonWithLoading = (ButtonWithLoading) view.findViewById(R.id.retry);
        buttonWithLoading.setOnClickListener(new View.OnClickListener() { // from class: vq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                xq0 xq0Var = this.a;
                ButtonWithLoading buttonWithLoading2 = buttonWithLoading;
                int i = xq0.I;
                xq0Var.getClass();
                buttonWithLoading2.c();
                if (!wv2.m()) {
                    new Handler().postDelayed(new ry1(buttonWithLoading2, 4), 300L);
                    return;
                }
                xq0Var.n3();
                xq0Var.j3();
                buttonWithLoading2.a();
            }
        });
        view.setBackgroundColor(qk3.b().S1(this.h));
        imageView.setImageResource(qk3.b().h0());
        ((TextView) view.findViewById(R.id.title)).setTextColor(qk3.b().Q1(this.h));
    }

    public abstract boolean e3();

    public boolean f3() {
        return this instanceof pp;
    }

    public final void g3() {
        this.o.notifyDataSetChanged();
    }

    public abstract List<gv3> h3();

    public boolean i3() {
        this.m.setRefreshing(false);
        return false;
    }

    public void j3() {
    }

    public final void k3(Item item) {
        ((es) this.o.h).remove(item);
    }

    public final void l3() {
        this.G = false;
        this.l.removeAllViews();
        this.l.setVisibility(8);
        this.m.setVisibility(0);
    }

    public final void m3() {
        View view = this.n;
        if (view != null) {
            this.k.removeHeaderView(view);
        }
        if (f3()) {
            CustomSwipeResfresh customSwipeResfresh = this.m;
        }
        this.C = 0;
    }

    public void n3() {
        if (this.o == null) {
            return;
        }
        l3();
        tq0<Item> tq0Var = this.o;
        ((es) tq0Var.h).k();
        tq0Var.g.reset();
        tq0Var.k = false;
        tq0Var.e(true);
        tq0Var.notifyDataSetChanged();
        r3();
    }

    public final void o3() {
        if (isAdded()) {
            n3();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.p.m(h3());
        tq0<Item> tq0Var = this.o;
        ((es) tq0Var.h).j();
        tq0Var.notifyDataSetChanged();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        this.s = e3();
        this.q = h3();
        this.r = S2();
        List<gv3> list = this.q;
        if (list == null || list.size() == 0) {
            this.r = 0;
        } else {
            Iterator<gv3> it = this.q.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (it.next().a == this.r) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                this.r = this.q.get(0).a;
            }
        }
        View viewU2 = U2();
        this.n = viewU2;
        if (viewU2 != null) {
            viewU2.setClickable(true);
        }
        if (Build.VERSION.SDK_INT >= 18) {
            View.MeasureSpec.makeMeasureSpec(-1, Integer.MIN_VALUE);
            View.MeasureSpec.makeMeasureSpec(-2, Integer.MIN_VALUE);
        } else {
            View.MeasureSpec.makeMeasureSpec(-1, 1073741824);
            View.MeasureSpec.makeMeasureSpec(-2, 1073741824);
        }
        this.p = new yq0(this, getActivity(), this.q, this.r);
        this.o = new zq0(this, requireActivity(), this.p, Z2(), this.s);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.fragment_spinner_list_footer, viewGroup, false);
        this.k = (CustomListView) viewGroup2.findViewById(R.id.endlessFragment_List);
        this.l = (FrameLayout) viewGroup2.findViewById(R.id.centerContainer);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.findViewById(R.id.endlessFragment_footer);
        View viewB3 = b3(viewGroup);
        if (viewB3 != null) {
            viewGroup3.addView(viewB3);
        } else {
            viewGroup3.setVisibility(8);
        }
        CustomSwipeResfresh customSwipeResfresh = (CustomSwipeResfresh) viewGroup2.findViewById(R.id.swipeRefresh);
        this.m = customSwipeResfresh;
        customSwipeResfresh.setColorSchemeResources(R.color.green);
        this.m.setEnabled(f3());
        if (f3()) {
            this.m.setOnRefreshListener(new g6(this));
        }
        if (c3()) {
            this.k.setOnScrollListener(new a());
        }
        viewGroup2.setBackgroundColor(R2());
        View view = this.n;
        if (view != null) {
            this.k.addHeaderView(view);
        }
        this.k.setAdapter((ListAdapter) this.o);
        return viewGroup2;
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.p.m(h3());
        tq0<Item> tq0Var = this.o;
        getResources().getConfiguration();
        ((es) tq0Var.h).j();
        tq0Var.notifyDataSetChanged();
        if (this.G) {
            this.G = false;
            o3();
        }
    }

    public final void p3() {
        CustomSwipeResfresh customSwipeResfresh;
        tq0<Item> tq0Var = this.o;
        tq0Var.e(false);
        tq0Var.d();
        tq0Var.f();
        if (f3() && (customSwipeResfresh = this.m) != null && customSwipeResfresh.isRefreshing()) {
            new Handler().post(new w1(this, 6));
        }
    }

    public final void q3(Item item) {
        ((es) this.o.h).l(item);
    }

    public final void r3() {
        try {
            m3();
            View viewU2 = U2();
            this.n = viewU2;
            if (viewU2 != null) {
                if (!(this instanceof bz0)) {
                    View viewU22 = U2();
                    this.n = viewU22;
                    viewU22.setClickable(true);
                    this.k.addHeaderView(this.n);
                } else if (this.c.g().readingTimeShow.booleanValue()) {
                    this.n.setClickable(true);
                    this.k.addHeaderView(this.n);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
