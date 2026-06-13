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
public final class LayoutReadingDeskHeaderBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView imgDeskCollapseIcon;

    @NonNull
    public final AppCompatImageView imgDeskSync;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView txtDeskBooksNumber;

    @NonNull
    public final AppCompatTextView txtDeskHeaderSubtitle;

    @NonNull
    public final AppCompatTextView txtDeskHeaderTitle;

    private LayoutReadingDeskHeaderBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.rootView = constraintLayout;
        this.imgDeskCollapseIcon = appCompatImageView;
        this.imgDeskSync = appCompatImageView2;
        this.txtDeskBooksNumber = appCompatTextView;
        this.txtDeskHeaderSubtitle = appCompatTextView2;
        this.txtDeskHeaderTitle = appCompatTextView3;
    }

    @NonNull
    public static LayoutReadingDeskHeaderBinding bind(@NonNull View view) {
        int i = R.id.imgDeskCollapseIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgDeskCollapseIcon);
        if (appCompatImageView != null) {
            i = R.id.imgDeskSync;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgDeskSync);
            if (appCompatImageView2 != null) {
                i = R.id.txtDeskBooksNumber;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtDeskBooksNumber);
                if (appCompatTextView != null) {
                    i = R.id.txtDeskHeaderSubtitle;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtDeskHeaderSubtitle);
                    if (appCompatTextView2 != null) {
                        i = R.id.txtDeskHeaderTitle;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtDeskHeaderTitle);
                        if (appCompatTextView3 != null) {
                            return new LayoutReadingDeskHeaderBinding((ConstraintLayout) view, appCompatImageView, appCompatImageView2, appCompatTextView, appCompatTextView2, appCompatTextView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutReadingDeskHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutReadingDeskHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_reading_desk_header, viewGroup, false);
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
