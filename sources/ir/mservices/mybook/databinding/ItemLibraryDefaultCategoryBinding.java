package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.FrameLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemLibraryDefaultCategoryBinding implements ViewBinding {

    @NonNull
    public final FrameLayout frame;

    @NonNull
    public final ImageView imgCategory;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final TextView txtCount;

    @NonNull
    public final TextView txtTitle;

    private ItemLibraryDefaultCategoryBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = frameLayout;
        this.frame = frameLayout2;
        this.imgCategory = imageView;
        this.txtCount = textView;
        this.txtTitle = textView2;
    }

    @NonNull
    public static ItemLibraryDefaultCategoryBinding bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.imgCategory;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imgCategory);
        if (imageView != null) {
            i = R.id.txtCount;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.txtCount);
            if (textView != null) {
                i = R.id.txtTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.txtTitle);
                if (textView2 != null) {
                    return new ItemLibraryDefaultCategoryBinding(frameLayout, frameLayout, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemLibraryDefaultCategoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemLibraryDefaultCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_library_default_category, viewGroup, false);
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
