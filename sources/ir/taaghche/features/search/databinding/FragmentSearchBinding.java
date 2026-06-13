package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;
import ir.taaghche.features.search.ui.SearchHistoryView;
import ir.taaghche.features.search.ui.SearchQuickLinksView;
import ir.taaghche.features.search.ui.SearchResultView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentSearchBinding extends ViewDataBinding {

    @NonNull
    public final ViewFlipper flipper;

    @NonNull
    public final FrameLayout frameNoConnection;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    public final ShimmerFrameLayout quickLinkShimmerContainer;

    @NonNull
    public final SearchQuickLinksView rootCategoryView;

    @NonNull
    public final ScrollView rootNoConnection;

    @NonNull
    public final ScrollView rootSearchHistory;

    @NonNull
    public final ItemSearchInputBinding rootSearchInput;

    @NonNull
    public final SearchHistoryView searchHistoryView;

    @NonNull
    public final SearchResultView searchResultView;

    @NonNull
    public final SearchQuickLinksView subcategoryView;

    public FragmentSearchBinding(Object obj, View view, int i, ViewFlipper viewFlipper, FrameLayout frameLayout, ConstraintLayout constraintLayout, ShimmerFrameLayout shimmerFrameLayout, SearchQuickLinksView searchQuickLinksView, ScrollView scrollView, ScrollView scrollView2, ItemSearchInputBinding itemSearchInputBinding, SearchHistoryView searchHistoryView, SearchResultView searchResultView, SearchQuickLinksView searchQuickLinksView2) {
        super(obj, view, i);
        this.flipper = viewFlipper;
        this.frameNoConnection = frameLayout;
        this.parent = constraintLayout;
        this.quickLinkShimmerContainer = shimmerFrameLayout;
        this.rootCategoryView = searchQuickLinksView;
        this.rootNoConnection = scrollView;
        this.rootSearchHistory = scrollView2;
        this.rootSearchInput = itemSearchInputBinding;
        this.searchHistoryView = searchHistoryView;
        this.searchResultView = searchResultView;
        this.subcategoryView = searchQuickLinksView2;
    }

    public static FragmentSearchBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSearchBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentSearchBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_search);
    }

    @NonNull
    @Deprecated
    public static FragmentSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentSearchBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_search, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentSearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentSearchBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_search, null, false, obj);
    }
}
