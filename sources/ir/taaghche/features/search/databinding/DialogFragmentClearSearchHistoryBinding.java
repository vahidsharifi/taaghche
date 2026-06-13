package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DialogFragmentClearSearchHistoryBinding extends ViewDataBinding {

    @NonNull
    public final View bottomDivider;

    @NonNull
    public final TextView cancelButton;

    @NonNull
    public final TextView clearButton;

    @NonNull
    public final ConstraintLayout dialogFrame;

    @NonNull
    public final FrameLayout mainLayout;

    @NonNull
    public final TextView msgDialogTitle;

    @NonNull
    public final View topDivider;

    public DialogFragmentClearSearchHistoryBinding(Object obj, View view, int i, View view2, TextView textView, TextView textView2, ConstraintLayout constraintLayout, FrameLayout frameLayout, TextView textView3, View view3) {
        super(obj, view, i);
        this.bottomDivider = view2;
        this.cancelButton = textView;
        this.clearButton = textView2;
        this.dialogFrame = constraintLayout;
        this.mainLayout = frameLayout;
        this.msgDialogTitle = textView3;
        this.topDivider = view3;
    }

    public static DialogFragmentClearSearchHistoryBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogFragmentClearSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogFragmentClearSearchHistoryBinding bind(@NonNull View view, @Nullable Object obj) {
        return (DialogFragmentClearSearchHistoryBinding) ViewDataBinding.bind(obj, view, R.layout.dialog_fragment_clear_search_history);
    }

    @NonNull
    @Deprecated
    public static DialogFragmentClearSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (DialogFragmentClearSearchHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_fragment_clear_search_history, viewGroup, z, obj);
    }

    @NonNull
    public static DialogFragmentClearSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static DialogFragmentClearSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (DialogFragmentClearSearchHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_fragment_clear_search_history, null, false, obj);
    }
}
