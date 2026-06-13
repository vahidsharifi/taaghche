package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutReadingDeskContentBinding implements ViewBinding {

    @NonNull
    public final ShimmerFrameLayout deskShimmerContainer;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvReadingDesk;

    private LayoutReadingDeskContentBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ShimmerFrameLayout shimmerFrameLayout, @NonNull RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.deskShimmerContainer = shimmerFrameLayout;
        this.rvReadingDesk = recyclerView;
    }

    @NonNull
    public static LayoutReadingDeskContentBinding bind(@NonNull View view) {
        int i = R.id.deskShimmerContainer;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) ViewBindings.findChildViewById(view, R.id.deskShimmerContainer);
        if (shimmerFrameLayout != null) {
            i = R.id.rvReadingDesk;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.rvReadingDesk);
            if (recyclerView != null) {
                return new LayoutReadingDeskContentBinding((ConstraintLayout) view, shimmerFrameLayout, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutReadingDeskContentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutReadingDeskContentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_reading_desk_content, viewGroup, false);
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
