package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.components.progress.CircularProgressBar;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemReadingDeskBookBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clDeskBookContainer;

    @NonNull
    public final MaterialCardView cvDeskBookContainer;

    @NonNull
    public final FrameLayout flDeskBookCoverContainer;

    @NonNull
    public final AppCompatImageView imgDeskBookMore;

    @NonNull
    public final CircularProgressBar prgDeskBookProgress;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView txtDeskBookLastReadingText;

    @NonNull
    public final AppCompatTextView txtDeskBookLastReadingTime;

    @NonNull
    public final AppCompatTextView txtDeskBookProgressText;

    private ItemReadingDeskBookBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialCardView materialCardView, @NonNull FrameLayout frameLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull CircularProgressBar circularProgressBar, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.rootView = constraintLayout;
        this.clDeskBookContainer = constraintLayout2;
        this.cvDeskBookContainer = materialCardView;
        this.flDeskBookCoverContainer = frameLayout;
        this.imgDeskBookMore = appCompatImageView;
        this.prgDeskBookProgress = circularProgressBar;
        this.txtDeskBookLastReadingText = appCompatTextView;
        this.txtDeskBookLastReadingTime = appCompatTextView2;
        this.txtDeskBookProgressText = appCompatTextView3;
    }

    @NonNull
    public static ItemReadingDeskBookBinding bind(@NonNull View view) {
        int i = R.id.clDeskBookContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clDeskBookContainer);
        if (constraintLayout != null) {
            i = R.id.cvDeskBookContainer;
            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view, R.id.cvDeskBookContainer);
            if (materialCardView != null) {
                i = R.id.flDeskBookCoverContainer;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.flDeskBookCoverContainer);
                if (frameLayout != null) {
                    i = R.id.imgDeskBookMore;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgDeskBookMore);
                    if (appCompatImageView != null) {
                        i = R.id.prgDeskBookProgress;
                        CircularProgressBar circularProgressBar = (CircularProgressBar) ViewBindings.findChildViewById(view, R.id.prgDeskBookProgress);
                        if (circularProgressBar != null) {
                            i = R.id.txtDeskBookLastReadingText;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtDeskBookLastReadingText);
                            if (appCompatTextView != null) {
                                i = R.id.txtDeskBookLastReadingTime;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtDeskBookLastReadingTime);
                                if (appCompatTextView2 != null) {
                                    i = R.id.txtDeskBookProgressText;
                                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtDeskBookProgressText);
                                    if (appCompatTextView3 != null) {
                                        return new ItemReadingDeskBookBinding((ConstraintLayout) view, constraintLayout, materialCardView, frameLayout, appCompatImageView, circularProgressBar, appCompatTextView, appCompatTextView2, appCompatTextView3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemReadingDeskBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemReadingDeskBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_reading_desk_book, viewGroup, false);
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
