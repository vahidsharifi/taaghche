package defpackage;

import defpackage.zx2;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;
import ir.taaghche.features.search.databinding.FragmentSearchBinding;
import ir.taaghche.features.search.databinding.SearchResultBinding;
import ir.taaghche.features.search.ui.SearchResultView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchFragment$startSearch$1$1$2", f = "SearchFragment.kt", l = {}, m = "invokeSuspend")
public final class y33 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public final /* synthetic */ zx2<x43> a;
    public final /* synthetic */ o33 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y33(zx2<x43> zx2Var, o33 o33Var, x90<? super y33> x90Var) {
        super(2, x90Var);
        this.a = zx2Var;
        this.b = o33Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new y33(this.a, this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((y33) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        SearchResultView searchResultView;
        ShimmerFrameLayout shimmerFrameLayout;
        ShimmerFrameLayout shimmerFrameLayout2;
        ShimmerFrameLayout shimmerFrameLayout3;
        ShimmerFrameLayout shimmerFrameLayout4;
        SearchResultView searchResultView2;
        ShimmerFrameLayout shimmerFrameLayout5;
        ShimmerFrameLayout shimmerFrameLayout6;
        jk2.r(obj);
        if (((zx2.a) this.a).a) {
            FragmentSearchBinding fragmentSearchBinding = this.b.r;
            if (fragmentSearchBinding != null && (searchResultView2 = fragmentSearchBinding.searchResultView) != null) {
                SearchResultBinding searchResultBinding = searchResultView2.b;
                if (searchResultBinding != null && (shimmerFrameLayout6 = searchResultBinding.categoryShimmerContainer) != null) {
                    shimmerFrameLayout6.d();
                }
                SearchResultBinding searchResultBinding2 = searchResultView2.b;
                if (searchResultBinding2 != null && (shimmerFrameLayout5 = searchResultBinding2.suggestionShimmerContainer) != null) {
                    shimmerFrameLayout5.d();
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < 5; i++) {
                    arrayList.add(new x42(new Object(), 1));
                }
                ux uxVar = searchResultView2.d;
                if (uxVar != null) {
                    uxVar.submitList(arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < 10; i2++) {
                    arrayList2.add(new x42(new Object(), 1));
                }
                nh3 nh3Var = searchResultView2.e;
                if (nh3Var != null) {
                    nh3Var.submitList(arrayList2);
                }
                return jq3.a;
            }
        } else {
            FragmentSearchBinding fragmentSearchBinding2 = this.b.r;
            if (fragmentSearchBinding2 != null && (searchResultView = fragmentSearchBinding2.searchResultView) != null) {
                SearchResultBinding searchResultBinding3 = searchResultView.b;
                if (searchResultBinding3 != null && (shimmerFrameLayout4 = searchResultBinding3.categoryShimmerContainer) != null) {
                    shimmerFrameLayout4.e();
                }
                SearchResultBinding searchResultBinding4 = searchResultView.b;
                if (searchResultBinding4 != null && (shimmerFrameLayout3 = searchResultBinding4.categoryShimmerContainer) != null) {
                    shimmerFrameLayout3.a();
                }
                SearchResultBinding searchResultBinding5 = searchResultView.b;
                if (searchResultBinding5 != null && (shimmerFrameLayout2 = searchResultBinding5.suggestionShimmerContainer) != null) {
                    shimmerFrameLayout2.e();
                }
                SearchResultBinding searchResultBinding6 = searchResultView.b;
                if (searchResultBinding6 != null && (shimmerFrameLayout = searchResultBinding6.suggestionShimmerContainer) != null) {
                    shimmerFrameLayout.a();
                }
                return jq3.a;
            }
        }
        return null;
    }
}
