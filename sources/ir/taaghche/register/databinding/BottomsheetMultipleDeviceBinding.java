package ir.taaghche.register.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomsheetMultipleDeviceBinding extends ViewDataBinding {

    @NonNull
    public final ButtonWithLoading btnDeviceManagement;

    @NonNull
    public final ButtonWithLoading btnLoginLoading;

    @NonNull
    public final TextView header;

    public BottomsheetMultipleDeviceBinding(Object obj, View view, int i, ButtonWithLoading buttonWithLoading, ButtonWithLoading buttonWithLoading2, TextView textView) {
        super(obj, view, i);
        this.btnDeviceManagement = buttonWithLoading;
        this.btnLoginLoading = buttonWithLoading2;
        this.header = textView;
    }

    public static BottomsheetMultipleDeviceBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static BottomsheetMultipleDeviceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static BottomsheetMultipleDeviceBinding bind(@NonNull View view, @Nullable Object obj) {
        return (BottomsheetMultipleDeviceBinding) ViewDataBinding.bind(obj, view, R.layout.bottomsheet_multiple_device);
    }

    @NonNull
    @Deprecated
    public static BottomsheetMultipleDeviceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (BottomsheetMultipleDeviceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.bottomsheet_multiple_device, viewGroup, z, obj);
    }

    @NonNull
    public static BottomsheetMultipleDeviceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static BottomsheetMultipleDeviceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (BottomsheetMultipleDeviceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.bottomsheet_multiple_device, null, false, obj);
    }
}
