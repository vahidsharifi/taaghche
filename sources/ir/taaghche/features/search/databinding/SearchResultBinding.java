package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import carbon.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SearchResultBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayoutCompat bottomLayout;

    @NonNull
    public final RecyclerView categoryRCV;

    @NonNull
    public final ShimmerFrameLayout categoryShimmerContainer;

    @NonNull
    public final androidx.recyclerview.widget.RecyclerView searchRCV;

    @NonNull
    public final ShimmerFrameLayout suggestionShimmerContainer;

    @NonNull
    public final TextView txtMessage;

    public SearchResultBinding(Object obj, View view, int i, LinearLayoutCompat linearLayoutCompat, RecyclerView recyclerView, ShimmerFrameLayout shimmerFrameLayout, androidx.recyclerview.widget.RecyclerView recyclerView2, ShimmerFrameLayout shimmerFrameLayout2, TextView textView) {
        super(obj, view, i);
        this.bottomLayout = linearLayoutCompat;
        this.categoryRCV = recyclerView;
        this.categoryShimmerContainer = shimmerFrameLayout;
        this.searchRCV = recyclerView2;
        this.suggestionShimmerContainer = shimmerFrameLayout2;
        this.txtMessage = textView;
    }

    public static SearchResultBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static SearchResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SearchResultBinding bind(@NonNull View view, @Nullable Object obj) {
        return (SearchResultBinding) ViewDataBinding.bind(obj, view, R.layout.search_result);
    }

    @NonNull
    @Deprecated
    public static SearchResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (SearchResultBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.search_result, viewGroup, z, obj);
    }

    @NonNull
    public static SearchResultBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static SearchResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (SearchResultBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.search_result, null, false, obj);
    }
}
