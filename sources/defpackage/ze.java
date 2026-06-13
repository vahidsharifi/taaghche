package defpackage;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ze {
    public static final String a(int i) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? "Unknown" : "ThreadCheck" : "CrashShield" : "CrashReport";
    }

    public static int b(String str, int i) {
        return String.valueOf(str).length() + i;
    }

    public static Bundle c(String str, int i, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i);
        bundle.putString(str2, str3);
        return bundle;
    }

    public static String d(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void e(int i, String str, int i2, String str2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(i2);
        Log.w(str2, sb.toString());
    }
}
