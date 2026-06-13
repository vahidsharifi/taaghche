package defpackage;

import android.text.format.DateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class sd0 {
    public static String a(Date date) {
        au auVar = new au(DateFormat.format("yyyy/MM/dd", date).toString());
        return auVar.a + "/" + c(auVar.b) + "/" + b(auVar.c);
    }

    public static String b(int i) {
        StringBuilder sbA = p12.a("");
        sbA.append(i >= 10 ? Integer.valueOf(i) : ad0.d("0", i));
        return sbA.toString();
    }

    public static String c(int i) {
        StringBuilder sbA = p12.a("");
        sbA.append(i >= 10 ? Integer.valueOf(i) : ad0.d("0", i));
        return sbA.toString();
    }
}
