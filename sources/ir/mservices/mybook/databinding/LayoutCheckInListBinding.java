package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutCheckInListBinding implements ViewBinding {

    @NonNull
    public final LProgressWheel progressBar;

    @NonNull
    public final RecyclerView recycler;

    @NonNull
    private final FrameLayout rootView;

    private LayoutCheckInListBinding(@NonNull FrameLayout frameLayout, @NonNull LProgressWheel lProgressWheel, @NonNull RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.progressBar = lProgressWheel;
        this.recycler = recyclerView;
    }

    @NonNull
    public static LayoutCheckInListBinding bind(@NonNull View view) {
        int i = R.id.progressBar;
        LProgressWheel lProgressWheel = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.progressBar);
        if (lProgressWheel != null) {
            i = R.id.recycler;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.recycler);
            if (recyclerView != null) {
                return new LayoutCheckInListBinding((FrameLayout) view, lProgressWheel, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutCheckInListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutCheckInListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_check_in_list, viewGroup, false);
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
