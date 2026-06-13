package com.dolatkia.horizontallycardslibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class ItemCardLoadingBinding extends ViewDataBinding {
    public ItemCardLoadingBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public static ItemCardLoadingBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemCardLoadingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemCardLoadingBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemCardLoadingBinding) ViewDataBinding.bind(obj, view, R.layout.item_card_loading);
    }

    @NonNull
    @Deprecated
    public static ItemCardLoadingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemCardLoadingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_card_loading, viewGroup, z, obj);
    }

    @NonNull
    public static ItemCardLoadingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemCardLoadingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemCardLoadingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_card_loading, null, false, obj);
    }
}
