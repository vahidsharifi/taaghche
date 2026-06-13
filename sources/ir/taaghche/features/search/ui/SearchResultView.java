package ir.taaghche.features.search.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.b53;
import defpackage.c53;
import defpackage.d53;
import defpackage.e53;
import defpackage.f53;
import defpackage.fi0;
import defpackage.fy;
import defpackage.ic;
import defpackage.jq3;
import defpackage.kb;
import defpackage.lz1;
import defpackage.m41;
import defpackage.m80;
import defpackage.mc;
import defpackage.n43;
import defpackage.nh3;
import defpackage.oh3;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.ql0;
import defpackage.ux;
import defpackage.y31;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;
import ir.taaghche.features.search.databinding.SearchResultBinding;
import ir.taaghche.features.search.ui.SearchResultView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SearchResultView extends FrameLayout {
    public static final /* synthetic */ int j = 0;
    public mc a;
    public SearchResultBinding b;
    public List<String> c;
    public ux d;
    public nh3 e;
    public m41<? super n43, ? super Integer, jq3> f;
    public y31<? super Integer, jq3> g;
    public int h;
    public String i;

    public SearchResultView(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet);
        this.c = new ArrayList();
        this.i = "";
        e();
    }

    public final void a() {
        this.h = 0;
        fi0 fi0Var = ql0.a;
        m80.f(ic.b(lz1.a), null, 0, new f53(this, null), 3);
    }

    public final void b(boolean z) {
        TextView textView;
        if (z) {
            SearchResultBinding searchResultBinding = this.b;
            textView = searchResultBinding != null ? searchResultBinding.txtMessage : null;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        SearchResultBinding searchResultBinding2 = this.b;
        textView = searchResultBinding2 != null ? searchResultBinding2.txtMessage : null;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void c(boolean z) {
        RecyclerView recyclerView;
        if (z) {
            SearchResultBinding searchResultBinding = this.b;
            ShimmerFrameLayout shimmerFrameLayout = searchResultBinding != null ? searchResultBinding.categoryShimmerContainer : null;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setVisibility(0);
            }
            SearchResultBinding searchResultBinding2 = this.b;
            carbon.widget.RecyclerView recyclerView2 = searchResultBinding2 != null ? searchResultBinding2.categoryRCV : null;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            SearchResultBinding searchResultBinding3 = this.b;
            ShimmerFrameLayout shimmerFrameLayout2 = searchResultBinding3 != null ? searchResultBinding3.suggestionShimmerContainer : null;
            if (shimmerFrameLayout2 != null) {
                shimmerFrameLayout2.setVisibility(0);
            }
            SearchResultBinding searchResultBinding4 = this.b;
            recyclerView = searchResultBinding4 != null ? searchResultBinding4.searchRCV : null;
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(0);
            return;
        }
        SearchResultBinding searchResultBinding5 = this.b;
        ShimmerFrameLayout shimmerFrameLayout3 = searchResultBinding5 != null ? searchResultBinding5.categoryShimmerContainer : null;
        if (shimmerFrameLayout3 != null) {
            shimmerFrameLayout3.setVisibility(8);
        }
        SearchResultBinding searchResultBinding6 = this.b;
        carbon.widget.RecyclerView recyclerView3 = searchResultBinding6 != null ? searchResultBinding6.categoryRCV : null;
        if (recyclerView3 != null) {
            recyclerView3.setVisibility(8);
        }
        SearchResultBinding searchResultBinding7 = this.b;
        ShimmerFrameLayout shimmerFrameLayout4 = searchResultBinding7 != null ? searchResultBinding7.suggestionShimmerContainer : null;
        if (shimmerFrameLayout4 != null) {
            shimmerFrameLayout4.setVisibility(8);
        }
        SearchResultBinding searchResultBinding8 = this.b;
        recyclerView = searchResultBinding8 != null ? searchResultBinding8.searchRCV : null;
        if (recyclerView == null) {
            return;
        }
        recyclerView.setVisibility(8);
    }

    public final void d(boolean z) {
        carbon.widget.RecyclerView recyclerView;
        SearchResultBinding searchResultBinding = this.b;
        if (searchResultBinding == null || (recyclerView = searchResultBinding.categoryRCV) == null) {
            return;
        }
        ViewCompat.setElevation(recyclerView, qk2.c(z ? 3.0f : 0.0f, recyclerView.getContext()));
    }

    public final void e() {
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        this.a = mcVarB;
        final SearchResultBinding searchResultBindingInflate = SearchResultBinding.inflate(LayoutInflater.from(getContext()), this, true);
        LinearLayoutCompat linearLayoutCompat = searchResultBindingInflate.bottomLayout;
        mc mcVar = this.a;
        if (mcVar == null) {
            kb.m("appTheme");
            throw null;
        }
        linearLayoutCompat.setBackgroundColor(mcVar.S1(getContext()));
        carbon.widget.RecyclerView recyclerView = searchResultBindingInflate.categoryRCV;
        mc mcVar2 = this.a;
        if (mcVar2 == null) {
            kb.m("appTheme");
            throw null;
        }
        recyclerView.setBackgroundColor(mcVar2.S1(getContext()));
        RecyclerView recyclerView2 = searchResultBindingInflate.searchRCV;
        mc mcVar3 = this.a;
        if (mcVar3 == null) {
            kb.m("appTheme");
            throw null;
        }
        recyclerView2.setBackgroundColor(mcVar3.S1(getContext()));
        Context context = getContext();
        kb.e(context, "context");
        fy fyVar = new fy(context, new b53(this, searchResultBindingInflate));
        Context context2 = getContext();
        kb.e(context2, "context");
        this.d = new ux(context2, fyVar);
        carbon.widget.RecyclerView recyclerView3 = searchResultBindingInflate.categoryRCV;
        recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView3.getContext(), 0, true));
        recyclerView3.setItemAnimator(new DefaultItemAnimator());
        recyclerView3.setAdapter(this.d);
        Context context3 = getContext();
        kb.e(context3, "context");
        oh3 oh3Var = new oh3(context3, new c53(this));
        Context context4 = getContext();
        kb.e(context4, "context");
        this.e = new nh3(context4, oh3Var);
        searchResultBindingInflate.searchRCV.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        searchResultBindingInflate.searchRCV.setItemAnimator(new DefaultItemAnimator());
        searchResultBindingInflate.searchRCV.setAdapter(this.e);
        searchResultBindingInflate.categoryRCV.addOnScrollListener(new d53());
        searchResultBindingInflate.searchRCV.addOnScrollListener(new e53(this));
        searchResultBindingInflate.searchRCV.setOnTouchListener(new View.OnTouchListener() { // from class: z43
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                SearchResultBinding searchResultBinding = searchResultBindingInflate;
                int i = SearchResultView.j;
                kb.f(searchResultBinding, "$binding");
                qk2.s(searchResultBinding.searchRCV);
                return false;
            }
        });
        this.b = searchResultBindingInflate;
    }

    public final y31<Integer, jq3> getOnCategoryItemClick() {
        return this.g;
    }

    public final m41<n43, Integer, jq3> getOnSuggestionItemClick() {
        return this.f;
    }

    public final void setOnCategoryItemClick(y31<? super Integer, jq3> y31Var) {
        this.g = y31Var;
    }

    public final void setOnSuggestionItemClick(m41<? super n43, ? super Integer, jq3> m41Var) {
        this.f = m41Var;
    }

    public SearchResultView(Context context, AttributeSet attributeSet, int i) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet, i);
        this.c = new ArrayList();
        this.i = "";
        e();
    }
}
