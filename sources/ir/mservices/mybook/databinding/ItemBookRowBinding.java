package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.RatingBar;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemBookRowBinding implements ViewBinding {

    @NonNull
    public final TextView bookItemAuthor;

    @NonNull
    public final TextView bookItemBeforeOffPriceText;

    @NonNull
    public final BookCoverImageView bookItemCover;

    @NonNull
    public final LinearLayout bookItemPricePanel;

    @NonNull
    public final TextView bookItemPriceText;

    @NonNull
    public final TextView bookItemPublishe;

    @NonNull
    public final RatingBar bookItemRatingBar;

    @NonNull
    public final TextView bookItemTitle;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final View rowBookDivider;

    private ItemBookRowBinding(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull BookCoverImageView bookCoverImageView, @NonNull LinearLayout linearLayout, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull RatingBar ratingBar, @NonNull TextView textView5, @NonNull View view) {
        this.rootView = relativeLayout;
        this.bookItemAuthor = textView;
        this.bookItemBeforeOffPriceText = textView2;
        this.bookItemCover = bookCoverImageView;
        this.bookItemPricePanel = linearLayout;
        this.bookItemPriceText = textView3;
        this.bookItemPublishe = textView4;
        this.bookItemRatingBar = ratingBar;
        this.bookItemTitle = textView5;
        this.rowBookDivider = view;
    }

    @NonNull
    public static ItemBookRowBinding bind(@NonNull View view) {
        int i = R.id.book_item_author;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.book_item_author);
        if (textView != null) {
            i = R.id.book_item_before_off_price_text;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.book_item_before_off_price_text);
            if (textView2 != null) {
                i = R.id.book_item_cover;
                BookCoverImageView bookCoverImageView = (BookCoverImageView) ViewBindings.findChildViewById(view, R.id.book_item_cover);
                if (bookCoverImageView != null) {
                    i = R.id.book_item_price_panel;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.book_item_price_panel);
                    if (linearLayout != null) {
                        i = R.id.book_item_price_text;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.book_item_price_text);
                        if (textView3 != null) {
                            i = R.id.book_item_publishe;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.book_item_publishe);
                            if (textView4 != null) {
                                i = R.id.bookItemRatingBar;
                                RatingBar ratingBar = (RatingBar) ViewBindings.findChildViewById(view, R.id.bookItemRatingBar);
                                if (ratingBar != null) {
                                    i = R.id.book_item_title;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R.id.book_item_title);
                                    if (textView5 != null) {
                                        i = R.id.row_book_divider;
                                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.row_book_divider);
                                        if (viewFindChildViewById != null) {
                                            return new ItemBookRowBinding((RelativeLayout) view, textView, textView2, bookCoverImageView, linearLayout, textView3, textView4, ratingBar, textView5, viewFindChildViewById);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemBookRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBookRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_book_row, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
