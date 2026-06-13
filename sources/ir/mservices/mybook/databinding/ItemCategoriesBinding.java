package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemCategoriesBinding implements ViewBinding {

    @NonNull
    public final View catDivider;

    @NonNull
    public final ImageView categoriesItemArrow;

    @NonNull
    public final FrameLayout categoriesItemRoot;

    @NonNull
    public final TextView categoriesItemTitle;

    @NonNull
    public final ImageView categoryItemIcon;

    @NonNull
    private final FrameLayout rootView;

    private ItemCategoriesBinding(@NonNull FrameLayout frameLayout, @NonNull View view, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout2, @NonNull TextView textView, @NonNull ImageView imageView2) {
        this.rootView = frameLayout;
        this.catDivider = view;
        this.categoriesItemArrow = imageView;
        this.categoriesItemRoot = frameLayout2;
        this.categoriesItemTitle = textView;
        this.categoryItemIcon = imageView2;
    }

    @NonNull
    public static ItemCategoriesBinding bind(@NonNull View view) {
        int i = R.id.catDivider;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.catDivider);
        if (viewFindChildViewById != null) {
            i = R.id.categories_item_arrow;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.categories_item_arrow);
            if (imageView != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i = R.id.categories_item_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.categories_item_title);
                if (textView != null) {
                    i = R.id.category_item_icon;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.category_item_icon);
                    if (imageView2 != null) {
                        return new ItemCategoriesBinding(frameLayout, viewFindChildViewById, imageView, frameLayout, textView, imageView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemCategoriesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCategoriesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_categories, viewGroup, false);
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
