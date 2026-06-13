package defpackage;

import defpackage.vc0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wc0 {
    public static int[] a() {
        return t6.c(15);
    }

    public static int b(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }

    public static ul2 c(vc0.j jVar, int i) {
        return km0.b(new vc0.j.a(jVar, i));
    }

    public static String d(int i, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static StringBuilder e(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }
}
