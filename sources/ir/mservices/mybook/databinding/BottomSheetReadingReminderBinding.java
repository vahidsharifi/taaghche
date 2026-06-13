package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class BottomSheetReadingReminderBinding implements ViewBinding {

    @Nullable
    public final Guideline glVer10;

    @Nullable
    public final Guideline glVer22;

    @Nullable
    public final Guideline glVer25;

    @Nullable
    public final Guideline glVer33;

    @Nullable
    public final Guideline glVer66;

    @Nullable
    public final Guideline glVer75;

    @Nullable
    public final Guideline glVer78;

    @Nullable
    public final Guideline glVer90;

    @NonNull
    public final LayoutReminderBottomSheetButtonsBinding layoutReminderBottomSheetButtons;

    @NonNull
    public final LayoutReminderTimeEditorBinding layoutTimeEditor;

    @NonNull
    public final LayoutReminderTimePickerBinding layoutTimePicker;

    @NonNull
    public final View reminderBottomSeparator;

    @NonNull
    public final View reminderTopSeparator;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvRemindingDays;

    @NonNull
    public final AppCompatTextView txtReminderSubtitle;

    @NonNull
    public final AppCompatTextView txtReminderTitle;

    @NonNull
    public final AppCompatTextView txtRemindingDaysTitle;

    private BottomSheetReadingReminderBinding(@NonNull ConstraintLayout constraintLayout, @Nullable Guideline guideline, @Nullable Guideline guideline2, @Nullable Guideline guideline3, @Nullable Guideline guideline4, @Nullable Guideline guideline5, @Nullable Guideline guideline6, @Nullable Guideline guideline7, @Nullable Guideline guideline8, @NonNull LayoutReminderBottomSheetButtonsBinding layoutReminderBottomSheetButtonsBinding, @NonNull LayoutReminderTimeEditorBinding layoutReminderTimeEditorBinding, @NonNull LayoutReminderTimePickerBinding layoutReminderTimePickerBinding, @NonNull View view, @NonNull View view2, @NonNull RecyclerView recyclerView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.rootView = constraintLayout;
        this.glVer10 = guideline;
        this.glVer22 = guideline2;
        this.glVer25 = guideline3;
        this.glVer33 = guideline4;
        this.glVer66 = guideline5;
        this.glVer75 = guideline6;
        this.glVer78 = guideline7;
        this.glVer90 = guideline8;
        this.layoutReminderBottomSheetButtons = layoutReminderBottomSheetButtonsBinding;
        this.layoutTimeEditor = layoutReminderTimeEditorBinding;
        this.layoutTimePicker = layoutReminderTimePickerBinding;
        this.reminderBottomSeparator = view;
        this.reminderTopSeparator = view2;
        this.rvRemindingDays = recyclerView;
        this.txtReminderSubtitle = appCompatTextView;
        this.txtReminderTitle = appCompatTextView2;
        this.txtRemindingDaysTitle = appCompatTextView3;
    }

    @NonNull
    public static BottomSheetReadingReminderBinding bind(@NonNull View view) {
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, R.id.glVer10);
        Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, R.id.glVer22);
        Guideline guideline3 = (Guideline) ViewBindings.findChildViewById(view, R.id.glVer25);
        Guideline guideline4 = (Guideline) ViewBindings.findChildViewById(view, R.id.glVer33);
        Guideline guideline5 = (Guideline) ViewBindings.findChildViewById(view, R.id.glVer66);
        Guideline guideline6 = (Guideline) ViewBindings.findChildViewById(view, R.id.glVer75);
        Guideline guideline7 = (Guideline) ViewBindings.findChildViewById(view, R.id.glVer78);
        Guideline guideline8 = (Guideline) ViewBindings.findChildViewById(view, R.id.glVer90);
        int i = R.id.layoutReminderBottomSheetButtons;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutReminderBottomSheetButtons);
        if (viewFindChildViewById != null) {
            LayoutReminderBottomSheetButtonsBinding layoutReminderBottomSheetButtonsBindingBind = LayoutReminderBottomSheetButtonsBinding.bind(viewFindChildViewById);
            i = R.id.layoutTimeEditor;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.layoutTimeEditor);
            if (viewFindChildViewById2 != null) {
                LayoutReminderTimeEditorBinding layoutReminderTimeEditorBindingBind = LayoutReminderTimeEditorBinding.bind(viewFindChildViewById2);
                i = R.id.layoutTimePicker;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.layoutTimePicker);
                if (viewFindChildViewById3 != null) {
                    LayoutReminderTimePickerBinding layoutReminderTimePickerBindingBind = LayoutReminderTimePickerBinding.bind(viewFindChildViewById3);
                    i = R.id.reminderBottomSeparator;
                    View viewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.reminderBottomSeparator);
                    if (viewFindChildViewById4 != null) {
                        i = R.id.reminderTopSeparator;
                        View viewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.reminderTopSeparator);
                        if (viewFindChildViewById5 != null) {
                            i = R.id.rvRemindingDays;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.rvRemindingDays);
                            if (recyclerView != null) {
                                i = R.id.txtReminderSubtitle;
                                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReminderSubtitle);
                                if (appCompatTextView != null) {
                                    i = R.id.txtReminderTitle;
                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtReminderTitle);
                                    if (appCompatTextView2 != null) {
                                        i = R.id.txtRemindingDaysTitle;
                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtRemindingDaysTitle);
                                        if (appCompatTextView3 != null) {
                                            return new BottomSheetReadingReminderBinding((ConstraintLayout) view, guideline, guideline2, guideline3, guideline4, guideline5, guideline6, guideline7, guideline8, layoutReminderBottomSheetButtonsBindingBind, layoutReminderTimeEditorBindingBind, layoutReminderTimePickerBindingBind, viewFindChildViewById4, viewFindChildViewById5, recyclerView, appCompatTextView, appCompatTextView2, appCompatTextView3);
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
    public static BottomSheetReadingReminderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static BottomSheetReadingReminderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.bottom_sheet_reading_reminder, viewGroup, false);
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
