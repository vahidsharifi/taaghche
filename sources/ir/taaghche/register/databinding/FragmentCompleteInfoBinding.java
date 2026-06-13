package ir.taaghche.register.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentCompleteInfoBinding extends ViewDataBinding {

    @NonNull
    public final ButtonWithLoading buttonPasswordLoading;

    @NonNull
    public final EditText edtPasswordInputLayout;

    @NonNull
    public final EditText edtUsernameInputLayout;

    @Nullable
    public final Guideline guideline;

    @NonNull
    public final TextView subtitle;

    @NonNull
    public final TextView title;

    @NonNull
    public final TextInputLayout txtPasswordInputLayout;

    @NonNull
    public final TextInputLayout txtUsernameInputLayout;

    public FragmentCompleteInfoBinding(Object obj, View view, int i, ButtonWithLoading buttonWithLoading, EditText editText, EditText editText2, Guideline guideline, TextView textView, TextView textView2, TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        super(obj, view, i);
        this.buttonPasswordLoading = buttonWithLoading;
        this.edtPasswordInputLayout = editText;
        this.edtUsernameInputLayout = editText2;
        this.guideline = guideline;
        this.subtitle = textView;
        this.title = textView2;
        this.txtPasswordInputLayout = textInputLayout;
        this.txtUsernameInputLayout = textInputLayout2;
    }

    public static FragmentCompleteInfoBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentCompleteInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentCompleteInfoBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentCompleteInfoBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_complete_info);
    }

    @NonNull
    @Deprecated
    public static FragmentCompleteInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentCompleteInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_complete_info, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentCompleteInfoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentCompleteInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentCompleteInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_complete_info, null, false, obj);
    }
}
