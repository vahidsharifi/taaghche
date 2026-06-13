package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemBookBinding implements ViewBinding {

    @NonNull
    public final TextView bookCoverAuthor;

    @NonNull
    public final BookCoverImageView bookCoverImageView;

    @NonNull
    public final TextView bookCoverTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemBookBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull BookCoverImageView bookCoverImageView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.bookCoverAuthor = textView;
        this.bookCoverImageView = bookCoverImageView;
        this.bookCoverTitle = textView2;
    }

    @NonNull
    public static ItemBookBinding bind(@NonNull View view) {
        int i = R.id.bookCoverAuthor;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.bookCoverAuthor);
        if (textView != null) {
            i = R.id.bookCoverImageView;
            BookCoverImageView bookCoverImageView = (BookCoverImageView) ViewBindings.findChildViewById(view, R.id.bookCoverImageView);
            if (bookCoverImageView != null) {
                i = R.id.bookCoverTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.bookCoverTitle);
                if (textView2 != null) {
                    return new ItemBookBinding((LinearLayout) view, textView, bookCoverImageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_book, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
