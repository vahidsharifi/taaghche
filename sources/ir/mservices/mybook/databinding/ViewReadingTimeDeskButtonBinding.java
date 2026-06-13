package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewReadingTimeDeskButtonBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clReadingDeskButtonContainer;

    @NonNull
    public final FrameLayout flReadingDeskButtonContainer;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final AppCompatTextView txtReadingDeskButtonText;

    private ViewReadingTimeDeskButtonBinding(@NonNull FrameLayout frameLayout, @NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout2, @NonNull AppCompatTextView appCompatTextView) {
        this.rootView = frameLayout;
        this.clReadingDeskButtonContainer = constraintLayout;
        this.flReadingDeskButtonContainer = frameLayout2;
        this.txtReadingDeskButtonText = appCompatTextView;
    }

    @NonNull
    public static ViewReadingTimeDeskButtonBinding bind(@NonNull View view) {
        int i = R.id.clReadingDeskButtonContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clReadingDeskButtonContainer);
        if (constraintLayout != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReadingDeskButtonText);
            if (appCompatTextView != null) {
                return new ViewReadingTimeDeskButtonBinding(frameLayout, constraintLayout, frameLayout, appCompatTextView);
            }
            i = R.id.txtReadingDeskButtonText;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewReadingTimeDeskButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewReadingTimeDeskButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_reading_time_desk_button, viewGroup, false);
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
