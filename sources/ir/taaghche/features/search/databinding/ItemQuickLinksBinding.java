package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemQuickLinksBinding extends ViewDataBinding {

    @NonNull
    public final View catDivider;

    @NonNull
    public final ImageView categoriesItemArrow;

    @NonNull
    public final FrameLayout categoriesItemRoot;

    @NonNull
    public final TextView categoriesItemTitle;

    @NonNull
    public final ImageView categoryItemIcon;

    public ItemQuickLinksBinding(Object obj, View view, int i, View view2, ImageView imageView, FrameLayout frameLayout, TextView textView, ImageView imageView2) {
        super(obj, view, i);
        this.catDivider = view2;
        this.categoriesItemArrow = imageView;
        this.categoriesItemRoot = frameLayout;
        this.categoriesItemTitle = textView;
        this.categoryItemIcon = imageView2;
    }

    public static ItemQuickLinksBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemQuickLinksBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemQuickLinksBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemQuickLinksBinding) ViewDataBinding.bind(obj, view, R.layout.item_quick_links);
    }

    @NonNull
    @Deprecated
    public static ItemQuickLinksBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemQuickLinksBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_quick_links, viewGroup, z, obj);
    }

    @NonNull
    public static ItemQuickLinksBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemQuickLinksBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemQuickLinksBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_quick_links, null, false, obj);
    }
}
