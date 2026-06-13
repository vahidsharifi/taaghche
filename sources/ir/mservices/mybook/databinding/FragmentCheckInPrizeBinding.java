package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.CheckInFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentCheckInPrizeBinding extends ViewDataBinding {

    @NonNull
    public final TextView copy;

    @NonNull
    public final LinearLayout detail;

    @NonNull
    public final ImageView imgBack;

    @NonNull
    public final ImageView imgCheckInPrize;

    @NonNull
    public final TextView purchase;

    @NonNull
    public final LinearLayout rootImage;

    @NonNull
    public final CheckInFrameLayout topLayout;

    @NonNull
    public final TextView txtDescription;

    @NonNull
    public final TextView txtTitle;

    public FragmentCheckInPrizeBinding(Object obj, View view, int i, TextView textView, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, TextView textView2, LinearLayout linearLayout2, CheckInFrameLayout checkInFrameLayout, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.copy = textView;
        this.detail = linearLayout;
        this.imgBack = imageView;
        this.imgCheckInPrize = imageView2;
        this.purchase = textView2;
        this.rootImage = linearLayout2;
        this.topLayout = checkInFrameLayout;
        this.txtDescription = textView3;
        this.txtTitle = textView4;
    }

    public static FragmentCheckInPrizeBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentCheckInPrizeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentCheckInPrizeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentCheckInPrizeBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_check_in_prize);
    }

    @NonNull
    @Deprecated
    public static FragmentCheckInPrizeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentCheckInPrizeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_check_in_prize, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentCheckInPrizeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentCheckInPrizeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentCheckInPrizeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_check_in_prize, null, false, obj);
    }
}
