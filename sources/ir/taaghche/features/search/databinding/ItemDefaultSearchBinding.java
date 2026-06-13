package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemDefaultSearchBinding extends ViewDataBinding {

    @NonNull
    public final FrameLayout searchFrame;

    @NonNull
    public final TextView searchTxt;

    public ItemDefaultSearchBinding(Object obj, View view, int i, FrameLayout frameLayout, TextView textView) {
        super(obj, view, i);
        this.searchFrame = frameLayout;
        this.searchTxt = textView;
    }

    public static ItemDefaultSearchBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemDefaultSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemDefaultSearchBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemDefaultSearchBinding) ViewDataBinding.bind(obj, view, R.layout.item_default_search);
    }

    @NonNull
    @Deprecated
    public static ItemDefaultSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemDefaultSearchBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_default_search, viewGroup, z, obj);
    }

    @NonNull
    public static ItemDefaultSearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemDefaultSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemDefaultSearchBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_default_search, null, false, obj);
    }
}
