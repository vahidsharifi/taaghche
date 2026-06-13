package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchCategoryShimmerBinding extends ViewDataBinding {

    @NonNull
    public final FrameLayout shmrSearchCategoryRoot;

    public ItemSearchCategoryShimmerBinding(Object obj, View view, int i, FrameLayout frameLayout) {
        super(obj, view, i);
        this.shmrSearchCategoryRoot = frameLayout;
    }

    public static ItemSearchCategoryShimmerBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchCategoryShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSearchCategoryShimmerBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchCategoryShimmerBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_category_shimmer);
    }

    @NonNull
    @Deprecated
    public static ItemSearchCategoryShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemSearchCategoryShimmerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_category_shimmer, viewGroup, z, obj);
    }

    @NonNull
    public static ItemSearchCategoryShimmerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchCategoryShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchCategoryShimmerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_category_shimmer, null, false, obj);
    }
}
