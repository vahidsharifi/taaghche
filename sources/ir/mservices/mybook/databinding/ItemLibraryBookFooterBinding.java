package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemLibraryBookFooterBinding extends ViewDataBinding {

    @NonNull
    public final TextView libraryBookBuyBtn;

    @NonNull
    public final ImageView libraryBookCloudImage;

    @NonNull
    public final TextView libraryBookDes;

    @NonNull
    public final LinearLayout libraryBookImagesPanel;

    @NonNull
    public final ImageView libraryBookMoreImage;

    @NonNull
    public final LinearLayout rootLibItem;

    public ItemLibraryBookFooterBinding(Object obj, View view, int i, TextView textView, ImageView imageView, TextView textView2, LinearLayout linearLayout, ImageView imageView2, LinearLayout linearLayout2) {
        super(obj, view, i);
        this.libraryBookBuyBtn = textView;
        this.libraryBookCloudImage = imageView;
        this.libraryBookDes = textView2;
        this.libraryBookImagesPanel = linearLayout;
        this.libraryBookMoreImage = imageView2;
        this.rootLibItem = linearLayout2;
    }

    public static ItemLibraryBookFooterBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemLibraryBookFooterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemLibraryBookFooterBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemLibraryBookFooterBinding) ViewDataBinding.bind(obj, view, R.layout.item_library_book_footer);
    }

    @NonNull
    @Deprecated
    public static ItemLibraryBookFooterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemLibraryBookFooterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_library_book_footer, viewGroup, z, obj);
    }

    @NonNull
    public static ItemLibraryBookFooterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemLibraryBookFooterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemLibraryBookFooterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_library_book_footer, null, false, obj);
    }
}
