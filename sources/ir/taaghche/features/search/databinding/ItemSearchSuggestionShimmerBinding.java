package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import carbon.widget.FrameLayout;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchSuggestionShimmerBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout parent;

    @NonNull
    public final FrameLayout shmrImgBook;

    @NonNull
    public final FrameLayout shmrTxtTitle;

    public ItemSearchSuggestionShimmerBinding(Object obj, View view, int i, LinearLayout linearLayout, FrameLayout frameLayout, FrameLayout frameLayout2) {
        super(obj, view, i);
        this.parent = linearLayout;
        this.shmrImgBook = frameLayout;
        this.shmrTxtTitle = frameLayout2;
    }

    public static ItemSearchSuggestionShimmerBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchSuggestionShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSearchSuggestionShimmerBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchSuggestionShimmerBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_suggestion_shimmer);
    }

    @NonNull
    @Deprecated
    public static ItemSearchSuggestionShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemSearchSuggestionShimmerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_suggestion_shimmer, viewGroup, z, obj);
    }

    @NonNull
    public static ItemSearchSuggestionShimmerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchSuggestionShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchSuggestionShimmerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_suggestion_shimmer, null, false, obj);
    }
}
