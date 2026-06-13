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
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.views.Button;
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewReplyCommentBinding implements ViewBinding {

    @NonNull
    public final Button btnReplyComment;

    @NonNull
    public final LProgressWheel btnReplyProgress;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final EditText txtCommentReply;

    private ViewReplyCommentBinding(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull LProgressWheel lProgressWheel, @NonNull EditText editText) {
        this.rootView = linearLayout;
        this.btnReplyComment = button;
        this.btnReplyProgress = lProgressWheel;
        this.txtCommentReply = editText;
    }

    @NonNull
    public static ViewReplyCommentBinding bind(@NonNull View view) {
        int i = R.id.btnReplyComment;
        Button button = (Button) ViewBindings.findChildViewById(view, R.id.btnReplyComment);
        if (button != null) {
            i = R.id.btnReplyProgress;
            LProgressWheel lProgressWheel = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.btnReplyProgress);
            if (lProgressWheel != null) {
                i = R.id.txtCommentReply;
                EditText editText = (EditText) ViewBindings.findChildViewById(view, R.id.txtCommentReply);
                if (editText != null) {
                    return new ViewReplyCommentBinding((LinearLayout) view, button, lProgressWheel, editText);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewReplyCommentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewReplyCommentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_reply_comment, viewGroup, false);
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
