package com.google.android.material.datepicker;

import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import defpackage.ks3;
import defpackage.yt;
import defpackage.zt;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends BaseAdapter {
    public static final int f = ks3.i(null).getMaximum(4);
    public final Month a;
    public final DateSelector<?> b;
    public Collection<Long> c;
    public zt d;
    public final CalendarConstraints e;

    public e(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints) {
        this.a = month;
        this.b = dateSelector;
        this.e = calendarConstraints;
        this.c = dateSelector.p0();
    }

    public final int c(int i) {
        return d() + (i - 1);
    }

    public final int d() {
        return this.a.e();
    }

    @Override // android.widget.Adapter
    @Nullable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        if (i < this.a.e() || i > f()) {
            return null;
        }
        Month month = this.a;
        return Long.valueOf(month.f((i - month.e()) + 1));
    }

    public final int f() {
        return (this.a.e() + this.a.e) - 1;
    }

    public final void g(@Nullable TextView textView, long j) {
        yt ytVar;
        if (textView == null) {
            return;
        }
        boolean z = false;
        if (this.e.c.n0(j)) {
            textView.setEnabled(true);
            Iterator<Long> it = this.b.p0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (ks3.a(j) == ks3.a(it.next().longValue())) {
                    z = true;
                    break;
                }
            }
            ytVar = z ? this.d.b : ks3.h().getTimeInMillis() == j ? this.d.c : this.d.a;
        } else {
            textView.setEnabled(false);
            ytVar = this.d.g;
        }
        ytVar.b(textView);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return d() + this.a.e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.a.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0083  */
    @Override // android.widget.Adapter
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View getView(int r7, @androidx.annotation.Nullable android.view.View r8, @androidx.annotation.NonNull android.view.ViewGroup r9) {
        /*
            r6 = this;
            android.content.Context r0 = r9.getContext()
            zt r1 = r6.d
            if (r1 != 0) goto Lf
            zt r1 = new zt
            r1.<init>(r0)
            r6.d = r1
        Lf:
            r0 = r8
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r8 != 0) goto L27
            android.content.Context r8 = r9.getContext()
            android.view.LayoutInflater r8 = android.view.LayoutInflater.from(r8)
            r0 = 2131558866(0x7f0d01d2, float:1.874306E38)
            android.view.View r8 = r8.inflate(r0, r9, r1)
            r0 = r8
            android.widget.TextView r0 = (android.widget.TextView) r0
        L27:
            int r8 = r6.d()
            int r8 = r7 - r8
            if (r8 < 0) goto L83
            com.google.android.material.datepicker.Month r9 = r6.a
            int r2 = r9.e
            if (r8 < r2) goto L36
            goto L83
        L36:
            r2 = 1
            int r8 = r8 + r2
            r0.setTag(r9)
            android.content.res.Resources r9 = r0.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
            java.util.Locale r9 = r9.locale
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)
            r3[r1] = r4
            java.lang.String r4 = "%d"
            java.lang.String r9 = java.lang.String.format(r9, r4, r3)
            r0.setText(r9)
            com.google.android.material.datepicker.Month r9 = r6.a
            long r8 = r9.f(r8)
            com.google.android.material.datepicker.Month r3 = r6.a
            int r3 = r3.c
            com.google.android.material.datepicker.Month r4 = new com.google.android.material.datepicker.Month
            java.util.Calendar r5 = defpackage.ks3.h()
            r4.<init>(r5)
            int r4 = r4.c
            if (r3 != r4) goto L75
            java.lang.String r8 = defpackage.qd0.c(r8)
            r0.setContentDescription(r8)
            goto L7c
        L75:
            java.lang.String r8 = defpackage.qd0.e(r8)
            r0.setContentDescription(r8)
        L7c:
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L8b
        L83:
            r8 = 8
            r0.setVisibility(r8)
            r0.setEnabled(r1)
        L8b:
            java.lang.Long r7 = r6.getItem(r7)
            if (r7 != 0) goto L92
            goto L99
        L92:
            long r7 = r7.longValue()
            r6.g(r0, r7)
        L99:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.e.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public final void h(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (Month.d(j).equals(this.a)) {
            Calendar calendarD = ks3.d(this.a.a);
            calendarD.setTimeInMillis(j);
            g((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().c(calendarD.get(5)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
