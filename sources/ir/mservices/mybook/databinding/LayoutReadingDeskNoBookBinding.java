package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutReadingDeskNoBookBinding implements ViewBinding {

    @NonNull
    public final Guideline glVer33;

    @NonNull
    public final Guideline glVer66;

    @NonNull
    public final AppCompatImageView imgNoReadingBooks;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView txtNoReadingBooksSubtitle;

    @NonNull
    public final AppCompatTextView txtNoReadingBooksTitle;

    private LayoutReadingDeskNoBookBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Guideline guideline, @NonNull Guideline guideline2, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.rootView = constraintLayout;
        this.glVer33 = guideline;
        this.glVer66 = guideline2;
        this.imgNoReadingBooks = appCompatImageView;
        this.txtNoReadingBooksSubtitle = appCompatTextView;
        this.txtNoReadingBooksTitle = appCompatTextView2;
    }

    @NonNull
    public static LayoutReadingDeskNoBookBinding bind(@NonNull View view) {
        int i = R.id.glVer33;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, R.id.glVer33);
        if (guideline != null) {
            i = R.id.glVer66;
            Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, R.id.glVer66);
            if (guideline2 != null) {
                i = R.id.imgNoReadingBooks;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgNoReadingBooks);
                if (appCompatImageView != null) {
                    i = R.id.txtNoReadingBooksSubtitle;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtNoReadingBooksSubtitle);
                    if (appCompatTextView != null) {
                        i = R.id.txtNoReadingBooksTitle;
                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtNoReadingBooksTitle);
                        if (appCompatTextView2 != null) {
                            return new LayoutReadingDeskNoBookBinding((ConstraintLayout) view, guideline, guideline2, appCompatImageView, appCompatTextView, appCompatTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutReadingDeskNoBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutReadingDeskNoBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_reading_desk_no_book, viewGroup, false);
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
