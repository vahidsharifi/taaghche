package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutReminderTimePickerBinding implements ViewBinding {

    @NonNull
    public final RecyclerView crvHourPicker;

    @NonNull
    public final RecyclerView crvMinutePicker;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView txtTimePickerColon;

    private LayoutReminderTimePickerBinding(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2, @NonNull AppCompatTextView appCompatTextView) {
        this.rootView = constraintLayout;
        this.crvHourPicker = recyclerView;
        this.crvMinutePicker = recyclerView2;
        this.txtTimePickerColon = appCompatTextView;
    }

    @NonNull
    public static LayoutReminderTimePickerBinding bind(@NonNull View view) {
        int i = R.id.crvHourPicker;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.crvHourPicker);
        if (recyclerView != null) {
            i = R.id.crvMinutePicker;
            RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, R.id.crvMinutePicker);
            if (recyclerView2 != null) {
                i = R.id.txtTimePickerColon;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtTimePickerColon);
                if (appCompatTextView != null) {
                    return new LayoutReminderTimePickerBinding((ConstraintLayout) view, recyclerView, recyclerView2, appCompatTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutReminderTimePickerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutReminderTimePickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_reminder_time_picker, viewGroup, false);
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
