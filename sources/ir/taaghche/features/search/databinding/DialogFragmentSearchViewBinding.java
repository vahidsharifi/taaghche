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
import ir.mservices.mybook.R;
import ir.taaghche.features.search.pdf.SearchAutoComplete;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DialogFragmentSearchViewBinding extends ViewDataBinding {

    @NonNull
    public final ImageView dialogSearchBackground;

    @NonNull
    public final ImageView dialogSearchBtn;

    @NonNull
    public final ImageView dialogSearchCancel;

    @NonNull
    public final SearchAutoComplete dialogSearchEditText;

    @NonNull
    public final FrameLayout dialogSearchPanel;

    public DialogFragmentSearchViewBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, ImageView imageView3, SearchAutoComplete searchAutoComplete, FrameLayout frameLayout) {
        super(obj, view, i);
        this.dialogSearchBackground = imageView;
        this.dialogSearchBtn = imageView2;
        this.dialogSearchCancel = imageView3;
        this.dialogSearchEditText = searchAutoComplete;
        this.dialogSearchPanel = frameLayout;
    }

    public static DialogFragmentSearchViewBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogFragmentSearchViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DialogFragmentSearchViewBinding bind(@NonNull View view, @Nullable Object obj) {
        return (DialogFragmentSearchViewBinding) ViewDataBinding.bind(obj, view, R.layout.dialog_fragment_search_view);
    }

    @NonNull
    @Deprecated
    public static DialogFragmentSearchViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (DialogFragmentSearchViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_fragment_search_view, viewGroup, z, obj);
    }

    @NonNull
    public static DialogFragmentSearchViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static DialogFragmentSearchViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (DialogFragmentSearchViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_fragment_search_view, null, false, obj);
    }
}
