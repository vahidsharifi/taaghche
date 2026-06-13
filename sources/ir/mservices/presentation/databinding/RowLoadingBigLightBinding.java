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
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class RowLoadingBigLightBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout controlRowLayout;

    @NonNull
    public final LProgressWheel lasTItemProgressbar;

    @NonNull
    public final TextView txtProgressText;

    public RowLoadingBigLightBinding(Object obj, View view, int i, LinearLayout linearLayout, LProgressWheel lProgressWheel, TextView textView) {
        super(obj, view, i);
        this.controlRowLayout = linearLayout;
        this.lasTItemProgressbar = lProgressWheel;
        this.txtProgressText = textView;
    }

    public static RowLoadingBigLightBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static RowLoadingBigLightBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static RowLoadingBigLightBinding bind(@NonNull View view, @Nullable Object obj) {
        return (RowLoadingBigLightBinding) ViewDataBinding.bind(obj, view, R.layout.row_loading_big_light);
    }

    @NonNull
    @Deprecated
    public static RowLoadingBigLightBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (RowLoadingBigLightBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.row_loading_big_light, viewGroup, z, obj);
    }

    @NonNull
    public static RowLoadingBigLightBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static RowLoadingBigLightBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (RowLoadingBigLightBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.row_loading_big_light, null, false, obj);
    }
}
