package defpackage;

import defpackage.no1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.BottomSheetReadingReminderBinding;
import ir.mservices.presentation.recyclerview.layoutmanager.TimePickerLayoutManager;
import ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText;

/* JADX INFO: loaded from: classes2.dex */
public final class ku2 implements no1.a {
    public final /* synthetic */ ju2 a;

    public ku2(ju2 ju2Var) {
        this.a = ju2Var;
    }

    @Override // no1.a
    public final void a() {
        ju2 ju2Var = this.a;
        if (ju2Var.m) {
            BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding = ju2Var.h;
            if (bottomSheetReadingReminderBinding == null) {
                kb.m("binding");
                throw null;
            }
            Integer numValueOf = Integer.valueOf(String.valueOf(((FarsiTimePickerEditText) bottomSheetReadingReminderBinding.getRoot().findViewById(R.id.edtHourEditor)).getText()));
            BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding2 = ju2Var.h;
            if (bottomSheetReadingReminderBinding2 == null) {
                kb.m("binding");
                throw null;
            }
            Integer numValueOf2 = Integer.valueOf(String.valueOf(((FarsiTimePickerEditText) bottomSheetReadingReminderBinding2.getRoot().findViewById(R.id.edtMinuteEditor)).getText()));
            TimePickerLayoutManager timePickerLayoutManager = ju2Var.i;
            if (timePickerLayoutManager == null) {
                kb.m("hourPickerLayoutManager");
                throw null;
            }
            kb.e(numValueOf, uu2.COL_HOUR);
            timePickerLayoutManager.scrollToPositionWithOffset(numValueOf.intValue() + 1073741807, 2);
            TimePickerLayoutManager timePickerLayoutManager2 = ju2Var.j;
            if (timePickerLayoutManager2 == null) {
                kb.m("minutePickerLayoutManager");
                throw null;
            }
            kb.e(numValueOf2, uu2.COL_MINUTE);
            timePickerLayoutManager2.scrollToPositionWithOffset(numValueOf2.intValue() + 1073741819, 2);
            ju2.w2(this.a, false);
            ju2 ju2Var2 = this.a;
            BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding3 = ju2Var2.h;
            if (bottomSheetReadingReminderBinding3 == null) {
                kb.m("binding");
                throw null;
            }
            FarsiTimePickerEditText farsiTimePickerEditText = (FarsiTimePickerEditText) bottomSheetReadingReminderBinding3.getRoot().findViewById(R.id.edtHourEditor);
            farsiTimePickerEditText.removeTextChangedListener(farsiTimePickerEditText.b);
            BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding4 = ju2Var2.h;
            if (bottomSheetReadingReminderBinding4 == null) {
                kb.m("binding");
                throw null;
            }
            FarsiTimePickerEditText farsiTimePickerEditText2 = (FarsiTimePickerEditText) bottomSheetReadingReminderBinding4.getRoot().findViewById(R.id.edtMinuteEditor);
            farsiTimePickerEditText2.removeTextChangedListener(farsiTimePickerEditText2.b);
        }
    }

    @Override // no1.a
    public final void b() {
    }
}
