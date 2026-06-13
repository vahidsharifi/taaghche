package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchInputBinding extends ViewDataBinding {

    @NonNull
    public final ImageView btnCloseSearch;

    @NonNull
    public final ImageView btnSearchIcon;

    @NonNull
    public final LinearLayout searchPanel;

    @NonNull
    public final FrameLayout topLinear;

    @NonNull
    public final EditText txtSearch;

    public ItemSearchInputBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, FrameLayout frameLayout, EditText editText) {
        super(obj, view, i);
        this.btnCloseSearch = imageView;
        this.btnSearchIcon = imageView2;
        this.searchPanel = linearLayout;
        this.topLinear = frameLayout;
        this.txtSearch = editText;
    }

    public static ItemSearchInputBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSearchInputBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchInputBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_input);
    }

    @NonNull
    @Deprecated
    public static ItemSearchInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemSearchInputBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_input, viewGroup, z, obj);
    }

    @NonNull
    public static ItemSearchInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchInputBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_input, null, false, obj);
    }
}
