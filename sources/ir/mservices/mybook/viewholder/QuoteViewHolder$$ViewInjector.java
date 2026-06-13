package ir.mservices.mybook.viewholder;

import android.widget.ImageView;
import android.widget.LinearLayout;
import butterknife.ButterKnife;
import carbon.widget.TextView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.views.MyEllipsizeTextView;
import ir.mservices.presentation.views.ProfileImageView;

/* JADX INFO: loaded from: classes2.dex */
public class QuoteViewHolder$$ViewInjector {
    public static void inject(ButterKnife.Finder finder, QuoteViewHolder quoteViewHolder, Object obj) {
        quoteViewHolder.quoteLayout = finder.findOptionalView(obj, R.id.quoteLayout);
        quoteViewHolder.reportQuote = (ImageView) finder.findOptionalView(obj, R.id.reportQuote);
        quoteViewHolder.quoteTitleText = (TextView) finder.findOptionalView(obj, R.id.quoteTitleText);
        quoteViewHolder.quoteBodyText = (MyEllipsizeTextView) finder.findOptionalView(obj, R.id.quoteBodyText);
        quoteViewHolder.bookCover = (BookCoverImageView) finder.findOptionalView(obj, R.id.quoteBookCover);
        quoteViewHolder.username = (ir.mservices.presentation.TextView) finder.findOptionalView(obj, R.id.quoteUsername);
        quoteViewHolder.profileImage = (ProfileImageView) finder.findOptionalView(obj, R.id.QuoteProfileImage);
        quoteViewHolder.detailsLayout = finder.findOptionalView(obj, R.id.quoteDetailsLayout);
        quoteViewHolder.commentPanel = finder.findOptionalView(obj, R.id.quoteCommentPanel);
        quoteViewHolder.commentCount = (ir.mservices.presentation.TextView) finder.findOptionalView(obj, R.id.quoteCommentCount);
        quoteViewHolder.likeLayout = finder.findOptionalView(obj, R.id.quoteLikeLayout);
        quoteViewHolder.quoteReply = (ImageView) finder.findOptionalView(obj, R.id.quoteReply);
        quoteViewHolder.likeCount = (ir.mservices.presentation.TextView) finder.findOptionalView(obj, R.id.quoteLikeCount);
        quoteViewHolder.likeImage = (ImageView) finder.findOptionalView(obj, R.id.quoteLikeImage);
        quoteViewHolder.shareImage = (ImageView) finder.findOptionalView(obj, R.id.quoteShare);
        quoteViewHolder.date = (ir.mservices.presentation.TextView) finder.findOptionalView(obj, R.id.quoteDate);
        quoteViewHolder.divider = finder.findOptionalView(obj, R.id.quoteDivider);
        quoteViewHolder.quoteUserCommentLayout = (LinearLayout) finder.findOptionalView(obj, R.id.quoteUserCommentLayout);
        quoteViewHolder.userComment = (MyEllipsizeTextView) finder.findOptionalView(obj, R.id.quoteUserComment);
        quoteViewHolder.reportComment = (ir.mservices.presentation.TextView) finder.findOptionalView(obj, R.id.reportComment);
    }

    public static void reset(QuoteViewHolder quoteViewHolder) {
        quoteViewHolder.quoteLayout = null;
        quoteViewHolder.reportQuote = null;
        quoteViewHolder.quoteTitleText = null;
        quoteViewHolder.quoteBodyText = null;
        quoteViewHolder.bookCover = null;
        quoteViewHolder.username = null;
        quoteViewHolder.profileImage = null;
        quoteViewHolder.detailsLayout = null;
        quoteViewHolder.commentPanel = null;
        quoteViewHolder.commentCount = null;
        quoteViewHolder.likeLayout = null;
        quoteViewHolder.quoteReply = null;
        quoteViewHolder.likeCount = null;
        quoteViewHolder.likeImage = null;
        quoteViewHolder.shareImage = null;
        quoteViewHolder.date = null;
        quoteViewHolder.divider = null;
        quoteViewHolder.quoteUserCommentLayout = null;
        quoteViewHolder.userComment = null;
        quoteViewHolder.reportComment = null;
    }
}
