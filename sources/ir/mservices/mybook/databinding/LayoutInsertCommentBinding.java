package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.MyEllipsizeTextView;
import ir.mservices.presentation.views.ProfileImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutInsertCommentBinding implements ViewBinding {

    @NonNull
    public final View dividerUnderInsertComment;

    @NonNull
    public final FrameLayout insertCommentLoading;

    @NonNull
    public final RatingBar insertCommentRatingBar;

    @NonNull
    public final MyEllipsizeTextView insertCommentUserLastComment;

    @NonNull
    public final LinearLayout linearLayout;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final ImageView sendCommentImageView;

    @NonNull
    public final android.widget.LinearLayout sendCommentLayout;

    @NonNull
    public final LProgressWheel sendCommentProgress;

    @NonNull
    public final TextView sendCommentTextView;

    @NonNull
    public final carbon.widget.TextView sendReport;

    @NonNull
    public final ProfileImageView userImage;

    @NonNull
    public final TextView username;

    private LayoutInsertCommentBinding(@NonNull FrameLayout frameLayout, @NonNull View view, @NonNull FrameLayout frameLayout2, @NonNull RatingBar ratingBar, @NonNull MyEllipsizeTextView myEllipsizeTextView, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull android.widget.LinearLayout linearLayout2, @NonNull LProgressWheel lProgressWheel, @NonNull TextView textView, @NonNull carbon.widget.TextView textView2, @NonNull ProfileImageView profileImageView, @NonNull TextView textView3) {
        this.rootView = frameLayout;
        this.dividerUnderInsertComment = view;
        this.insertCommentLoading = frameLayout2;
        this.insertCommentRatingBar = ratingBar;
        this.insertCommentUserLastComment = myEllipsizeTextView;
        this.linearLayout = linearLayout;
        this.sendCommentImageView = imageView;
        this.sendCommentLayout = linearLayout2;
        this.sendCommentProgress = lProgressWheel;
        this.sendCommentTextView = textView;
        this.sendReport = textView2;
        this.userImage = profileImageView;
        this.username = textView3;
    }

    @NonNull
    public static LayoutInsertCommentBinding bind(@NonNull View view) {
        int i = R.id.divider_under_insert_comment;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.divider_under_insert_comment);
        if (viewFindChildViewById != null) {
            i = R.id.insertCommentLoading;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.insertCommentLoading);
            if (frameLayout != null) {
                i = R.id.insertCommentRatingBar;
                RatingBar ratingBar = (RatingBar) ViewBindings.findChildViewById(view, R.id.insertCommentRatingBar);
                if (ratingBar != null) {
                    i = R.id.insertCommentUserLastComment;
                    MyEllipsizeTextView myEllipsizeTextView = (MyEllipsizeTextView) ViewBindings.findChildViewById(view, R.id.insertCommentUserLastComment);
                    if (myEllipsizeTextView != null) {
                        i = R.id.linearLayout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linearLayout);
                        if (linearLayout != null) {
                            i = R.id.sendCommentImageView;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.sendCommentImageView);
                            if (imageView != null) {
                                i = R.id.sendCommentLayout;
                                android.widget.LinearLayout linearLayout2 = (android.widget.LinearLayout) ViewBindings.findChildViewById(view, R.id.sendCommentLayout);
                                if (linearLayout2 != null) {
                                    i = R.id.sendCommentProgress;
                                    LProgressWheel lProgressWheel = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.sendCommentProgress);
                                    if (lProgressWheel != null) {
                                        i = R.id.sendCommentTextView;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.sendCommentTextView);
                                        if (textView != null) {
                                            i = R.id.sendReport;
                                            carbon.widget.TextView textView2 = (carbon.widget.TextView) ViewBindings.findChildViewById(view, R.id.sendReport);
                                            if (textView2 != null) {
                                                i = R.id.user_image;
                                                ProfileImageView profileImageView = (ProfileImageView) ViewBindings.findChildViewById(view, R.id.user_image);
                                                if (profileImageView != null) {
                                                    i = R.id.username;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.username);
                                                    if (textView3 != null) {
                                                        return new LayoutInsertCommentBinding((FrameLayout) view, viewFindChildViewById, frameLayout, ratingBar, myEllipsizeTextView, linearLayout, imageView, linearLayout2, lProgressWheel, textView, textView2, profileImageView, textView3);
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
    public static LayoutInsertCommentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutInsertCommentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_insert_comment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
