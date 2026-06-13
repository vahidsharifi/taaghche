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
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.MyEllipsizeTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutBookdetailsDesBinding implements ViewBinding {

    @NonNull
    public final View bookDetailsDescDivider;

    @NonNull
    public final ImageView bookDetailsDescIcon;

    @NonNull
    public final MyEllipsizeTextView bookDetailsDescTextView;

    @NonNull
    public final TextView bookDetailsDescTitle;

    @NonNull
    private final LinearLayout rootView;

    private LayoutBookdetailsDesBinding(@NonNull LinearLayout linearLayout, @NonNull View view, @NonNull ImageView imageView, @NonNull MyEllipsizeTextView myEllipsizeTextView, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.bookDetailsDescDivider = view;
        this.bookDetailsDescIcon = imageView;
        this.bookDetailsDescTextView = myEllipsizeTextView;
        this.bookDetailsDescTitle = textView;
    }

    @NonNull
    public static LayoutBookdetailsDesBinding bind(@NonNull View view) {
        int i = R.id.bookDetailsDescDivider;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.bookDetailsDescDivider);
        if (viewFindChildViewById != null) {
            i = R.id.bookDetailsDescIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.bookDetailsDescIcon);
            if (imageView != null) {
                i = R.id.bookDetailsDescTextView;
                MyEllipsizeTextView myEllipsizeTextView = (MyEllipsizeTextView) ViewBindings.findChildViewById(view, R.id.bookDetailsDescTextView);
                if (myEllipsizeTextView != null) {
                    i = R.id.bookDetailsDescTitle;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.bookDetailsDescTitle);
                    if (textView != null) {
                        return new LayoutBookdetailsDesBinding((LinearLayout) view, viewFindChildViewById, imageView, myEllipsizeTextView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutBookdetailsDesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutBookdetailsDesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_bookdetails_des, viewGroup, false);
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
