package ir.taaghche.register.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import carbon.widget.TextView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomsheetDuplicateAccountBinding extends ViewDataBinding {

    @NonNull
    public final ButtonWithLoading btnLoginLoading;

    @NonNull
    public final TextView header;

    public BottomsheetDuplicateAccountBinding(Object obj, View view, int i, ButtonWithLoading buttonWithLoading, TextView textView) {
        super(obj, view, i);
        this.btnLoginLoading = buttonWithLoading;
        this.header = textView;
    }

    public static BottomsheetDuplicateAccountBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static BottomsheetDuplicateAccountBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static BottomsheetDuplicateAccountBinding bind(@NonNull View view, @Nullable Object obj) {
        return (BottomsheetDuplicateAccountBinding) ViewDataBinding.bind(obj, view, R.layout.bottomsheet_duplicate_account);
    }

    @NonNull
    @Deprecated
    public static BottomsheetDuplicateAccountBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (BottomsheetDuplicateAccountBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.bottomsheet_duplicate_account, viewGroup, z, obj);
    }

    @NonNull
    public static BottomsheetDuplicateAccountBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static BottomsheetDuplicateAccountBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (BottomsheetDuplicateAccountBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.bottomsheet_duplicate_account, null, false, obj);
    }
}
