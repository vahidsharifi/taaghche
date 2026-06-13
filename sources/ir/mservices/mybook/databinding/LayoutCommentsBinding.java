package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutCommentsBinding implements ViewBinding {

    @NonNull
    public final RecyclerView commentRecyclerView;

    @NonNull
    public final LinearLayout commentsLayout;

    @NonNull
    public final TextView commentsTitle;

    @NonNull
    public final View dividerUnderBookdetailsComment;

    @NonNull
    public final FrameLayout headerCommentsLayout;

    @NonNull
    public final TextView moreComments;

    @NonNull
    private final LinearLayout rootView;

    private LayoutCommentsBinding(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull View view, @NonNull FrameLayout frameLayout, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.commentRecyclerView = recyclerView;
        this.commentsLayout = linearLayout2;
        this.commentsTitle = textView;
        this.dividerUnderBookdetailsComment = view;
        this.headerCommentsLayout = frameLayout;
        this.moreComments = textView2;
    }

    @NonNull
    public static LayoutCommentsBinding bind(@NonNull View view) {
        int i = R.id.comment_recycler_view;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.comment_recycler_view);
        if (recyclerView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.commentsTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.commentsTitle);
            if (textView != null) {
                i = R.id.divider_under_bookdetails_comment;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.divider_under_bookdetails_comment);
                if (viewFindChildViewById != null) {
                    i = R.id.headerCommentsLayout;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.headerCommentsLayout);
                    if (frameLayout != null) {
                        i = R.id.moreComments;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.moreComments);
                        if (textView2 != null) {
                            return new LayoutCommentsBinding(linearLayout, recyclerView, linearLayout, textView, viewFindChildViewById, frameLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutCommentsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutCommentsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_comments, viewGroup, false);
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
