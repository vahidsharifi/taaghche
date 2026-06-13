package com.google.android.material.datepicker;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.ks3;
import defpackage.lk3;
import defpackage.od0;
import ir.mservices.mybook.R;
import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends lk3 {

    @NonNull
    public final TextInputLayout a;
    public final DateFormat b;
    public final CalendarConstraints c;
    public final String d;
    public final RunnableC0079a e;
    public od0 f;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    public class RunnableC0079a implements Runnable {
        public final /* synthetic */ String a;

        public RunnableC0079a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            TextInputLayout textInputLayout = aVar.a;
            DateFormat dateFormat = aVar.b;
            Context context = textInputLayout.getContext();
            textInputLayout.setError(context.getString(R.string.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_use), this.a) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_example), dateFormat.format(new Date(ks3.h().getTimeInMillis()))));
            a.this.a();
        }
    }

    public a(String str, DateFormat dateFormat, @NonNull TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.b = dateFormat;
        this.a = textInputLayout;
        this.c = calendarConstraints;
        this.d = textInputLayout.getContext().getString(R.string.mtrl_picker_out_of_range);
        this.e = new RunnableC0079a(str);
    }

    public abstract void a();

    public abstract void b(@Nullable Long l);

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    @Override // defpackage.lk3, android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onTextChanged(@androidx.annotation.NonNull java.lang.CharSequence r7, int r8, int r9, int r10) {
        /*
            r6 = this;
            com.google.android.material.textfield.TextInputLayout r8 = r6.a
            com.google.android.material.datepicker.a$a r9 = r6.e
            r8.removeCallbacks(r9)
            com.google.android.material.textfield.TextInputLayout r8 = r6.a
            od0 r9 = r6.f
            r8.removeCallbacks(r9)
            com.google.android.material.textfield.TextInputLayout r8 = r6.a
            r9 = 0
            r8.setError(r9)
            r6.b(r9)
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 == 0) goto L1e
            return
        L1e:
            r0 = 1000(0x3e8, double:4.94E-321)
            java.text.DateFormat r8 = r6.b     // Catch: java.text.ParseException -> L73
            java.lang.String r7 = r7.toString()     // Catch: java.text.ParseException -> L73
            java.util.Date r7 = r8.parse(r7)     // Catch: java.text.ParseException -> L73
            com.google.android.material.textfield.TextInputLayout r8 = r6.a     // Catch: java.text.ParseException -> L73
            r8.setError(r9)     // Catch: java.text.ParseException -> L73
            long r8 = r7.getTime()     // Catch: java.text.ParseException -> L73
            com.google.android.material.datepicker.CalendarConstraints r10 = r6.c     // Catch: java.text.ParseException -> L73
            com.google.android.material.datepicker.CalendarConstraints$DateValidator r10 = r10.c     // Catch: java.text.ParseException -> L73
            boolean r10 = r10.n0(r8)     // Catch: java.text.ParseException -> L73
            if (r10 == 0) goto L66
            com.google.android.material.datepicker.CalendarConstraints r10 = r6.c     // Catch: java.text.ParseException -> L73
            com.google.android.material.datepicker.Month r2 = r10.a     // Catch: java.text.ParseException -> L73
            r3 = 1
            long r4 = r2.f(r3)     // Catch: java.text.ParseException -> L73
            int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r2 > 0) goto L57
            com.google.android.material.datepicker.Month r10 = r10.b     // Catch: java.text.ParseException -> L73
            int r2 = r10.e     // Catch: java.text.ParseException -> L73
            long r4 = r10.f(r2)     // Catch: java.text.ParseException -> L73
            int r10 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r10 > 0) goto L57
            goto L58
        L57:
            r3 = 0
        L58:
            if (r3 == 0) goto L66
            long r7 = r7.getTime()     // Catch: java.text.ParseException -> L73
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.text.ParseException -> L73
            r6.b(r7)     // Catch: java.text.ParseException -> L73
            return
        L66:
            od0 r7 = new od0     // Catch: java.text.ParseException -> L73
            r7.<init>(r6, r8)     // Catch: java.text.ParseException -> L73
            r6.f = r7     // Catch: java.text.ParseException -> L73
            com.google.android.material.textfield.TextInputLayout r8 = r6.a     // Catch: java.text.ParseException -> L73
            r8.postDelayed(r7, r0)     // Catch: java.text.ParseException -> L73
            goto L7a
        L73:
            com.google.android.material.textfield.TextInputLayout r7 = r6.a
            com.google.android.material.datepicker.a$a r8 = r6.e
            r7.postDelayed(r8, r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.a.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }
}
