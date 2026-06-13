package ir.mservices.presentation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.CheckBox;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DialogCancelableBinding extends ViewDataBinding {

    @NonNull
    public final ButtonWithLoading btnDialogOk;

    @NonNull
    public final CheckBox chboxDontShowMessage;

    @NonNull
    public final LinearLayout dialogFrame;

    @NonNull
    public final FrameLayout mainLayout;

    @NonNull
    public final TextView txtDialogDescription;

    @NonNull
    public final TextView txtDialogTitle;

    public DialogCancelableBinding(Object obj, View view, int i, ButtonWithLoading buttonWithLoading, CheckBox checkBox, LinearLayout linearLayout, FrameLayout frameLayout, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.btnDialogOk = buttonWithLoading;
        this.chboxDontShowMessage = checkBox;
        this.dialogFrame = linearLayout;
        this.mainLayout = frameLayout;
        this.txtDialogDescription = textView;
        this.txtDialogTitle = textView2;
    }

    public static DialogCancelableBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogCancelableBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogCancelableBinding bind(@NonNull View view, @Nullable Object obj) {
        return (DialogCancelableBinding) ViewDataBinding.bind(obj, view, R.layout.dialog_cancelable);
    }

    @NonNull
    @Deprecated
    public static DialogCancelableBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (DialogCancelableBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_cancelable, viewGroup, z, obj);
    }

    @NonNull
    public static DialogCancelableBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static DialogCancelableBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (DialogCancelableBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_cancelable, null, false, obj);
    }
}
