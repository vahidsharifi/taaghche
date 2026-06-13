package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchHeaderBinding extends ViewDataBinding {

    @NonNull
    public final TextView txtSearchHeader;

    public ItemSearchHeaderBinding(Object obj, View view, int i, TextView textView) {
        super(obj, view, i);
        this.txtSearchHeader = textView;
    }

    public static ItemSearchHeaderBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSearchHeaderBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchHeaderBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_header);
    }

    @NonNull
    @Deprecated
    public static ItemSearchHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemSearchHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_header, viewGroup, z, obj);
    }

    @NonNull
    public static ItemSearchHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_header, null, false, obj);
    }
}
