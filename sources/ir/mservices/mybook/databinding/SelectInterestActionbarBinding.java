package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SelectInterestActionbarBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout actionBar;

    @NonNull
    public final ImageView actionBarRightArrow;

    @NonNull
    public final TextView actionBarTitle;

    public SelectInterestActionbarBinding(Object obj, View view, int i, LinearLayout linearLayout, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.actionBar = linearLayout;
        this.actionBarRightArrow = imageView;
        this.actionBarTitle = textView;
    }

    public static SelectInterestActionbarBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static SelectInterestActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SelectInterestActionbarBinding bind(@NonNull View view, @Nullable Object obj) {
        return (SelectInterestActionbarBinding) ViewDataBinding.bind(obj, view, R.layout.select_interest_actionbar);
    }

    @NonNull
    @Deprecated
    public static SelectInterestActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (SelectInterestActionbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.select_interest_actionbar, viewGroup, z, obj);
    }

    @NonNull
    public static SelectInterestActionbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static SelectInterestActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (SelectInterestActionbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.select_interest_actionbar, null, false, obj);
    }
}
