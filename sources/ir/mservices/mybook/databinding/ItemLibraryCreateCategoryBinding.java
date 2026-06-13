package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemLibraryCreateCategoryBinding implements ViewBinding {

    @NonNull
    public final ButtonWithLoading btnCreateCategory;

    @NonNull
    public final LinearLayout lnlCreateCategory;

    @NonNull
    private final LinearLayout rootView;

    private ItemLibraryCreateCategoryBinding(@NonNull LinearLayout linearLayout, @NonNull ButtonWithLoading buttonWithLoading, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.btnCreateCategory = buttonWithLoading;
        this.lnlCreateCategory = linearLayout2;
    }

    @NonNull
    public static ItemLibraryCreateCategoryBinding bind(@NonNull View view) {
        ButtonWithLoading buttonWithLoading = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.btnCreateCategory);
        if (buttonWithLoading == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.btnCreateCategory)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new ItemLibraryCreateCategoryBinding(linearLayout, buttonWithLoading, linearLayout);
    }

    @NonNull
    public static ItemLibraryCreateCategoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemLibraryCreateCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_library_create_category, viewGroup, false);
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
