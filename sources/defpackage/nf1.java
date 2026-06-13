package defpackage;

import com.google.firebase.perf.FirebasePerformance;

/* JADX INFO: loaded from: classes3.dex */
public final class nf1 {
    static {
        kt.i("\"\\");
        kt.i("\t ,=");
    }

    public static long a(nx2 nx2Var) {
        String strC = nx2Var.f.c("Content-Length");
        if (strC != null) {
            try {
                return Long.parseLong(strC);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    public static boolean b(nx2 nx2Var) {
        if (nx2Var.a.b.equals(FirebasePerformance.HttpMethod.HEAD)) {
            return false;
        }
        int i = nx2Var.c;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && a(nx2Var) == -1 && !"chunked".equalsIgnoreCase(nx2Var.b("Transfer-Encoding"))) ? false : true;
    }

    public static int c(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02e8 A[LOOP:8: B:195:0x02e5->B:197:0x02e8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(defpackage.ga0 r33, defpackage.tf1 r34, defpackage.z81 r35) {
        /*
            Method dump skipped, instruction units count: 875
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf1.d(ga0, tf1, z81):void");
    }

    public static int e(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }
}
