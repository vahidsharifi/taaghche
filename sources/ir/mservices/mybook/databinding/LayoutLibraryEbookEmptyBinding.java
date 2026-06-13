package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutLibraryEbookEmptyBinding implements ViewBinding {

    @NonNull
    public final ButtonWithLoading btnFreeBook;

    @NonNull
    public final ConstraintLayout empty;

    @NonNull
    public final ImageView imgNoBooks;

    @NonNull
    private final ScrollView rootView;

    @NonNull
    public final TextView subTitle;

    @NonNull
    public final TextView title;

    private LayoutLibraryEbookEmptyBinding(@NonNull ScrollView scrollView, @NonNull ButtonWithLoading buttonWithLoading, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = scrollView;
        this.btnFreeBook = buttonWithLoading;
        this.empty = constraintLayout;
        this.imgNoBooks = imageView;
        this.subTitle = textView;
        this.title = textView2;
    }

    @NonNull
    public static LayoutLibraryEbookEmptyBinding bind(@NonNull View view) {
        int i = R.id.btnFreeBook;
        ButtonWithLoading buttonWithLoading = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.btnFreeBook);
        if (buttonWithLoading != null) {
            i = android.R.id.empty;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, android.R.id.empty);
            if (constraintLayout != null) {
                i = R.id.imgNoBooks;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imgNoBooks);
                if (imageView != null) {
                    i = R.id.subTitle;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.subTitle);
                    if (textView != null) {
                        i = R.id.title;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.title);
                        if (textView2 != null) {
                            return new LayoutLibraryEbookEmptyBinding((ScrollView) view, buttonWithLoading, constraintLayout, imageView, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutLibraryEbookEmptyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutLibraryEbookEmptyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_library_ebook_empty, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}
