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
public final class ItemFirstPageErrorBinding implements ViewBinding {

    @NonNull
    public final LinearLayout empty;

    @NonNull
    public final ImageView firstPageErrorRetryBtn;

    @NonNull
    public final TextView firstPageErrorTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemFirstPageErrorBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.empty = linearLayout2;
        this.firstPageErrorRetryBtn = imageView;
        this.firstPageErrorTitle = textView;
    }

    @NonNull
    public static ItemFirstPageErrorBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.firstPageErrorRetryBtn;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.firstPageErrorRetryBtn);
        if (imageView != null) {
            i = R.id.firstPageErrorTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.firstPageErrorTitle);
            if (textView != null) {
                return new ItemFirstPageErrorBinding(linearLayout, linearLayout, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemFirstPageErrorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemFirstPageErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_first_page_error, viewGroup, false);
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
