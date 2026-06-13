package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.paging.PagingData;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.FragmentBasePaginationBinding;
import ir.mservices.presentation.components.CustomSwipeResfresh;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sj<Item> extends t42 {
    public static final /* synthetic */ int z = 0;
    public ViewGroup n;
    public FragmentBasePaginationBinding o;
    public LayoutInflater p;
    public NoConnectionLayoutBinding q;
    public boolean r;
    public boolean s;
    public Map<Integer, View> y = new LinkedHashMap();
    public final fi3 k = (fi3) t81.o(new a(this));
    public final fi3 l = (fi3) t81.o(new b(this));
    public final fi3 m = (fi3) t81.o(new c(this));

    public static final class a extends fp1 implements w31<xj<Item>> {
        public final /* synthetic */ sj<Item> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(sj<Item> sjVar) {
            super(0);
            this.a = sjVar;
        }

        @Override // defpackage.w31
        public final Object invoke() {
            return this.a.Z2();
        }
    }

    public static final class b extends fp1 implements w31<yj<Item>> {
        public final /* synthetic */ sj<Item> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(sj<Item> sjVar) {
            super(0);
            this.a = sjVar;
        }

        @Override // defpackage.w31
        public final Object invoke() {
            return this.a.R2();
        }
    }

    public static final class c extends fp1 implements w31<RecyclerView.ItemDecoration> {
        public final /* synthetic */ sj<Item> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(sj<Item> sjVar) {
            super(0);
            this.a = sjVar;
        }

        @Override // defpackage.w31
        public final RecyclerView.ItemDecoration invoke() {
            return this.a.S2();
        }
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    public void O2() {
        this.y.clear();
    }

    public final void P2(View view) {
        FragmentBasePaginationBinding fragmentBasePaginationBindingU2 = U2();
        fragmentBasePaginationBindingU2.centerContainer.removeAllViews();
        fragmentBasePaginationBindingU2.centerContainer.addView(view);
        fragmentBasePaginationBindingU2.centerContainer.setVisibility(0);
        fragmentBasePaginationBindingU2.swipeRefresh.setVisibility(8);
    }

    public abstract void Q2();

    public abstract yj<Item> R2();

    public abstract RecyclerView.ItemDecoration S2();

    public final xj<Item> T2() {
        return (xj) this.k.getValue();
    }

    public final FragmentBasePaginationBinding U2() {
        FragmentBasePaginationBinding fragmentBasePaginationBinding = this.o;
        if (fragmentBasePaginationBinding != null) {
            return fragmentBasePaginationBinding;
        }
        kb.m("binding");
        throw null;
    }

    public final yj<Item> V2() {
        return (yj) this.l.getValue();
    }

    public final LayoutInflater W2() {
        LayoutInflater layoutInflater = this.p;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        kb.m("inflater");
        throw null;
    }

    public final NoConnectionLayoutBinding X2() {
        NoConnectionLayoutBinding noConnectionLayoutBinding = this.q;
        if (noConnectionLayoutBinding != null) {
            return noConnectionLayoutBinding;
        }
        kb.m("noConnectionBinding");
        throw null;
    }

    public final void Y2() {
        NoConnectionLayoutBinding noConnectionLayoutBindingInflate = NoConnectionLayoutBinding.inflate(W2());
        kb.e(noConnectionLayoutBindingInflate, "inflate(inflater)");
        this.q = noConnectionLayoutBindingInflate;
        NoConnectionLayoutBinding noConnectionLayoutBindingX2 = X2();
        noConnectionLayoutBindingX2.getRoot().setBackgroundColor(qk3.b().S1(this.h));
        noConnectionLayoutBindingX2.title.setTextColor(qk3.b().Q1(this.h));
        noConnectionLayoutBindingX2.icon.setImageDrawable(qk3.b().G1(this.h));
        noConnectionLayoutBindingX2.retry.setOnClickListener(new qj(noConnectionLayoutBindingX2, this, 0));
    }

    public abstract xj<Item> Z2();

    public void a3() {
        ((LiveData) T2().e.getValue()).observe(this, new Observer() { // from class: rj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                sj sjVar = this.a;
                PagingData pagingData = (PagingData) obj;
                int i = sj.z;
                kb.f(sjVar, "this$0");
                yj yjVarV2 = sjVar.V2();
                Lifecycle lifecycle = sjVar.getLifecycle();
                kb.e(lifecycle, "lifecycle");
                kb.e(pagingData, "item");
                yjVarV2.submitData(lifecycle, pagingData);
            }
        });
    }

    public final void b3() {
        V2().refresh();
    }

    public final void c3() {
        FragmentBasePaginationBinding fragmentBasePaginationBindingU2 = U2();
        fragmentBasePaginationBindingU2.centerContainer.removeAllViews();
        fragmentBasePaginationBindingU2.centerContainer.setVisibility(8);
        fragmentBasePaginationBindingU2.swipeRefresh.setVisibility(0);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kb.f(context, "mactivity");
        super.onAttach(context);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        kb.e(layoutInflaterFrom, "from(context)");
        this.p = layoutInflaterFrom;
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(W2(), R.layout.fragment_base_pagination, null, false);
        kb.e(viewDataBindingInflate, "inflate(inflater, R.layo…_pagination, null, false)");
        this.o = (FragmentBasePaginationBinding) viewDataBindingInflate;
        U2().setLifecycleOwner(this);
        U2().setViewModel(T2());
        U2().recycler.setAdapter(V2().withLoadStateFooter(new he2(new tj(this))));
        U2().recycler.addOnScrollListener(new uj(this));
        V2().addLoadStateListener(new vj(this));
        U2().recycler.addItemDecoration((RecyclerView.ItemDecoration) this.m.getValue());
        a3();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        View root = U2().getRoot();
        kb.d(root, "null cannot be cast to non-null type android.view.ViewGroup");
        this.n = (ViewGroup) root;
        CustomSwipeResfresh customSwipeResfresh = U2().swipeRefresh;
        customSwipeResfresh.setColorSchemeResources(R.color.green);
        if (this instanceof nk1) {
            customSwipeResfresh.setOnRefreshListener(new ay1(this));
        }
        ViewGroup viewGroup2 = this.n;
        if (viewGroup2 != null) {
            viewGroup2.setBackgroundColor(0);
            return U2().getRoot();
        }
        kb.m("rootView");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        O2();
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return "";
    }
}
