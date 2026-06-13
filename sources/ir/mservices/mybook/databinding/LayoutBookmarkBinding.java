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
public abstract class LayoutBookmarkBinding extends ViewDataBinding {

    @NonNull
    public final ImageView icon;

    @NonNull
    public final TextView title;

    public LayoutBookmarkBinding(Object obj, View view, int i, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.icon = imageView;
        this.title = textView;
    }

    public static LayoutBookmarkBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static LayoutBookmarkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutBookmarkBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutBookmarkBinding) ViewDataBinding.bind(obj, view, R.layout.layout_bookmark);
    }

    @NonNull
    @Deprecated
    public static LayoutBookmarkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutBookmarkBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_bookmark, viewGroup, z, obj);
    }

    @NonNull
    public static LayoutBookmarkBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutBookmarkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutBookmarkBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_bookmark, null, false, obj);
    }
}
