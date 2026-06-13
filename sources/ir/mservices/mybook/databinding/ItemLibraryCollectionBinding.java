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
public final class ItemLibraryCollectionBinding implements ViewBinding {

    @NonNull
    public final ImageView icArrow;

    @NonNull
    public final View itemCollectionDivider;

    @NonNull
    public final TextView libraryCollectionItemCount;

    @NonNull
    public final ImageView libraryCollectionItemIcon;

    @NonNull
    public final TextView libraryCollectionItemTitle;

    @NonNull
    private final FrameLayout rootView;

    private ItemLibraryCollectionBinding(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull View view, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2) {
        this.rootView = frameLayout;
        this.icArrow = imageView;
        this.itemCollectionDivider = view;
        this.libraryCollectionItemCount = textView;
        this.libraryCollectionItemIcon = imageView2;
        this.libraryCollectionItemTitle = textView2;
    }

    @NonNull
    public static ItemLibraryCollectionBinding bind(@NonNull View view) {
        int i = R.id.ic_arrow;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.ic_arrow);
        if (imageView != null) {
            i = R.id.item_collection_divider;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.item_collection_divider);
            if (viewFindChildViewById != null) {
                i = R.id.libraryCollectionItemCount;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.libraryCollectionItemCount);
                if (textView != null) {
                    i = R.id.libraryCollectionItemIcon;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.libraryCollectionItemIcon);
                    if (imageView2 != null) {
                        i = R.id.libraryCollectionItemTitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.libraryCollectionItemTitle);
                        if (textView2 != null) {
                            return new ItemLibraryCollectionBinding((FrameLayout) view, imageView, viewFindChildViewById, textView, imageView2, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemLibraryCollectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemLibraryCollectionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_library_collection, viewGroup, false);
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
