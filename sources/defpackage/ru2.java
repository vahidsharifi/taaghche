package defpackage;

import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText;

/* JADX INFO: loaded from: classes2.dex */
public final class ru2 extends j1 {
    @Override // defpackage.j1
    public final void d(ViewBinding viewBinding, FragmentActivity fragmentActivity) {
        super.d(viewBinding, fragmentActivity);
        int iH1 = a().H1(c());
        for (TextView textView : new TextView[]{(AppCompatTextView) b().getRoot().findViewById(R.id.txtReminderTitle), (FarsiTimePickerEditText) b().getRoot().findViewById(R.id.edtHourEditor), (FarsiTimePickerEditText) b().getRoot().findViewById(R.id.edtMinuteEditor)}) {
            if (textView != null) {
                textView.setTextColor(iH1);
            }
        }
        int iV = a().v(c());
        for (TextView textView2 : new TextView[]{(AppCompatTextView) b().getRoot().findViewById(R.id.txtTimePickerColon), (AppCompatTextView) b().getRoot().findViewById(R.id.txtTimeEditorColon)}) {
            if (textView2 != null) {
                textView2.setTextColor(iV);
            }
        }
        int iO1 = a().o1(c());
        for (TextView textView3 : new TextView[]{(AppCompatTextView) b().getRoot().findViewById(R.id.txtReminderSubtitle), (AppCompatTextView) b().getRoot().findViewById(R.id.txtRemindingDaysTitle), (AppCompatTextView) b().getRoot().findViewById(R.id.txtCancelReadingReminder)}) {
            if (textView3 != null) {
                textView3.setTextColor(iO1);
            }
        }
        int iY = a().Y(c());
        for (TextView textView4 : new TextView[]{(AppCompatTextView) b().getRoot().findViewById(R.id.txtConfirmReadingReminder)}) {
            if (textView4 != null) {
                textView4.setTextColor(iY);
            }
        }
        b().getRoot().setBackground(a().x1(c()));
        b().getRoot().findViewById(R.id.reminderTopSeparator).setBackground(a().f(c()));
        b().getRoot().findViewById(R.id.reminderBottomSeparator).setBackground(a().f(c()));
        b().getRoot().findViewById(R.id.vSeprator).setBackground(a().f(c()));
        ((FarsiTimePickerEditText) b().getRoot().findViewById(R.id.edtMinuteEditor)).setBackgroundColor(a().w1(c()));
        ((FarsiTimePickerEditText) b().getRoot().findViewById(R.id.edtMinuteEditor)).setHighlightColor(a().t0(c()));
        ((FarsiTimePickerEditText) b().getRoot().findViewById(R.id.edtHourEditor)).setBackgroundColor(a().w1(c()));
        ((FarsiTimePickerEditText) b().getRoot().findViewById(R.id.edtHourEditor)).setHighlightColor(a().t0(c()));
        ((AppCompatTextView) b().getRoot().findViewById(R.id.txtTimeEditorColon)).setBackgroundColor(a().w1(c()));
    }
}
