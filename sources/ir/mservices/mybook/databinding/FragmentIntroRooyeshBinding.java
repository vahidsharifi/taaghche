package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentIntroRooyeshBinding extends ViewDataBinding {

    @NonNull
    public final ButtonWithLoading btnRegister;

    @Nullable
    public final Guideline guideline10;

    @Nullable
    public final Guideline guideline11;

    @Nullable
    public final Guideline guideline12;

    @Nullable
    public final Guideline guideline13;

    @Nullable
    public final Guideline guideline14;

    @Nullable
    public final Guideline guideline8;

    @Nullable
    public final Guideline guideline9;

    @NonNull
    public final ImageView imageView;

    @NonNull
    public final TextView txtDescription;

    @NonNull
    public final TextView txtTitle;

    public FragmentIntroRooyeshBinding(Object obj, View view, int i, ButtonWithLoading buttonWithLoading, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Guideline guideline5, Guideline guideline6, Guideline guideline7, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.btnRegister = buttonWithLoading;
        this.guideline10 = guideline;
        this.guideline11 = guideline2;
        this.guideline12 = guideline3;
        this.guideline13 = guideline4;
        this.guideline14 = guideline5;
        this.guideline8 = guideline6;
        this.guideline9 = guideline7;
        this.imageView = imageView;
        this.txtDescription = textView;
        this.txtTitle = textView2;
    }

    public static FragmentIntroRooyeshBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentIntroRooyeshBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentIntroRooyeshBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentIntroRooyeshBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_intro_rooyesh);
    }

    @NonNull
    @Deprecated
    public static FragmentIntroRooyeshBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentIntroRooyeshBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_intro_rooyesh, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentIntroRooyeshBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentIntroRooyeshBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentIntroRooyeshBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_intro_rooyesh, null, false, obj);
    }
}
