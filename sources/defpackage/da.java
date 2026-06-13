package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import com.google.android.gms.internal.auth.zzeb;
import defpackage.um1;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public class da implements ae {
    public static String a = null;
    public static boolean b = false;
    public static xm e;
    public static final di3 c = new di3("UNDEFINED");
    public static final di3 d = new di3("REUSABLE_CLAIMED");
    public static final pf4 f = new pf4(0);
    public static final tf4 g = new tf4();

    public static void b(int i, int i2) {
        xm xmVar = e;
        if (xmVar != null) {
            xmVar.getClass();
            Bundle bundle = new Bundle();
            bundle.putLong("book_id", i);
            bundle.putLong("user_id", i2);
            xmVar.c("bd_chappipurchase_click", bundle);
        }
    }

    public static void c(int i) {
        xm xmVar = e;
        if (xmVar != null) {
            xmVar.getClass();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", i);
            xmVar.c("bd_click_profilepicture", bundle);
        }
    }

    public static void d(String str) {
        xm xmVar = e;
        if (xmVar != null) {
            Bundle bundle = new Bundle();
            bundle.putString("book_type", str);
            xmVar.c("bd_click_sample", bundle);
        }
    }

    public static void e(String str, int i, int i2) {
        xm xmVar = e;
        if (xmVar != null) {
            xmVar.c("bd_dlBorrowed_click", xmVar.d(i, i2, str));
        }
    }

    public static void f(String str, int i, int i2) {
        xm xmVar = e;
        if (xmVar != null) {
            xmVar.c("bd_dlPurchased_click", xmVar.d(i, i2, str));
        }
    }

    public static void g(String str, int i, int i2, float f2, float f3, boolean z) {
        xm xmVar = e;
        if (xmVar != null) {
            Bundle bundleD = xmVar.d(i, i2, str);
            bundleD.putFloat("price", f2);
            bundleD.putFloat("realPrice", f3);
            bundleD.putBoolean("subscriptionAccess", z);
            xmVar.c("bd_purchase_book_click", bundleD);
        }
    }

    public static final boolean h(ArrayList arrayList) {
        return arrayList.contains(7) && arrayList.contains(2) && arrayList.contains(4);
    }

    public static final boolean i(ArrayList arrayList) {
        return arrayList.contains(1) && arrayList.contains(3) && arrayList.contains(5);
    }

    public static final boolean j(int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        return (i2 * 60) + ((i * 60) * 60) < calendar.get(13) + ((calendar.get(12) * 60) + ((calendar.get(11) * 60) * 60));
    }

    public static Application k(Context context) {
        if (context instanceof Application) {
            return (Application) context;
        }
        Context baseContext = context;
        while (baseContext instanceof ContextWrapper) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            if (baseContext instanceof Application) {
                return (Application) baseContext;
            }
        }
        throw new IllegalStateException("Could not find an Application in the given context: " + context);
    }

    public static final String l(Context context, ArrayList arrayList) {
        kb.f(context, "context");
        StringBuilder sb = new StringBuilder();
        s(arrayList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            kb.e(obj, "repeatingDays[i]");
            String string = context.getResources().getString(R.string.reading_reminder_days, uu2.getDayName(((Number) obj).intValue()));
            kb.e(string, "context.resources.getStr…ayName(day)\n            )");
            sb.append(string);
            if (i != arrayList.size() - 1) {
                sb.append("، ");
            }
        }
        String string2 = sb.toString();
        kb.e(string2, "daysBuilder.toString()");
        return string2;
    }

    public static final String m(Context context, uu2 uu2Var) {
        kb.f(context, "context");
        int hour = uu2Var.getHour();
        int minute = uu2Var.getMinute();
        Calendar calendar = Calendar.getInstance();
        int i = (minute * 60) + (hour * 60 * 60);
        int i2 = calendar.get(13) + (calendar.get(12) * 60) + (calendar.get(11) * 60 * 60);
        int iAbs = (!j(hour, minute) ? Math.abs(i - i2) : 86400 - Math.abs(i - i2)) / 60;
        int i3 = iAbs / 60;
        String string = context.getResources().getString(R.string.reading_reminder_alarm_set_message, n(i3 / 24, i3, iAbs % 60));
        kb.e(string, "context.resources.getStr…_alarm_set_message, text)");
        return string;
    }

    public static final String n(int i, int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            String str = String.format(" %d روز و", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            kb.e(str, "format(format, *args)");
            sb.append(str);
        }
        if (i2 > 0) {
            String str2 = String.format(" %d ساعت و", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
            kb.e(str2, "format(format, *args)");
            sb.append(str2);
        }
        if (i3 >= 0) {
            String str3 = String.format(" %d دقیقه", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
            kb.e(str3, "format(format, *args)");
            sb.append(str3);
        }
        String string = sb.toString();
        kb.e(string, "reminderTextBuilder.toString()");
        return zp3.j(string);
    }

    public static final List o(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList<Integer> arrayList3 = new ArrayList();
        for (int i = 1; i < 8; i++) {
            arrayList3.add(Integer.valueOf(i));
        }
        for (Integer num : arrayList3) {
            if (!arrayList.contains(num)) {
                arrayList2.add(num);
            }
        }
        s(arrayList2);
        return arrayList2;
    }

    public static final String p(Context context, ArrayList arrayList) {
        kb.f(context, "context");
        int size = arrayList.size();
        if (size == 0) {
            return "";
        }
        if (1 <= size && size < 3) {
            return l(context, arrayList);
        }
        if (size == 3) {
            if (i(arrayList)) {
                String string = context.getResources().getString(R.string.reading_reminder_odd_days);
                kb.e(string, "context.resources.getStr…eading_reminder_odd_days)");
                return string;
            }
            if (!h(arrayList)) {
                return l(context, arrayList);
            }
            String string2 = context.getResources().getString(R.string.reading_reminder_even_days);
            kb.e(string2, "context.resources.getStr…ading_reminder_even_days)");
            return string2;
        }
        if (size != 4) {
            if (size == 5) {
                List listO = o(arrayList);
                String string3 = context.getResources().getString(R.string.reading_reminder_every_day_excludings);
                kb.e(string3, "context.resources.getStr…der_every_day_excludings)");
                ArrayList arrayList2 = (ArrayList) listO;
                String str = String.format(string3, Arrays.copyOf(new Object[]{uu2.getDayName(((Number) arrayList2.get(0)).intValue()), uu2.getDayName(((Number) arrayList2.get(1)).intValue())}, 2));
                kb.e(str, "format(format, *args)");
                return str;
            }
            if (size != 6) {
                String string4 = context.getResources().getString(R.string.reading_reminder_every_day);
                kb.e(string4, "context.resources.getStr…ading_reminder_every_day)");
                return string4;
            }
            List listO2 = o(arrayList);
            String string5 = context.getResources().getString(R.string.reading_reminder_every_day_excluding);
            kb.e(string5, "context.resources.getStr…nder_every_day_excluding)");
            String str2 = String.format(string5, Arrays.copyOf(new Object[]{uu2.getDayName(((Number) ((ArrayList) listO2).get(0)).intValue())}, 1));
            kb.e(str2, "format(format, *args)");
            return str2;
        }
        if (i(arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                if (num == null || num.intValue() != 1) {
                    if (num == null || num.intValue() != 3) {
                        if (num == null || num.intValue() != 5) {
                            String string6 = context.getResources().getString(R.string.reading_reminder_odd_days_including);
                            kb.e(string6, "context.resources.getStr…inder_odd_days_including)");
                            kb.e(num, "dayValue");
                            String str3 = String.format(string6, Arrays.copyOf(new Object[]{uu2.getDayName(num.intValue())}, 1));
                            kb.e(str3, "format(format, *args)");
                            return str3;
                        }
                    }
                }
            }
            return "";
        }
        if (!h(arrayList)) {
            return l(context, arrayList);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Integer num2 = (Integer) it2.next();
            if (num2 == null || num2.intValue() != 7) {
                if (num2 == null || num2.intValue() != 2) {
                    if (num2 == null || num2.intValue() != 4) {
                        String string7 = context.getResources().getString(R.string.reading_reminder_even_days_including);
                        kb.e(string7, "context.resources.getStr…nder_even_days_including)");
                        kb.e(num2, "dayValue");
                        String str4 = String.format(string7, Arrays.copyOf(new Object[]{uu2.getDayName(num2.intValue())}, 1));
                        kb.e(str4, "format(format, *args)");
                        return str4;
                    }
                }
            }
        }
        return "";
    }

    public static final String q(int i, int i2) {
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, 2));
        kb.e(str, "format(format, *args)");
        return zp3.j(str);
    }

    /* JADX WARN: Finally extract failed */
    public static final void r(x90 x90Var, Object obj, y31 y31Var) {
        boolean z;
        if (!(x90Var instanceof kl0)) {
            x90Var.resumeWith(obj);
            return;
        }
        kl0 kl0Var = (kl0) x90Var;
        Object objL = l.l(obj, y31Var);
        if (kl0Var.d.isDispatchNeeded(kl0Var.getContext())) {
            kl0Var.f = objL;
            kl0Var.c = 1;
            kl0Var.d.dispatch(kl0Var.getContext(), kl0Var);
            return;
        }
        uk3 uk3Var = uk3.a;
        yt0 yt0VarA = uk3.a();
        if (yt0VarA.d0()) {
            kl0Var.f = objL;
            kl0Var.c = 1;
            yt0VarA.b0(kl0Var);
            return;
        }
        yt0VarA.c0(true);
        try {
            um1 um1Var = (um1) kl0Var.getContext().get(um1.b.a);
            if (um1Var == null || um1Var.isActive()) {
                z = false;
            } else {
                CancellationException cancellationExceptionX = um1Var.x();
                if (objL instanceof v60) {
                    ((v60) objL).b.invoke(cancellationExceptionX);
                }
                kl0Var.resumeWith(jk2.k(cancellationExceptionX));
                z = true;
            }
            if (!z) {
                x90<T> x90Var2 = kl0Var.e;
                Object obj2 = kl0Var.g;
                qa0 context = x90Var2.getContext();
                Object objC = tk3.c(context, obj2);
                gq3<?> gq3VarD = objC != tk3.a ? sa0.d(x90Var2, context, objC) : null;
                try {
                    kl0Var.e.resumeWith(obj);
                    if (gq3VarD == null || gq3VarD.e0()) {
                        tk3.a(context, objC);
                    }
                } catch (Throwable th) {
                    if (gq3VarD == null || gq3VarD.e0()) {
                        tk3.a(context, objC);
                    }
                    throw th;
                }
            }
            while (yt0VarA.f0()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final ArrayList s(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        if (arrayList.contains(7)) {
            arrayList.remove(arrayList.indexOf(7));
            arrayList.add(0, 7);
        }
        return arrayList;
    }

    public static String t(zzeb zzebVar) {
        StringBuilder sb = new StringBuilder(zzebVar.zzd());
        for (int i = 0; i < zzebVar.zzd(); i++) {
            byte bZza = zzebVar.zza(i);
            if (bZza == 34) {
                sb.append("\\\"");
            } else if (bZza == 39) {
                sb.append("\\'");
            } else if (bZza != 92) {
                switch (bZza) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bZza < 32 || bZza > 126) {
                            sb.append('\\');
                            sb.append((char) (((bZza >>> 6) & 3) + 48));
                            sb.append((char) (((bZza >>> 3) & 7) + 48));
                            sb.append((char) ((bZza & 7) + 48));
                        } else {
                            sb.append((char) bZza);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList, java.util.List<bj3>] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList, java.util.List<bj3>] */
    @Override // defpackage.ae
    public Spannable a(xd xdVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        for (int i = 0; i < xdVar.d.size(); i++) {
            bj3 bj3VarG = xdVar.g(i);
            if (bj3VarG.c()) {
                spannableStringBuilder.append((CharSequence) "\n");
            } else if (!bj3VarG.d() && bj3VarG.b != null) {
                if (i != xdVar.d.size() - 1 || xdVar.g(0).b.length() <= 1) {
                    spannableStringBuilder.append((CharSequence) bj3VarG.b);
                } else {
                    spannableStringBuilder.append((CharSequence) bj3VarG.b.replaceAll("\\s+$", ""));
                }
            }
        }
        return spannableStringBuilder;
    }
}
