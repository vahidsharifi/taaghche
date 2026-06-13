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
public abstract class SelectInterestLogginActionbarBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout actionBar;

    @NonNull
    public final ImageView actionBarLeftClose;

    @NonNull
    public final TextView txtSubTitle;

    @NonNull
    public final TextView txtTitle;

    public SelectInterestLogginActionbarBinding(Object obj, View view, int i, LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.actionBar = linearLayout;
        this.actionBarLeftClose = imageView;
        this.txtSubTitle = textView;
        this.txtTitle = textView2;
    }

    public static SelectInterestLogginActionbarBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static SelectInterestLogginActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SelectInterestLogginActionbarBinding bind(@NonNull View view, @Nullable Object obj) {
        return (SelectInterestLogginActionbarBinding) ViewDataBinding.bind(obj, view, R.layout.select_interest_loggin_actionbar);
    }

    @NonNull
    @Deprecated
    public static SelectInterestLogginActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (SelectInterestLogginActionbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.select_interest_loggin_actionbar, viewGroup, z, obj);
    }

    @NonNull
    public static SelectInterestLogginActionbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static SelectInterestLogginActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (SelectInterestLogginActionbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.select_interest_loggin_actionbar, null, false, obj);
    }
}
