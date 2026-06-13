package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.Button;
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes2.dex */
public final class FragmentQuoteCommentsBinding implements ViewBinding {

    @NonNull
    public final Button btnReplyComment;

    @NonNull
    public final LProgressWheel btnReplyProgress;

    @NonNull
    public final View divider;

    @NonNull
    public final FrameLayout quoteCommentsActionBar;

    @NonNull
    public final TextView quoteCommentsActionBarTitle;

    @NonNull
    public final ImageView quoteCommentsLeftArrow;

    @NonNull
    public final ListView quoteCommentsList;

    @NonNull
    public final LinearLayout quoteCommentsReplyLayout;

    @NonNull
    public final ImageView quoteCommentsShareBtn;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final EditText txtCommentReply;

    private FragmentQuoteCommentsBinding(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull LProgressWheel lProgressWheel, @NonNull View view, @NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull ListView listView, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView2, @NonNull EditText editText) {
        this.rootView = linearLayout;
        this.btnReplyComment = button;
        this.btnReplyProgress = lProgressWheel;
        this.divider = view;
        this.quoteCommentsActionBar = frameLayout;
        this.quoteCommentsActionBarTitle = textView;
        this.quoteCommentsLeftArrow = imageView;
        this.quoteCommentsList = listView;
        this.quoteCommentsReplyLayout = linearLayout2;
        this.quoteCommentsShareBtn = imageView2;
        this.txtCommentReply = editText;
    }

    @NonNull
    public static FragmentQuoteCommentsBinding bind(@NonNull View view) {
        int i = R.id.btnReplyComment;
        Button button = (Button) ViewBindings.findChildViewById(view, R.id.btnReplyComment);
        if (button != null) {
            i = R.id.btnReplyProgress;
            LProgressWheel lProgressWheel = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.btnReplyProgress);
            if (lProgressWheel != null) {
                i = R.id.divider;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.divider);
                if (viewFindChildViewById != null) {
                    i = R.id.quoteCommentsActionBar;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.quoteCommentsActionBar);
                    if (frameLayout != null) {
                        i = R.id.quoteCommentsActionBarTitle;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.quoteCommentsActionBarTitle);
                        if (textView != null) {
                            i = R.id.quoteCommentsLeftArrow;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.quoteCommentsLeftArrow);
                            if (imageView != null) {
                                i = R.id.quoteCommentsList;
                                ListView listView = (ListView) ViewBindings.findChildViewById(view, R.id.quoteCommentsList);
                                if (listView != null) {
                                    i = R.id.quoteCommentsReplyLayout;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.quoteCommentsReplyLayout);
                                    if (linearLayout != null) {
                                        i = R.id.quoteCommentsShareBtn;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.quoteCommentsShareBtn);
                                        if (imageView2 != null) {
                                            i = R.id.txtCommentReply;
                                            EditText editText = (EditText) ViewBindings.findChildViewById(view, R.id.txtCommentReply);
                                            if (editText != null) {
                                                return new FragmentQuoteCommentsBinding((LinearLayout) view, button, lProgressWheel, viewFindChildViewById, frameLayout, textView, imageView, listView, linearLayout, imageView2, editText);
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
    public static FragmentQuoteCommentsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentQuoteCommentsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_quote_comments, viewGroup, false);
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
