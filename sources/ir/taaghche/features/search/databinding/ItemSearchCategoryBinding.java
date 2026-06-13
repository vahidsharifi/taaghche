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
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchCategoryBinding extends ViewDataBinding {

    @NonNull
    public final FrameLayout categoryFrame;

    @NonNull
    public final TextView txtCategory;

    public ItemSearchCategoryBinding(Object obj, View view, int i, FrameLayout frameLayout, TextView textView) {
        super(obj, view, i);
        this.categoryFrame = frameLayout;
        this.txtCategory = textView;
    }

    public static ItemSearchCategoryBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSearchCategoryBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchCategoryBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_category);
    }

    @NonNull
    @Deprecated
    public static ItemSearchCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemSearchCategoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_category, viewGroup, z, obj);
    }

    @NonNull
    public static ItemSearchCategoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchCategoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_category, null, false, obj);
    }
}
