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
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemLibrarySearchActionbarBinding implements ViewBinding {

    @NonNull
    public final ImageView librarySearchBack;

    @NonNull
    public final EditText librarySearchEdittext;

    @NonNull
    public final ImageView librarySearchImg;

    @NonNull
    private final LinearLayout rootView;

    private ItemLibrarySearchActionbarBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull EditText editText, @NonNull ImageView imageView2) {
        this.rootView = linearLayout;
        this.librarySearchBack = imageView;
        this.librarySearchEdittext = editText;
        this.librarySearchImg = imageView2;
    }

    @NonNull
    public static ItemLibrarySearchActionbarBinding bind(@NonNull View view) {
        int i = R.id.librarySearchBack;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.librarySearchBack);
        if (imageView != null) {
            i = R.id.librarySearchEdittext;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, R.id.librarySearchEdittext);
            if (editText != null) {
                i = R.id.librarySearchImg;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.librarySearchImg);
                if (imageView2 != null) {
                    return new ItemLibrarySearchActionbarBinding((LinearLayout) view, imageView, editText, imageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemLibrarySearchActionbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemLibrarySearchActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_library_search_actionbar, viewGroup, false);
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
