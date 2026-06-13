package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.FrameLayout;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemReadingDeskBookShimmerBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clShmrDeskBookContainer;

    @NonNull
    public final MaterialCardView cvShmrDeskBookContainer;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final FrameLayout shmrDeskBookCover;

    @NonNull
    public final FrameLayout shmrDeskBookLastRead;

    @NonNull
    public final AppCompatImageView shmrDeskBookPrg;

    private ItemReadingDeskBookShimmerBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialCardView materialCardView, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull AppCompatImageView appCompatImageView) {
        this.rootView = constraintLayout;
        this.clShmrDeskBookContainer = constraintLayout2;
        this.cvShmrDeskBookContainer = materialCardView;
        this.shmrDeskBookCover = frameLayout;
        this.shmrDeskBookLastRead = frameLayout2;
        this.shmrDeskBookPrg = appCompatImageView;
    }

    @NonNull
    public static ItemReadingDeskBookShimmerBinding bind(@NonNull View view) {
        int i = R.id.clShmrDeskBookContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clShmrDeskBookContainer);
        if (constraintLayout != null) {
            i = R.id.cvShmrDeskBookContainer;
            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view, R.id.cvShmrDeskBookContainer);
            if (materialCardView != null) {
                i = R.id.shmrDeskBookCover;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.shmrDeskBookCover);
                if (frameLayout != null) {
                    i = R.id.shmrDeskBookLastRead;
                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.shmrDeskBookLastRead);
                    if (frameLayout2 != null) {
                        i = R.id.shmrDeskBookPrg;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.shmrDeskBookPrg);
                        if (appCompatImageView != null) {
                            return new ItemReadingDeskBookShimmerBinding((ConstraintLayout) view, constraintLayout, materialCardView, frameLayout, frameLayout2, appCompatImageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemReadingDeskBookShimmerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemReadingDeskBookShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_reading_desk_book_shimmer, viewGroup, false);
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
