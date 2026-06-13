package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.RelativeLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.MyEllipsizeTextView;
import ir.mservices.presentation.views.OverlayCircleView;
import ir.mservices.presentation.views.RatingBar;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemCommentBinding implements ViewBinding {

    @NonNull
    public final BookCoverImageView commentBookCover;

    @NonNull
    public final View commentDivider;

    @NonNull
    public final TextView commentReplyCount;

    @NonNull
    public final LinearLayout commentReplyPanel;

    @NonNull
    public final RelativeLayout gradientRoot;

    @NonNull
    public final OverlayCircleView imgCommentProfile;

    @NonNull
    public final ImageView imgDeleteComment;

    @NonNull
    public final ImageView imgDeleteCommentInReply;

    @NonNull
    public final ImageView imgEditComment;

    @NonNull
    public final ImageView imgReplycomment;

    @NonNull
    public final ImageView imgVerifiedUser;

    @NonNull
    public final MyEllipsizeTextView itemCommentContent;

    @NonNull
    public final TextView itemCommentDate;

    @NonNull
    public final TextView itemCommentNickname;

    @NonNull
    public final RatingBar itemCommentRatingBar;

    @NonNull
    public final ImageView itemCommentRecommendedImage;

    @NonNull
    public final LinearLayout itemCommentRecommendedPanel;

    @NonNull
    public final TextView itemCommentRecommendedText;

    @NonNull
    public final LinearLayout linearCommentOption;

    @NonNull
    public final LinearLayout linearNickname;

    @NonNull
    public final TextView reportComment;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView txtUnuseful;

    @NonNull
    public final TextView txtUseful;

    private ItemCommentBinding(@NonNull RelativeLayout relativeLayout, @NonNull BookCoverImageView bookCoverImageView, @NonNull View view, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull RelativeLayout relativeLayout2, @NonNull OverlayCircleView overlayCircleView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull MyEllipsizeTextView myEllipsizeTextView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull RatingBar ratingBar, @NonNull ImageView imageView6, @NonNull LinearLayout linearLayout2, @NonNull TextView textView4, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7) {
        this.rootView = relativeLayout;
        this.commentBookCover = bookCoverImageView;
        this.commentDivider = view;
        this.commentReplyCount = textView;
        this.commentReplyPanel = linearLayout;
        this.gradientRoot = relativeLayout2;
        this.imgCommentProfile = overlayCircleView;
        this.imgDeleteComment = imageView;
        this.imgDeleteCommentInReply = imageView2;
        this.imgEditComment = imageView3;
        this.imgReplycomment = imageView4;
        this.imgVerifiedUser = imageView5;
        this.itemCommentContent = myEllipsizeTextView;
        this.itemCommentDate = textView2;
        this.itemCommentNickname = textView3;
        this.itemCommentRatingBar = ratingBar;
        this.itemCommentRecommendedImage = imageView6;
        this.itemCommentRecommendedPanel = linearLayout2;
        this.itemCommentRecommendedText = textView4;
        this.linearCommentOption = linearLayout3;
        this.linearNickname = linearLayout4;
        this.reportComment = textView5;
        this.txtUnuseful = textView6;
        this.txtUseful = textView7;
    }

    @NonNull
    public static ItemCommentBinding bind(@NonNull View view) {
        int i = R.id.commentBookCover;
        BookCoverImageView bookCoverImageView = (BookCoverImageView) ViewBindings.findChildViewById(view, R.id.commentBookCover);
        if (bookCoverImageView != null) {
            i = R.id.commentDivider;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.commentDivider);
            if (viewFindChildViewById != null) {
                i = R.id.commentReplyCount;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.commentReplyCount);
                if (textView != null) {
                    i = R.id.commentReplyPanel;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.commentReplyPanel);
                    if (linearLayout != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) view;
                        i = R.id.imgCommentProfile;
                        OverlayCircleView overlayCircleView = (OverlayCircleView) ViewBindings.findChildViewById(view, R.id.imgCommentProfile);
                        if (overlayCircleView != null) {
                            i = R.id.imgDeleteComment;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imgDeleteComment);
                            if (imageView != null) {
                                i = R.id.imgDeleteCommentInReply;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.imgDeleteCommentInReply);
                                if (imageView2 != null) {
                                    i = R.id.imgEditComment;
                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R.id.imgEditComment);
                                    if (imageView3 != null) {
                                        i = R.id.imgReplycomment;
                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, R.id.imgReplycomment);
                                        if (imageView4 != null) {
                                            i = R.id.imgVerifiedUser;
                                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, R.id.imgVerifiedUser);
                                            if (imageView5 != null) {
                                                i = R.id.itemCommentContent;
                                                MyEllipsizeTextView myEllipsizeTextView = (MyEllipsizeTextView) ViewBindings.findChildViewById(view, R.id.itemCommentContent);
                                                if (myEllipsizeTextView != null) {
                                                    i = R.id.itemCommentDate;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.itemCommentDate);
                                                    if (textView2 != null) {
                                                        i = R.id.itemCommentNickname;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.itemCommentNickname);
                                                        if (textView3 != null) {
                                                            i = R.id.itemCommentRatingBar;
                                                            RatingBar ratingBar = (RatingBar) ViewBindings.findChildViewById(view, R.id.itemCommentRatingBar);
                                                            if (ratingBar != null) {
                                                                i = R.id.itemCommentRecommendedImage;
                                                                ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, R.id.itemCommentRecommendedImage);
                                                                if (imageView6 != null) {
                                                                    i = R.id.itemCommentRecommendedPanel;
                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.itemCommentRecommendedPanel);
                                                                    if (linearLayout2 != null) {
                                                                        i = R.id.itemCommentRecommendedText;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.itemCommentRecommendedText);
                                                                        if (textView4 != null) {
                                                                            i = R.id.linearCommentOption;
                                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linearCommentOption);
                                                                            if (linearLayout3 != null) {
                                                                                i = R.id.linearNickname;
                                                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linearNickname);
                                                                                if (linearLayout4 != null) {
                                                                                    i = R.id.reportComment;
                                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R.id.reportComment);
                                                                                    if (textView5 != null) {
                                                                                        i = R.id.txtUnuseful;
                                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R.id.txtUnuseful);
                                                                                        if (textView6 != null) {
                                                                                            i = R.id.txtUseful;
                                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R.id.txtUseful);
                                                                                            if (textView7 != null) {
                                                                                                return new ItemCommentBinding(relativeLayout, bookCoverImageView, viewFindChildViewById, textView, linearLayout, relativeLayout, overlayCircleView, imageView, imageView2, imageView3, imageView4, imageView5, myEllipsizeTextView, textView2, textView3, ratingBar, imageView6, linearLayout2, textView4, linearLayout3, linearLayout4, textView5, textView6, textView7);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
    public static ItemCommentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCommentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_comment, viewGroup, false);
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
