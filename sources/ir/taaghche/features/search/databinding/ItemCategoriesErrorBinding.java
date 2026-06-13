package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemCategoriesErrorBinding extends ViewDataBinding {

    @NonNull
    public final TextView categoriesItemTitle;

    @NonNull
    public final ImageView categoryItemRetryBtn;

    @NonNull
    public final LinearLayout empty;

    public ItemCategoriesErrorBinding(Object obj, View view, int i, TextView textView, ImageView imageView, LinearLayout linearLayout) {
        super(obj, view, i);
        this.categoriesItemTitle = textView;
        this.categoryItemRetryBtn = imageView;
        this.empty = linearLayout;
    }

    public static ItemCategoriesErrorBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemCategoriesErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemCategoriesErrorBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemCategoriesErrorBinding) ViewDataBinding.bind(obj, view, R.layout.item_categories_error);
    }

    @NonNull
    @Deprecated
    public static ItemCategoriesErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemCategoriesErrorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_categories_error, viewGroup, z, obj);
    }

    @NonNull
    public static ItemCategoriesErrorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemCategoriesErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemCategoriesErrorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_categories_error, null, false, obj);
    }
}
