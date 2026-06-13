package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class bg3 extends ag3 {
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean u(java.lang.CharSequence r4) {
        /*
            java.lang.String r0 = "<this>"
            defpackage.kb.f(r4, r0)
            int r0 = r4.length()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L45
            jj1 r0 = new jj1
            int r3 = r4.length()
            int r3 = r3 + (-1)
            r0.<init>(r1, r3)
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L27
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L27
        L25:
            r4 = 1
            goto L43
        L27:
            java.util.Iterator r0 = r0.iterator()
        L2b:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L25
            r3 = r0
            fj1 r3 = (defpackage.fj1) r3
            int r3 = r3.nextInt()
            char r3 = r4.charAt(r3)
            boolean r3 = defpackage.ky0.k(r3)
            if (r3 != 0) goto L2b
            r4 = 0
        L43:
            if (r4 == 0) goto L46
        L45:
            r1 = 1
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg3.u(java.lang.CharSequence):boolean");
    }

    public static final boolean v(String str, String str2, int i, int i2, boolean z) {
        kb.f(str, "<this>");
        kb.f(str2, "other");
        return !z ? str.regionMatches(0, str2, i, i2) : str.regionMatches(z, 0, str2, i, i2);
    }

    public static String w(String str, String str2, String str3) {
        kb.f(str, "<this>");
        int iA = eg3.A(str, str2, 0, false);
        if (iA < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, iA);
            sb.append(str3);
            i2 = iA + length;
            if (iA >= str.length()) {
                break;
            }
            iA = eg3.A(str, str2, iA + i, false);
        } while (iA > 0);
        sb.append((CharSequence) str, i2, str.length());
        String string = sb.toString();
        kb.e(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static boolean x(String str, String str2) {
        kb.f(str, "<this>");
        return str.startsWith(str2);
    }
}
