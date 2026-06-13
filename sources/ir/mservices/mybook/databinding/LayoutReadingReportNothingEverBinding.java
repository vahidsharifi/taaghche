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
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutReadingReportNothingEverBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView imgNoReportIcon;

    @NonNull
    public final AppCompatImageView imgReportIcon;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView txtNoReportEver;

    @NonNull
    public final AppCompatTextView txtReadingReportTitle;

    private LayoutReadingReportNothingEverBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.rootView = constraintLayout;
        this.imgNoReportIcon = appCompatImageView;
        this.imgReportIcon = appCompatImageView2;
        this.txtNoReportEver = appCompatTextView;
        this.txtReadingReportTitle = appCompatTextView2;
    }

    @NonNull
    public static LayoutReadingReportNothingEverBinding bind(@NonNull View view) {
        int i = R.id.imgNoReportIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgNoReportIcon);
        if (appCompatImageView != null) {
            i = R.id.imgReportIcon;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgReportIcon);
            if (appCompatImageView2 != null) {
                i = R.id.txtNoReportEver;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtNoReportEver);
                if (appCompatTextView != null) {
                    i = R.id.txtReadingReportTitle;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReadingReportTitle);
                    if (appCompatTextView2 != null) {
                        return new LayoutReadingReportNothingEverBinding((ConstraintLayout) view, appCompatImageView, appCompatImageView2, appCompatTextView, appCompatTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutReadingReportNothingEverBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutReadingReportNothingEverBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_reading_report_nothing_ever, viewGroup, false);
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
