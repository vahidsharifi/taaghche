package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemLibraryListCategoryRootBinding implements ViewBinding {

    @NonNull
    public final RecyclerView rcvLayout;

    @NonNull
    private final RecyclerView rootView;

    private ItemLibraryListCategoryRootBinding(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.rootView = recyclerView;
        this.rcvLayout = recyclerView2;
    }

    @NonNull
    public static ItemLibraryListCategoryRootBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return new ItemLibraryListCategoryRootBinding(recyclerView, recyclerView);
    }

    @NonNull
    public static ItemLibraryListCategoryRootBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemLibraryListCategoryRootBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_library_list_category_root, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RecyclerView getRoot() {
        return this.rootView;
    }
}
