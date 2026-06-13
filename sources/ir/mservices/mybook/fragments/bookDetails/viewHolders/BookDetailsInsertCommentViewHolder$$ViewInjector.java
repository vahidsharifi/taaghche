package ir.mservices.mybook.fragments.bookDetails.viewHolders;

import android.view.View;
import android.widget.RatingBar;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.MyEllipsizeTextView;
import ir.mservices.presentation.views.ProfileImageView;

/* JADX INFO: loaded from: classes2.dex */
public class BookDetailsInsertCommentViewHolder$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ BookDetailsInsertCommentViewHolder a;

        public a(BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder) {
            this.a = bookDetailsInsertCommentViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.sendReviewBtnClick();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ BookDetailsInsertCommentViewHolder a;

        public b(BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder) {
            this.a = bookDetailsInsertCommentViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.sendReport();
        }
    }

    public static void inject(ButterKnife.Finder finder, BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder, Object obj) {
        bookDetailsInsertCommentViewHolder.insertCommentCart = finder.findOptionalView(obj, R.id.linearLayout);
        bookDetailsInsertCommentViewHolder.username = (TextView) finder.findOptionalView(obj, R.id.username);
        bookDetailsInsertCommentViewHolder.userImage = (ProfileImageView) finder.findOptionalView(obj, R.id.user_image);
        bookDetailsInsertCommentViewHolder.insertCommentRatingBar = (RatingBar) finder.findRequiredView(obj, R.id.insertCommentRatingBar, "field 'insertCommentRatingBar'");
        bookDetailsInsertCommentViewHolder.insertCommentLoading = finder.findOptionalView(obj, R.id.insertCommentLoading);
        bookDetailsInsertCommentViewHolder.userLastComment = (MyEllipsizeTextView) finder.findOptionalView(obj, R.id.insertCommentUserLastComment);
        View viewFindOptionalView = finder.findOptionalView(obj, R.id.sendCommentLayout);
        bookDetailsInsertCommentViewHolder.sendCommentLayout = viewFindOptionalView;
        if (viewFindOptionalView != null) {
            viewFindOptionalView.setOnClickListener(new a(bookDetailsInsertCommentViewHolder));
        }
        bookDetailsInsertCommentViewHolder.sendCommentTextView = (TextView) finder.findOptionalView(obj, R.id.sendCommentTextView);
        View viewFindOptionalView2 = finder.findOptionalView(obj, R.id.sendReport);
        bookDetailsInsertCommentViewHolder.sendReport = (carbon.widget.TextView) viewFindOptionalView2;
        if (viewFindOptionalView2 != null) {
            viewFindOptionalView2.setOnClickListener(new b(bookDetailsInsertCommentViewHolder));
        }
        bookDetailsInsertCommentViewHolder.divider = finder.findOptionalView(obj, R.id.divider_under_insert_comment);
    }

    public static void reset(BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder) {
        bookDetailsInsertCommentViewHolder.insertCommentCart = null;
        bookDetailsInsertCommentViewHolder.username = null;
        bookDetailsInsertCommentViewHolder.userImage = null;
        bookDetailsInsertCommentViewHolder.insertCommentRatingBar = null;
        bookDetailsInsertCommentViewHolder.insertCommentLoading = null;
        bookDetailsInsertCommentViewHolder.userLastComment = null;
        bookDetailsInsertCommentViewHolder.sendCommentLayout = null;
        bookDetailsInsertCommentViewHolder.sendCommentTextView = null;
        bookDetailsInsertCommentViewHolder.sendReport = null;
        bookDetailsInsertCommentViewHolder.divider = null;
    }
}
