package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemReadingDeskFooterBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clDeskBookMoreContainer;

    @NonNull
    public final ConstraintLayout clReadingDeskMoreRoot;

    @NonNull
    public final MaterialCardView cvDeskBookMoreContainer;

    @NonNull
    public final AppCompatImageView imgReadingDeskAllBooksIcon;

    @NonNull
    public final AppCompatImageView imgReadingDeskMoreIcon;

    @NonNull
    public final AppCompatTextView readingDeskMoreBookNum;

    @NonNull
    public final AppCompatTextView readingDeskMoreBookText;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView txtReadingDeskSeeMore;

    private ItemReadingDeskFooterBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull MaterialCardView materialCardView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.rootView = constraintLayout;
        this.clDeskBookMoreContainer = constraintLayout2;
        this.clReadingDeskMoreRoot = constraintLayout3;
        this.cvDeskBookMoreContainer = materialCardView;
        this.imgReadingDeskAllBooksIcon = appCompatImageView;
        this.imgReadingDeskMoreIcon = appCompatImageView2;
        this.readingDeskMoreBookNum = appCompatTextView;
        this.readingDeskMoreBookText = appCompatTextView2;
        this.txtReadingDeskSeeMore = appCompatTextView3;
    }

    @NonNull
    public static ItemReadingDeskFooterBinding bind(@NonNull View view) {
        int i = R.id.clDeskBookMoreContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clDeskBookMoreContainer);
        if (constraintLayout != null) {
            ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
            i = R.id.cvDeskBookMoreContainer;
            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view, R.id.cvDeskBookMoreContainer);
            if (materialCardView != null) {
                i = R.id.imgReadingDeskAllBooksIcon;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgReadingDeskAllBooksIcon);
                if (appCompatImageView != null) {
                    i = R.id.imgReadingDeskMoreIcon;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgReadingDeskMoreIcon);
                    if (appCompatImageView2 != null) {
                        i = R.id.readingDeskMoreBookNum;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.readingDeskMoreBookNum);
                        if (appCompatTextView != null) {
                            i = R.id.readingDeskMoreBookText;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.readingDeskMoreBookText);
                            if (appCompatTextView2 != null) {
                                i = R.id.txtReadingDeskSeeMore;
                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReadingDeskSeeMore);
                                if (appCompatTextView3 != null) {
                                    return new ItemReadingDeskFooterBinding(constraintLayout2, constraintLayout, constraintLayout2, materialCardView, appCompatImageView, appCompatImageView2, appCompatTextView, appCompatTextView2, appCompatTextView3);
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
    public static ItemReadingDeskFooterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemReadingDeskFooterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_reading_desk_footer, viewGroup, false);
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
