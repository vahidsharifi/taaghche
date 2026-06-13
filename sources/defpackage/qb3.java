package defpackage;

import androidx.annotation.Nullable;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.datepicker.a;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class qb3 extends a {
    public final /* synthetic */ cc2 g;
    public final /* synthetic */ SingleDateSelector h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb3(SingleDateSelector singleDateSelector, String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, cc2 cc2Var) {
        super(str, dateFormat, textInputLayout, calendarConstraints);
        this.h = singleDateSelector;
        this.g = cc2Var;
    }

    @Override // com.google.android.material.datepicker.a
    public final void a() {
        this.g.a();
    }

    @Override // com.google.android.material.datepicker.a
    public final void b(@Nullable Long l) {
        if (l == null) {
            this.h.a = null;
        } else {
            this.h.a = Long.valueOf(l.longValue());
        }
        this.g.b(this.h.a);
    }
}
