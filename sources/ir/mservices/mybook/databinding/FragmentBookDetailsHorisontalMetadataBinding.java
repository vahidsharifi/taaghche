package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class FragmentBookDetailsHorisontalMetadataBinding implements ViewBinding {

    @NonNull
    public final LinearLayout bookDetailsTopCellLayout;

    @NonNull
    public final View dividerUnderMedadata;

    @NonNull
    public final RecyclerView panelRecyclerView;

    @NonNull
    private final LinearLayout rootView;

    private FragmentBookDetailsHorisontalMetadataBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull View view, @NonNull RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.bookDetailsTopCellLayout = linearLayout2;
        this.dividerUnderMedadata = view;
        this.panelRecyclerView = recyclerView;
    }

    @NonNull
    public static FragmentBookDetailsHorisontalMetadataBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.divider_under_medadata;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.divider_under_medadata);
        if (viewFindChildViewById != null) {
            i = R.id.panel_recycler_view;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.panel_recycler_view);
            if (recyclerView != null) {
                return new FragmentBookDetailsHorisontalMetadataBinding(linearLayout, linearLayout, viewFindChildViewById, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentBookDetailsHorisontalMetadataBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentBookDetailsHorisontalMetadataBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_book_details_horisontal_metadata, viewGroup, false);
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
