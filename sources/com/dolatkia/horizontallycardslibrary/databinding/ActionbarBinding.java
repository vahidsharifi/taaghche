package com.dolatkia.horizontallycardslibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActionbarBinding extends ViewDataBinding {

    @NonNull
    public final MaterialCardView actionBarBg;

    @NonNull
    public final ImageView closeImage;

    @NonNull
    public final FrameLayout rootView;

    public ActionbarBinding(Object obj, View view, int i, MaterialCardView materialCardView, ImageView imageView, FrameLayout frameLayout) {
        super(obj, view, i);
        this.actionBarBg = materialCardView;
        this.closeImage = imageView;
        this.rootView = frameLayout;
    }

    public static ActionbarBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActionbarBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActionbarBinding) ViewDataBinding.bind(obj, view, R.layout.actionbar);
    }

    @NonNull
    @Deprecated
    public static ActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActionbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.actionbar, viewGroup, z, obj);
    }

    @NonNull
    public static ActionbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActionbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.actionbar, null, false, obj);
    }
}
