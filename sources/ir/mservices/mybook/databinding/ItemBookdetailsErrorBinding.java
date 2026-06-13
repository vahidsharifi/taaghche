package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemBookdetailsErrorBinding extends ViewDataBinding {

    @NonNull
    public final ImageView image;

    @NonNull
    public final TextView text;

    public ItemBookdetailsErrorBinding(Object obj, View view, int i, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.image = imageView;
        this.text = textView;
    }

    public static ItemBookdetailsErrorBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemBookdetailsErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemBookdetailsErrorBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemBookdetailsErrorBinding) ViewDataBinding.bind(obj, view, R.layout.item_bookdetails_error);
    }

    @NonNull
    @Deprecated
    public static ItemBookdetailsErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemBookdetailsErrorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_bookdetails_error, viewGroup, z, obj);
    }

    @NonNull
    public static ItemBookdetailsErrorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemBookdetailsErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemBookdetailsErrorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_bookdetails_error, null, false, obj);
    }
}
