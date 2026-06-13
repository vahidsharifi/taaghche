package defpackage;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v1 implements r80 {
    public static final /* synthetic */ v1 a = new v1();

    public static final Paint.Join a(int i) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            return Paint.Join.MITER;
        }
        if (i2 == 1) {
            return Paint.Join.ROUND;
        }
        if (i2 != 2) {
            return null;
        }
        return Paint.Join.BEVEL;
    }

    public static String b(int i, String str, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    public static String c(String str, long j) {
        return str + j;
    }

    public static String d(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder e(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    @Override // defpackage.r80
    public void accept(Object obj) {
    }
}
