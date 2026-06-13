package defpackage;

import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p0 {
    public static String a(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String b(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder c(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }
}
