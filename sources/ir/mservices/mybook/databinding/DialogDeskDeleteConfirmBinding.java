package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class DialogDeskDeleteConfirmBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clDeskBookDialogContainer;

    @NonNull
    public final Guideline glVertical10;

    @NonNull
    public final Guideline glVertical90;

    @NonNull
    public final BookCoverImageView imgDeskDialogBookCover;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final AppCompatTextView txtDialogSubtitle;

    @NonNull
    public final AppCompatTextView txtDialogTitle;

    private DialogDeskDeleteConfirmBinding(@NonNull FrameLayout frameLayout, @NonNull ConstraintLayout constraintLayout, @NonNull Guideline guideline, @NonNull Guideline guideline2, @NonNull BookCoverImageView bookCoverImageView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.rootView = frameLayout;
        this.clDeskBookDialogContainer = constraintLayout;
        this.glVertical10 = guideline;
        this.glVertical90 = guideline2;
        this.imgDeskDialogBookCover = bookCoverImageView;
        this.txtDialogSubtitle = appCompatTextView;
        this.txtDialogTitle = appCompatTextView2;
    }

    @NonNull
    public static DialogDeskDeleteConfirmBinding bind(@NonNull View view) {
        int i = R.id.clDeskBookDialogContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clDeskBookDialogContainer);
        if (constraintLayout != null) {
            i = R.id.glVertical10;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, R.id.glVertical10);
            if (guideline != null) {
                i = R.id.glVertical90;
                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, R.id.glVertical90);
                if (guideline2 != null) {
                    i = R.id.imgDeskDialogBookCover;
                    BookCoverImageView bookCoverImageView = (BookCoverImageView) ViewBindings.findChildViewById(view, R.id.imgDeskDialogBookCover);
                    if (bookCoverImageView != null) {
                        i = R.id.txtDialogSubtitle;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtDialogSubtitle);
                        if (appCompatTextView != null) {
                            i = R.id.txtDialogTitle;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtDialogTitle);
                            if (appCompatTextView2 != null) {
                                return new DialogDeskDeleteConfirmBinding((FrameLayout) view, constraintLayout, guideline, guideline2, bookCoverImageView, appCompatTextView, appCompatTextView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogDeskDeleteConfirmBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogDeskDeleteConfirmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_desk_delete_confirm, viewGroup, false);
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
