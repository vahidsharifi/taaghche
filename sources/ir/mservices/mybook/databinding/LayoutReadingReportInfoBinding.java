package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutReadingReportInfoBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView imgReportIcon;

    @NonNull
    public final AppCompatImageView imgShowFullReport;

    @NonNull
    public final LinearLayoutCompat llTodayReadingReportContainer;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView txtReadingReportAndText;

    @NonNull
    public final AppCompatTextView txtReadingReportPartIIText;

    @NonNull
    public final AppCompatTextView txtReadingReportPartIIValue;

    @NonNull
    public final AppCompatTextView txtReadingReportPartIText;

    @NonNull
    public final AppCompatTextView txtReadingReportPartIValue;

    @NonNull
    public final AppCompatTextView txtReadingReportTitle;

    @NonNull
    public final AppCompatTextView txtSeeFullReport;

    private LayoutReadingReportInfoBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull LinearLayoutCompat linearLayoutCompat, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3, @NonNull AppCompatTextView appCompatTextView4, @NonNull AppCompatTextView appCompatTextView5, @NonNull AppCompatTextView appCompatTextView6, @NonNull AppCompatTextView appCompatTextView7) {
        this.rootView = constraintLayout;
        this.imgReportIcon = appCompatImageView;
        this.imgShowFullReport = appCompatImageView2;
        this.llTodayReadingReportContainer = linearLayoutCompat;
        this.txtReadingReportAndText = appCompatTextView;
        this.txtReadingReportPartIIText = appCompatTextView2;
        this.txtReadingReportPartIIValue = appCompatTextView3;
        this.txtReadingReportPartIText = appCompatTextView4;
        this.txtReadingReportPartIValue = appCompatTextView5;
        this.txtReadingReportTitle = appCompatTextView6;
        this.txtSeeFullReport = appCompatTextView7;
    }

    @NonNull
    public static LayoutReadingReportInfoBinding bind(@NonNull View view) {
        int i = R.id.imgReportIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgReportIcon);
        if (appCompatImageView != null) {
            i = R.id.imgShowFullReport;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgShowFullReport);
            if (appCompatImageView2 != null) {
                i = R.id.llTodayReadingReportContainer;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, R.id.llTodayReadingReportContainer);
                if (linearLayoutCompat != null) {
                    i = R.id.txtReadingReportAndText;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReadingReportAndText);
                    if (appCompatTextView != null) {
                        i = R.id.txtReadingReportPartIIText;
                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReadingReportPartIIText);
                        if (appCompatTextView2 != null) {
                            i = R.id.txtReadingReportPartIIValue;
                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReadingReportPartIIValue);
                            if (appCompatTextView3 != null) {
                                i = R.id.txtReadingReportPartIText;
                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReadingReportPartIText);
                                if (appCompatTextView4 != null) {
                                    i = R.id.txtReadingReportPartIValue;
                                    AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReadingReportPartIValue);
                                    if (appCompatTextView5 != null) {
                                        i = R.id.txtReadingReportTitle;
                                        AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReadingReportTitle);
                                        if (appCompatTextView6 != null) {
                                            i = R.id.txtSeeFullReport;
                                            AppCompatTextView appCompatTextView7 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtSeeFullReport);
                                            if (appCompatTextView7 != null) {
                                                return new LayoutReadingReportInfoBinding((ConstraintLayout) view, appCompatImageView, appCompatImageView2, linearLayoutCompat, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6, appCompatTextView7);
                                            }
                                        }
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
    public static LayoutReadingReportInfoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutReadingReportInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_reading_report_info, viewGroup, false);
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
