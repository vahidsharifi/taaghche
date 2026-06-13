package defpackage;

import androidx.annotation.Nullable;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.RangeDateSelector;
import com.google.android.material.datepicker.a;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class mo2 extends a {
    public final /* synthetic */ TextInputLayout g;
    public final /* synthetic */ TextInputLayout h;
    public final /* synthetic */ cc2 i;
    public final /* synthetic */ RangeDateSelector j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo2(RangeDateSelector rangeDateSelector, String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, cc2 cc2Var) {
        super(str, dateFormat, textInputLayout, calendarConstraints);
        this.j = rangeDateSelector;
        this.g = textInputLayout2;
        this.h = textInputLayout3;
        this.i = cc2Var;
    }

    @Override // com.google.android.material.datepicker.a
    public final void a() {
        RangeDateSelector rangeDateSelector = this.j;
        rangeDateSelector.e = null;
        RangeDateSelector.a(rangeDateSelector, this.g, this.h, this.i);
    }

    @Override // com.google.android.material.datepicker.a
    public final void b(@Nullable Long l) {
        RangeDateSelector rangeDateSelector = this.j;
        rangeDateSelector.e = l;
        RangeDateSelector.a(rangeDateSelector, this.g, this.h, this.i);
    }
}
