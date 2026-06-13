package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ i b;

    public h(i iVar, int i) {
        this.b = iVar;
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Month monthC = Month.c(this.a, this.b.a.e.b);
        CalendarConstraints calendarConstraints = this.b.a.d;
        if (monthC.compareTo(calendarConstraints.a) < 0) {
            monthC = calendarConstraints.a;
        } else if (monthC.compareTo(calendarConstraints.b) > 0) {
            monthC = calendarConstraints.b;
        }
        this.b.a.x2(monthC);
        this.b.a.y2(1);
    }
}
