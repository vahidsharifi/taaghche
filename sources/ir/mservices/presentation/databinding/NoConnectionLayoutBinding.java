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
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes3.dex */
public abstract class NoConnectionLayoutBinding extends ViewDataBinding {

    @Nullable
    public final ImageView arrow;

    @Nullable
    public final Guideline guideline;

    @Nullable
    public final Guideline guideline6;

    @NonNull
    public final ImageView icon;

    @NonNull
    public final ButtonWithLoading retry;

    @NonNull
    public final ConstraintLayout roots;

    @NonNull
    public final TextView title;

    @Nullable
    public final TextView txtLibrary;

    public NoConnectionLayoutBinding(Object obj, View view, int i, ImageView imageView, Guideline guideline, Guideline guideline2, ImageView imageView2, ButtonWithLoading buttonWithLoading, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.arrow = imageView;
        this.guideline = guideline;
        this.guideline6 = guideline2;
        this.icon = imageView2;
        this.retry = buttonWithLoading;
        this.roots = constraintLayout;
        this.title = textView;
        this.txtLibrary = textView2;
    }

    public static NoConnectionLayoutBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static NoConnectionLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static NoConnectionLayoutBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NoConnectionLayoutBinding) ViewDataBinding.bind(obj, view, R.layout.no_connection_layout);
    }

    @NonNull
    @Deprecated
    public static NoConnectionLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NoConnectionLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.no_connection_layout, viewGroup, z, obj);
    }

    @NonNull
    public static NoConnectionLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static NoConnectionLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NoConnectionLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.no_connection_layout, null, false, obj);
    }
}
