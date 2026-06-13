package ir.taaghche.register.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class LoginSliderBinding extends ViewDataBinding {

    @NonNull
    public final ImageView image;

    public LoginSliderBinding(Object obj, View view, int i, ImageView imageView) {
        super(obj, view, i);
        this.image = imageView;
    }

    public static LoginSliderBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static LoginSliderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LoginSliderBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LoginSliderBinding) ViewDataBinding.bind(obj, view, R.layout.login_slider);
    }

    @NonNull
    @Deprecated
    public static LoginSliderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LoginSliderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.login_slider, viewGroup, z, obj);
    }

    @NonNull
    public static LoginSliderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LoginSliderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LoginSliderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.login_slider, null, false, obj);
    }
}
