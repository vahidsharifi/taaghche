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
import ir.mservices.presentation.views.MyEllipsizeTextView;
import ir.mservices.presentation.views.RatingBar;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemContentBookBinding implements ViewBinding {

    @NonNull
    public final TextView bookContentAutor;

    @NonNull
    public final TextView bookContentBeforeOffPrice;

    @NonNull
    public final TextView bookContentCallToAction;

    @NonNull
    public final BookCoverImageView bookContentCover;

    @NonNull
    public final MyEllipsizeTextView bookContentDes;

    @NonNull
    public final TextView bookContentRateCount;

    @NonNull
    public final RatingBar bookContentRatingBar;

    @NonNull
    public final TextView bookContentTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemContentBookBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull BookCoverImageView bookCoverImageView, @NonNull MyEllipsizeTextView myEllipsizeTextView, @NonNull TextView textView4, @NonNull RatingBar ratingBar, @NonNull TextView textView5) {
        this.rootView = linearLayout;
        this.bookContentAutor = textView;
        this.bookContentBeforeOffPrice = textView2;
        this.bookContentCallToAction = textView3;
        this.bookContentCover = bookCoverImageView;
        this.bookContentDes = myEllipsizeTextView;
        this.bookContentRateCount = textView4;
        this.bookContentRatingBar = ratingBar;
        this.bookContentTitle = textView5;
    }

    @NonNull
    public static ItemContentBookBinding bind(@NonNull View view) {
        int i = R.id.bookContentAutor;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.bookContentAutor);
        if (textView != null) {
            i = R.id.bookContentBeforeOffPrice;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.bookContentBeforeOffPrice);
            if (textView2 != null) {
                i = R.id.bookContentCallToAction;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.bookContentCallToAction);
                if (textView3 != null) {
                    i = R.id.bookContentCover;
                    BookCoverImageView bookCoverImageView = (BookCoverImageView) ViewBindings.findChildViewById(view, R.id.bookContentCover);
                    if (bookCoverImageView != null) {
                        i = R.id.bookContentDes;
                        MyEllipsizeTextView myEllipsizeTextView = (MyEllipsizeTextView) ViewBindings.findChildViewById(view, R.id.bookContentDes);
                        if (myEllipsizeTextView != null) {
                            i = R.id.bookContentRateCount;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.bookContentRateCount);
                            if (textView4 != null) {
                                i = R.id.bookContentRatingBar;
                                RatingBar ratingBar = (RatingBar) ViewBindings.findChildViewById(view, R.id.bookContentRatingBar);
                                if (ratingBar != null) {
                                    i = R.id.bookContentTitle;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R.id.bookContentTitle);
                                    if (textView5 != null) {
                                        return new ItemContentBookBinding((LinearLayout) view, textView, textView2, textView3, bookCoverImageView, myEllipsizeTextView, textView4, ratingBar, textView5);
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
    public static ItemContentBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemContentBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_content_book, viewGroup, false);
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
