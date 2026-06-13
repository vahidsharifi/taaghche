package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemLibraryListCategoryBinding implements ViewBinding {

    @NonNull
    public final View bottomDivider;

    @NonNull
    public final ImageView imgEdit;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView txtSubtitle;

    @NonNull
    public final TextView txtTitle;

    private ItemLibraryListCategoryBinding(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = constraintLayout;
        this.bottomDivider = view;
        this.imgEdit = imageView;
        this.txtSubtitle = textView;
        this.txtTitle = textView2;
    }

    @NonNull
    public static ItemLibraryListCategoryBinding bind(@NonNull View view) {
        int i = R.id.bottom_divider;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.bottom_divider);
        if (viewFindChildViewById != null) {
            i = R.id.imgEdit;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imgEdit);
            if (imageView != null) {
                i = R.id.txtSubtitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.txtSubtitle);
                if (textView != null) {
                    i = R.id.txtTitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.txtTitle);
                    if (textView2 != null) {
                        return new ItemLibraryListCategoryBinding((ConstraintLayout) view, viewFindChildViewById, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemLibraryListCategoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemLibraryListCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_library_list_category, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
