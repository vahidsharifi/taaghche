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

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemLoginHeaderBinding extends ViewDataBinding {

    @NonNull
    public final TextView header;

    public ItemLoginHeaderBinding(Object obj, View view, int i, TextView textView) {
        super(obj, view, i);
        this.header = textView;
    }

    public static ItemLoginHeaderBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemLoginHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemLoginHeaderBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemLoginHeaderBinding) ViewDataBinding.bind(obj, view, R.layout.item_login_header);
    }

    @NonNull
    @Deprecated
    public static ItemLoginHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemLoginHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_login_header, viewGroup, z, obj);
    }

    @NonNull
    public static ItemLoginHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemLoginHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemLoginHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_login_header, null, false, obj);
    }
}
