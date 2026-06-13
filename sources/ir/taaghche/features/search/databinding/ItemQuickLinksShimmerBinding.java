package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemQuickLinksShimmerBinding extends ViewDataBinding {

    @NonNull
    public final View catDivider;

    @NonNull
    public final FrameLayout categoriesItemRoot;

    @NonNull
    public final LinearLayout parent;

    @NonNull
    public final carbon.widget.FrameLayout shmrImgBook;

    @NonNull
    public final carbon.widget.FrameLayout shmrTxtTitle;

    public ItemQuickLinksShimmerBinding(Object obj, View view, int i, View view2, FrameLayout frameLayout, LinearLayout linearLayout, carbon.widget.FrameLayout frameLayout2, carbon.widget.FrameLayout frameLayout3) {
        super(obj, view, i);
        this.catDivider = view2;
        this.categoriesItemRoot = frameLayout;
        this.parent = linearLayout;
        this.shmrImgBook = frameLayout2;
        this.shmrTxtTitle = frameLayout3;
    }

    public static ItemQuickLinksShimmerBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemQuickLinksShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemQuickLinksShimmerBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemQuickLinksShimmerBinding) ViewDataBinding.bind(obj, view, R.layout.item_quick_links_shimmer);
    }

    @NonNull
    @Deprecated
    public static ItemQuickLinksShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemQuickLinksShimmerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_quick_links_shimmer, viewGroup, z, obj);
    }

    @NonNull
    public static ItemQuickLinksShimmerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemQuickLinksShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemQuickLinksShimmerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_quick_links_shimmer, null, false, obj);
    }
}
