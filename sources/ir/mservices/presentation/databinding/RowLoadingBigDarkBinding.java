package ir.mservices.presentation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class RowLoadingBigDarkBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout controlRowLayout;

    @NonNull
    public final LProgressWheel lasTItemProgressbar;

    public RowLoadingBigDarkBinding(Object obj, View view, int i, LinearLayout linearLayout, LProgressWheel lProgressWheel) {
        super(obj, view, i);
        this.controlRowLayout = linearLayout;
        this.lasTItemProgressbar = lProgressWheel;
    }

    public static RowLoadingBigDarkBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static RowLoadingBigDarkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static RowLoadingBigDarkBinding bind(@NonNull View view, @Nullable Object obj) {
        return (RowLoadingBigDarkBinding) ViewDataBinding.bind(obj, view, R.layout.row_loading_big_dark);
    }

    @NonNull
    @Deprecated
    public static RowLoadingBigDarkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (RowLoadingBigDarkBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.row_loading_big_dark, viewGroup, z, obj);
    }

    @NonNull
    public static RowLoadingBigDarkBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static RowLoadingBigDarkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (RowLoadingBigDarkBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.row_loading_big_dark, null, false, obj);
    }
}
