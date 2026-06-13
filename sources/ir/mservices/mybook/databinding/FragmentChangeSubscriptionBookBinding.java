package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentChangeSubscriptionBookBinding extends ViewDataBinding {

    @NonNull
    public final View bottomDivider;

    @NonNull
    public final TextView cancelButton;

    @NonNull
    public final TextView confirmButton;

    @NonNull
    public final ConstraintLayout dialogFrame;

    @NonNull
    public final AppCompatImageView imgLogo;

    @NonNull
    public final FrameLayout mainLayout;

    @NonNull
    public final TextView msgDialogDes;

    @NonNull
    public final ScrollView msgDialogDesRoot;

    @NonNull
    public final TextView msgDialogTitle;

    @NonNull
    public final View topDivider;

    public FragmentChangeSubscriptionBookBinding(Object obj, View view, int i, View view2, TextView textView, TextView textView2, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, FrameLayout frameLayout, TextView textView3, ScrollView scrollView, TextView textView4, View view3) {
        super(obj, view, i);
        this.bottomDivider = view2;
        this.cancelButton = textView;
        this.confirmButton = textView2;
        this.dialogFrame = constraintLayout;
        this.imgLogo = appCompatImageView;
        this.mainLayout = frameLayout;
        this.msgDialogDes = textView3;
        this.msgDialogDesRoot = scrollView;
        this.msgDialogTitle = textView4;
        this.topDivider = view3;
    }

    public static FragmentChangeSubscriptionBookBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentChangeSubscriptionBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentChangeSubscriptionBookBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentChangeSubscriptionBookBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_change_subscription_book);
    }

    @NonNull
    @Deprecated
    public static FragmentChangeSubscriptionBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentChangeSubscriptionBookBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_change_subscription_book, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentChangeSubscriptionBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentChangeSubscriptionBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentChangeSubscriptionBookBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_change_subscription_book, null, false, obj);
    }
}
