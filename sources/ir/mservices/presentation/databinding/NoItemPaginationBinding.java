package ir.mservices.presentation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class NoItemPaginationBinding extends ViewDataBinding {

    @Nullable
    public final Guideline guideline;

    @NonNull
    public final ImageView icon;

    @NonNull
    public final ConstraintLayout roots;

    @NonNull
    public final TextView title;

    public NoItemPaginationBinding(Object obj, View view, int i, Guideline guideline, ImageView imageView, ConstraintLayout constraintLayout, TextView textView) {
        super(obj, view, i);
        this.guideline = guideline;
        this.icon = imageView;
        this.roots = constraintLayout;
        this.title = textView;
    }

    public static NoItemPaginationBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static NoItemPaginationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static NoItemPaginationBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NoItemPaginationBinding) ViewDataBinding.bind(obj, view, R.layout.no_item_pagination);
    }

    @NonNull
    @Deprecated
    public static NoItemPaginationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NoItemPaginationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.no_item_pagination, viewGroup, z, obj);
    }

    @NonNull
    public static NoItemPaginationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static NoItemPaginationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NoItemPaginationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.no_item_pagination, null, false, obj);
    }
}
