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
public final class ItemBooksBoxBinding implements ViewBinding {

    @NonNull
    private final RecyclerView rootView;

    private ItemBooksBoxBinding(@NonNull RecyclerView recyclerView) {
        this.rootView = recyclerView;
    }

    @NonNull
    public static ItemBooksBoxBinding bind(@NonNull View view) {
        if (view != null) {
            return new ItemBooksBoxBinding((RecyclerView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ItemBooksBoxBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBooksBoxBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_books_box, viewGroup, false);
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
