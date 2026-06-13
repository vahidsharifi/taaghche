package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.CheckInIntroImageView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentIntroCheckInBinding extends ViewDataBinding {

    @NonNull
    public final ButtonWithLoading btnCheckIn;

    @NonNull
    public final TextView gift;

    @NonNull
    public final ImageView imgBack;

    @NonNull
    public final CheckInIntroImageView imgCheckIn;

    @NonNull
    public final FrameLayout introActionBar;

    @NonNull
    public final TextView title;

    @NonNull
    public final TextView txtDescription;

    public FragmentIntroCheckInBinding(Object obj, View view, int i, ButtonWithLoading buttonWithLoading, TextView textView, ImageView imageView, CheckInIntroImageView checkInIntroImageView, FrameLayout frameLayout, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.btnCheckIn = buttonWithLoading;
        this.gift = textView;
        this.imgBack = imageView;
        this.imgCheckIn = checkInIntroImageView;
        this.introActionBar = frameLayout;
        this.title = textView2;
        this.txtDescription = textView3;
    }

    public static FragmentIntroCheckInBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentIntroCheckInBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentIntroCheckInBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentIntroCheckInBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_intro_check_in);
    }

    @NonNull
    @Deprecated
    public static FragmentIntroCheckInBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentIntroCheckInBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_intro_check_in, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentIntroCheckInBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentIntroCheckInBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentIntroCheckInBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_intro_check_in, null, false, obj);
    }
}
