package ir.taaghche.features.search.databinding;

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
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchSuggestionBinding extends ViewDataBinding {

    @NonNull
    public final BookCoverImageView imgBook;

    @NonNull
    public final ImageView imgSrc;

    @NonNull
    public final LinearLayout parent;

    @NonNull
    public final TextView txtTitle;

    public ItemSearchSuggestionBinding(Object obj, View view, int i, BookCoverImageView bookCoverImageView, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i);
        this.imgBook = bookCoverImageView;
        this.imgSrc = imageView;
        this.parent = linearLayout;
        this.txtTitle = textView;
    }

    public static ItemSearchSuggestionBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSearchSuggestionBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchSuggestionBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_suggestion);
    }

    @NonNull
    @Deprecated
    public static ItemSearchSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemSearchSuggestionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_suggestion, viewGroup, z, obj);
    }

    @NonNull
    public static ItemSearchSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchSuggestionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_suggestion, null, false, obj);
    }
}
