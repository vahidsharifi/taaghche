package defpackage;

import android.os.Build;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class qd0 {
    public static String a(long j) {
        Calendar calendarH = ks3.h();
        Calendar calendarI = ks3.i(null);
        calendarI.setTimeInMillis(j);
        return calendarH.get(1) == calendarI.get(1) ? b(j, Locale.getDefault()) : d(j, Locale.getDefault());
    }

    public static String b(long j, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return ks3.c("MMMd", locale).format(new Date(j));
        }
        AtomicReference<il3> atomicReference = ks3.a;
        DateFormat dateInstance = DateFormat.getDateInstance(2, locale);
        dateInstance.setTimeZone(ks3.g());
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) dateInstance;
        String pattern = simpleDateFormat.toPattern();
        int iB = ks3.b(pattern, "yY", 1, 0);
        if (iB < pattern.length()) {
            int iB2 = ks3.b(pattern, "EMd", 1, iB);
            pattern = pattern.replace(pattern.substring(ks3.b(pattern, iB2 < pattern.length() ? "EMd," : "EMd", -1, iB) + 1, iB2), " ").trim();
        }
        simpleDateFormat.applyPattern(pattern);
        return simpleDateFormat.format(new Date(j));
    }

    public static String c(long j) {
        Locale locale = Locale.getDefault();
        if (Build.VERSION.SDK_INT >= 24) {
            return ks3.c("MMMEd", locale).format(new Date(j));
        }
        AtomicReference<il3> atomicReference = ks3.a;
        DateFormat dateInstance = DateFormat.getDateInstance(0, locale);
        dateInstance.setTimeZone(ks3.g());
        return dateInstance.format(new Date(j));
    }

    public static String d(long j, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return ks3.c("yMMMd", locale).format(new Date(j));
        }
        AtomicReference<il3> atomicReference = ks3.a;
        DateFormat dateInstance = DateFormat.getDateInstance(2, locale);
        dateInstance.setTimeZone(ks3.g());
        return dateInstance.format(new Date(j));
    }

    public static String e(long j) {
        Locale locale = Locale.getDefault();
        if (Build.VERSION.SDK_INT >= 24) {
            return ks3.c("yMMMEd", locale).format(new Date(j));
        }
        AtomicReference<il3> atomicReference = ks3.a;
        DateFormat dateInstance = DateFormat.getDateInstance(0, locale);
        dateInstance.setTimeZone(ks3.g());
        return dateInstance.format(new Date(j));
    }
}
