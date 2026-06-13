package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutReminderBottomSheetButtonsBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView txtCancelReadingReminder;

    @NonNull
    public final AppCompatTextView txtConfirmReadingReminder;

    @NonNull
    public final View vSeprator;

    private LayoutReminderBottomSheetButtonsBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull View view) {
        this.rootView = constraintLayout;
        this.txtCancelReadingReminder = appCompatTextView;
        this.txtConfirmReadingReminder = appCompatTextView2;
        this.vSeprator = view;
    }

    @NonNull
    public static LayoutReminderBottomSheetButtonsBinding bind(@NonNull View view) {
        int i = R.id.txtCancelReadingReminder;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtCancelReadingReminder);
        if (appCompatTextView != null) {
            i = R.id.txtConfirmReadingReminder;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtConfirmReadingReminder);
            if (appCompatTextView2 != null) {
                i = R.id.vSeprator;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.vSeprator);
                if (viewFindChildViewById != null) {
                    return new LayoutReminderBottomSheetButtonsBinding((ConstraintLayout) view, appCompatTextView, appCompatTextView2, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutReminderBottomSheetButtonsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutReminderBottomSheetButtonsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_reminder_bottom_sheet_buttons, viewGroup, false);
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
