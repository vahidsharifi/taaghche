package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.FrameLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DialogFragmentSelectInterestBinding extends ViewDataBinding {

    @NonNull
    public final SelectInterestActionbarBinding actionBar1;

    @NonNull
    public final SelectInterestLogginActionbarBinding actionBar2;

    @NonNull
    public final LinearLayout empty;

    @NonNull
    public final ImageView firstPageErrorRetryBtn;

    @NonNull
    public final TextView firstPageErrorTitle;

    @NonNull
    public final FrameLayout frame;

    @NonNull
    public final LProgressWheel progressbar;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    public final ButtonWithLoading registerInterest;

    @NonNull
    public final carbon.widget.LinearLayout registerInterestRoot;

    public DialogFragmentSelectInterestBinding(Object obj, View view, int i, SelectInterestActionbarBinding selectInterestActionbarBinding, SelectInterestLogginActionbarBinding selectInterestLogginActionbarBinding, LinearLayout linearLayout, ImageView imageView, TextView textView, FrameLayout frameLayout, LProgressWheel lProgressWheel, RecyclerView recyclerView, ButtonWithLoading buttonWithLoading, carbon.widget.LinearLayout linearLayout2) {
        super(obj, view, i);
        this.actionBar1 = selectInterestActionbarBinding;
        this.actionBar2 = selectInterestLogginActionbarBinding;
        this.empty = linearLayout;
        this.firstPageErrorRetryBtn = imageView;
        this.firstPageErrorTitle = textView;
        this.frame = frameLayout;
        this.progressbar = lProgressWheel;
        this.recyclerView = recyclerView;
        this.registerInterest = buttonWithLoading;
        this.registerInterestRoot = linearLayout2;
    }

    public static DialogFragmentSelectInterestBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogFragmentSelectInterestBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogFragmentSelectInterestBinding bind(@NonNull View view, @Nullable Object obj) {
        return (DialogFragmentSelectInterestBinding) ViewDataBinding.bind(obj, view, R.layout.dialog_fragment_select_interest);
    }

    @NonNull
    @Deprecated
    public static DialogFragmentSelectInterestBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (DialogFragmentSelectInterestBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_fragment_select_interest, viewGroup, z, obj);
    }

    @NonNull
    public static DialogFragmentSelectInterestBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static DialogFragmentSelectInterestBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (DialogFragmentSelectInterestBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_fragment_select_interest, null, false, obj);
    }
}
