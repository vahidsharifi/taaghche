package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import carbon.widget.ImageView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemLibraryFinishedBookBinding extends ViewDataBinding {

    @NonNull
    public final View finishedBookBottomDateLine;

    @NonNull
    public final ImageView finishedBookCircle;

    @NonNull
    public final android.widget.ImageView finishedBookCloud;

    @NonNull
    public final FrameLayout finishedBookCover;

    @NonNull
    public final TextView finishedBookDate;

    @NonNull
    public final LinearLayout finishedBookLinesPanel;

    @NonNull
    public final android.widget.ImageView finishedBookMoreBtn;

    @NonNull
    public final TextView finishedBookSubtitle;

    @NonNull
    public final TextView finishedBookTitle;

    @NonNull
    public final View finishedBookTopDateLine;

    public ItemLibraryFinishedBookBinding(Object obj, View view, int i, View view2, ImageView imageView, android.widget.ImageView imageView2, FrameLayout frameLayout, TextView textView, LinearLayout linearLayout, android.widget.ImageView imageView3, TextView textView2, TextView textView3, View view3) {
        super(obj, view, i);
        this.finishedBookBottomDateLine = view2;
        this.finishedBookCircle = imageView;
        this.finishedBookCloud = imageView2;
        this.finishedBookCover = frameLayout;
        this.finishedBookDate = textView;
        this.finishedBookLinesPanel = linearLayout;
        this.finishedBookMoreBtn = imageView3;
        this.finishedBookSubtitle = textView2;
        this.finishedBookTitle = textView3;
        this.finishedBookTopDateLine = view3;
    }

    public static ItemLibraryFinishedBookBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemLibraryFinishedBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemLibraryFinishedBookBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemLibraryFinishedBookBinding) ViewDataBinding.bind(obj, view, R.layout.item_library_finished_book);
    }

    @NonNull
    @Deprecated
    public static ItemLibraryFinishedBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemLibraryFinishedBookBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_library_finished_book, viewGroup, z, obj);
    }

    @NonNull
    public static ItemLibraryFinishedBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemLibraryFinishedBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemLibraryFinishedBookBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_library_finished_book, null, false, obj);
    }
}
