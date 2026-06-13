package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.components.CustomListView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentLibraryCategoryBinding extends ViewDataBinding {

    @NonNull
    public final CustomListView libraryCategoryListView;

    public FragmentLibraryCategoryBinding(Object obj, View view, int i, CustomListView customListView) {
        super(obj, view, i);
        this.libraryCategoryListView = customListView;
    }

    public static FragmentLibraryCategoryBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentLibraryCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentLibraryCategoryBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentLibraryCategoryBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_library_category);
    }

    @NonNull
    @Deprecated
    public static FragmentLibraryCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentLibraryCategoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_library_category, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentLibraryCategoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentLibraryCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentLibraryCategoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_library_category, null, false, obj);
    }
}
