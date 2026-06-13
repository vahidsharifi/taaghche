package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.util.Patterns;
import ir.mservices.mybook.R;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class tf3 {
    public static final Pattern a = Pattern.compile("([0۰][9۹])([0123456789۰۱۲۳۴۵۶۷۸۹]){9}");
    public static final char[] b = {1776, 1777, 1778, 1779, 1780, 1781, 1782, 1783, 1784, 1785};
    public static final int d = 1776;
    public static final int e = 1785;
    public static final int c = 1776 - 48;

    public static String a(int i) {
        return b(String.valueOf(i));
    }

    public static String b(String str) {
        String strValueOf = String.valueOf(str);
        for (int i = 0; i < strValueOf.length(); i++) {
            char cCharAt = strValueOf.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                strValueOf = strValueOf.replace(cCharAt, b[Integer.valueOf(strValueOf.substring(i, i + 1)).intValue()]);
            }
        }
        return strValueOf;
    }

    public static String c(String str, boolean z) {
        return z ? str : b(str);
    }

    public static String d(String str) {
        String strValueOf = String.valueOf(str);
        for (int i = 0; i < strValueOf.length(); i++) {
            char cCharAt = strValueOf.charAt(i);
            if (cCharAt >= d && cCharAt <= e) {
                strValueOf = strValueOf.replace(cCharAt, (char) (cCharAt - c));
            }
        }
        return strValueOf;
    }

    public static SpannableStringBuilder e(float f, boolean z, String str, Context context, int i) {
        return f == 0.0f ? SpannableStringBuilder.valueOf(context.getResources().getString(R.string.free)) : f(f, z, str, i);
    }

    public static SpannableStringBuilder f(float f, boolean z, String str, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(c(z ? String.format("%.2f", Float.valueOf(f)) : String.format("%,.0f", Float.valueOf(f)), z));
        sb.append(" ");
        sb.append(str);
        String string = sb.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i), string.length() - str.length(), string.length(), 33);
        return spannableStringBuilder;
    }

    public static boolean g(String str) {
        if (str == null) {
            return false;
        }
        return Patterns.EMAIL_ADDRESS.matcher(str).matches();
    }
}
