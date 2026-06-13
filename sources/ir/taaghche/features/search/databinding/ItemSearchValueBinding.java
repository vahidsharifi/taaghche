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
import ir.mservices.presentation.views.CheckBox;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchValueBinding extends ViewDataBinding {

    @NonNull
    public final CheckBox checkbox;

    @NonNull
    public final TextView txtSearchValue;

    public ItemSearchValueBinding(Object obj, View view, int i, CheckBox checkBox, TextView textView) {
        super(obj, view, i);
        this.checkbox = checkBox;
        this.txtSearchValue = textView;
    }

    public static ItemSearchValueBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchValueBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSearchValueBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchValueBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_value);
    }

    @NonNull
    @Deprecated
    public static ItemSearchValueBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemSearchValueBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_value, viewGroup, z, obj);
    }

    @NonNull
    public static ItemSearchValueBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchValueBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchValueBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_value, null, false, obj);
    }
}
