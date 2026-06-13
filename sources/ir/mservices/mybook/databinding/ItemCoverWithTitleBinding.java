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
public final class ItemCoverWithTitleBinding implements ViewBinding {

    @NonNull
    public final TextView classicBookAuthor;

    @NonNull
    public final TextView classicBookBeforeOffPrice;

    @NonNull
    public final BookCoverImageView classicBookCover;

    @NonNull
    public final TextView classicBookPrice;

    @NonNull
    public final TextView classicBookTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemCoverWithTitleBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull BookCoverImageView bookCoverImageView, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.rootView = linearLayout;
        this.classicBookAuthor = textView;
        this.classicBookBeforeOffPrice = textView2;
        this.classicBookCover = bookCoverImageView;
        this.classicBookPrice = textView3;
        this.classicBookTitle = textView4;
    }

    @NonNull
    public static ItemCoverWithTitleBinding bind(@NonNull View view) {
        int i = R.id.classicBookAuthor;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.classicBookAuthor);
        if (textView != null) {
            i = R.id.classicBookBeforeOffPrice;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.classicBookBeforeOffPrice);
            if (textView2 != null) {
                i = R.id.classicBookCover;
                BookCoverImageView bookCoverImageView = (BookCoverImageView) ViewBindings.findChildViewById(view, R.id.classicBookCover);
                if (bookCoverImageView != null) {
                    i = R.id.classicBookPrice;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.classicBookPrice);
                    if (textView3 != null) {
                        i = R.id.classicBookTitle;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.classicBookTitle);
                        if (textView4 != null) {
                            return new ItemCoverWithTitleBinding((LinearLayout) view, textView, textView2, bookCoverImageView, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemCoverWithTitleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCoverWithTitleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_cover_with_title, viewGroup, false);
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
