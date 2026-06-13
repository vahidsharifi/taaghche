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

/* JADX INFO: loaded from: classes3.dex */
public abstract class DialogMsgBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout dialogFrame;

    @NonNull
    public final FrameLayout mainLayout;

    @NonNull
    public final ButtonWithLoading msgDialogBtn;

    @NonNull
    public final TextView msgDialogDes;

    @NonNull
    public final TextView msgDialogTitle;

    public DialogMsgBinding(Object obj, View view, int i, LinearLayout linearLayout, FrameLayout frameLayout, ButtonWithLoading buttonWithLoading, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.dialogFrame = linearLayout;
        this.mainLayout = frameLayout;
        this.msgDialogBtn = buttonWithLoading;
        this.msgDialogDes = textView;
        this.msgDialogTitle = textView2;
    }

    public static DialogMsgBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogMsgBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogMsgBinding bind(@NonNull View view, @Nullable Object obj) {
        return (DialogMsgBinding) ViewDataBinding.bind(obj, view, R.layout.dialog_msg);
    }

    @NonNull
    @Deprecated
    public static DialogMsgBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (DialogMsgBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_msg, viewGroup, z, obj);
    }

    @NonNull
    public static DialogMsgBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static DialogMsgBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (DialogMsgBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_msg, null, false, obj);
    }
}
