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

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutBookdetailsCorrespondingBinding implements ViewBinding {

    @NonNull
    public final LinearLayout layoutCorresponding;

    @NonNull
    public final ImageView layoutCorrespondingImage;

    @NonNull
    public final TextView layoutCorrespondingTitle;

    @NonNull
    public final ImageView leftArrow;

    @NonNull
    private final LinearLayout rootView;

    private LayoutBookdetailsCorrespondingBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2) {
        this.rootView = linearLayout;
        this.layoutCorresponding = linearLayout2;
        this.layoutCorrespondingImage = imageView;
        this.layoutCorrespondingTitle = textView;
        this.leftArrow = imageView2;
    }

    @NonNull
    public static LayoutBookdetailsCorrespondingBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.layout_corresponding_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.layout_corresponding_image);
        if (imageView != null) {
            i = R.id.layout_corresponding_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.layout_corresponding_title);
            if (textView != null) {
                i = R.id.leftArrow;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.leftArrow);
                if (imageView2 != null) {
                    return new LayoutBookdetailsCorrespondingBinding(linearLayout, linearLayout, imageView, textView, imageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutBookdetailsCorrespondingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutBookdetailsCorrespondingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_bookdetails_corresponding, viewGroup, false);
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
