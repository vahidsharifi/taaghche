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
public final class ItemCategoriesErrorBinding implements ViewBinding {

    @NonNull
    public final TextView categoriesItemTitle;

    @NonNull
    public final ImageView categoryItemRetryBtn;

    @NonNull
    public final LinearLayout empty;

    @NonNull
    private final LinearLayout rootView;

    private ItemCategoriesErrorBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.categoriesItemTitle = textView;
        this.categoryItemRetryBtn = imageView;
        this.empty = linearLayout2;
    }

    @NonNull
    public static ItemCategoriesErrorBinding bind(@NonNull View view) {
        int i = R.id.categoriesItemTitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.categoriesItemTitle);
        if (textView != null) {
            i = R.id.categoryItemRetryBtn;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.categoryItemRetryBtn);
            if (imageView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new ItemCategoriesErrorBinding(linearLayout, textView, imageView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemCategoriesErrorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCategoriesErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_categories_error, viewGroup, false);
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
