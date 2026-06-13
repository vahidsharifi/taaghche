package defpackage;

import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.squareup.okhttp.HttpUrl;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class tf1 {
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List<String> f;
    public final List<String> g;
    public final String h;
    public final String i;

    public static final class a {
        public String a;
        public String d;
        public final List<String> f;
        public List<String> g;
        public String h;
        public String b = "";
        public String c = "";
        public int e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add("");
        }

        public final a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.g == null) {
                this.g = new ArrayList();
            }
            this.g.add(tf1.b(str, HttpUrl.QUERY_COMPONENT_ENCODE_SET, true, false, true, true));
            this.g.add(str2 != null ? tf1.b(str2, HttpUrl.QUERY_COMPONENT_ENCODE_SET, true, false, true, true) : null);
            return this;
        }

        public final tf1 b() {
            if (this.a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.d != null) {
                return new tf1(this);
            }
            throw new IllegalStateException("host == null");
        }

        public final a c(String str) {
            this.g = (ArrayList) (str != null ? tf1.s(tf1.b(str, HttpUrl.QUERY_ENCODE_SET, true, false, true, true)) : null);
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final tf1.a d(defpackage.tf1 r22, java.lang.String r23) {
            /*
                Method dump skipped, instruction units count: 967
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tf1.a.d(tf1, java.lang.String):tf1$a");
        }

        public final a e() {
            this.c = tf1.b("", HttpUrl.USERNAME_ENCODE_SET, false, false, false, true);
            return this;
        }

        public final a f() {
            this.b = tf1.b("", HttpUrl.USERNAME_ENCODE_SET, false, false, false, true);
            return this;
        }

        /* JADX WARN: Type inference failed for: r1v14, types: [java.util.ArrayList, java.util.List, java.util.List<java.lang.String>] */
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.b.isEmpty() || !this.c.isEmpty()) {
                sb.append(this.b);
                if (!this.c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.c);
                }
                sb.append('@');
            }
            String str2 = this.d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.d);
                    sb.append(']');
                } else {
                    sb.append(this.d);
                }
            }
            int iD = this.e;
            if (iD != -1 || this.a != null) {
                if (iD == -1) {
                    iD = tf1.d(this.a);
                }
                String str3 = this.a;
                if (str3 == null || iD != tf1.d(str3)) {
                    sb.append(':');
                    sb.append(iD);
                }
            }
            ?? r1 = this.f;
            int size = r1.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append((String) r1.get(i));
            }
            if (this.g != null) {
                sb.append('?');
                tf1.k(sb, this.g);
            }
            if (this.h != null) {
                sb.append('#');
                sb.append(this.h);
            }
            return sb.toString();
        }
    }

    public tf1(a aVar) {
        this.a = aVar.a;
        this.b = o(aVar.b);
        this.c = o(aVar.c);
        this.d = aVar.d;
        int i = aVar.e;
        this.e = i == -1 ? d(aVar.a) : i;
        this.f = q(aVar.f, false);
        List<String> list = aVar.g;
        this.g = list != null ? q(list, true) : null;
        String str = aVar.h;
        this.h = str != null ? p(str, 0, str.length(), false) : null;
        this.i = aVar.toString();
    }

    public static String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && (!z || (z2 && !r(str, iCharCount, i2)))) || (iCodePointAt == 43 && z3)))) {
                fs fsVar = new fs();
                fsVar.v0(str, i, iCharCount);
                fs fsVar2 = null;
                while (iCharCount < i2) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z3) {
                            String str3 = z ? "+" : "%2B";
                            fsVar.v0(str3, 0, str3.length());
                        } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && z4) || str2.indexOf(iCodePointAt2) != -1 || (iCodePointAt2 == 37 && (!z || (z2 && !r(str, iCharCount, i2)))))) {
                            if (fsVar2 == null) {
                                fsVar2 = new fs();
                            }
                            fsVar2.w0(iCodePointAt2);
                            while (!fsVar2.q()) {
                                int i3 = fsVar2.readByte() & ExifInterface.MARKER;
                                fsVar.o0(37);
                                char[] cArr = j;
                                fsVar.o0(cArr[(i3 >> 4) & 15]);
                                fsVar.o0(cArr[i3 & 15]);
                            }
                        } else {
                            fsVar.w0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return fsVar.e0();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i, i2);
    }

    public static String b(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4);
    }

    public static String c(String str, boolean z) {
        return a(str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", z, false, true, true);
    }

    public static int d(String str) {
        if (str.equals(ProxyConfig.MATCH_HTTP)) {
            return 80;
        }
        if (str.equals("https")) {
            return PsExtractor.SYSTEM_HEADER_START_CODE;
        }
        return -1;
    }

    public static tf1 j(String str) {
        a aVar = new a();
        aVar.d(null, str);
        return aVar.b();
    }

    public static void k(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static tf1 n(String str) {
        try {
            return j(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static String o(String str) {
        return p(str, 0, str.length(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String p(java.lang.String r8, int r9, int r10, boolean r11) {
        /*
            r0 = r9
        L1:
            if (r0 >= r10) goto L60
            char r1 = r8.charAt(r0)
            r2 = 43
            r3 = 37
            if (r1 == r3) goto L15
            if (r1 != r2) goto L12
            if (r11 == 0) goto L12
            goto L15
        L12:
            int r0 = r0 + 1
            goto L1
        L15:
            fs r1 = new fs
            r1.<init>()
            r1.v0(r8, r9, r0)
        L1d:
            if (r0 >= r10) goto L5b
            int r9 = r8.codePointAt(r0)
            if (r9 != r3) goto L48
            int r4 = r0 + 2
            if (r4 >= r10) goto L48
            int r5 = r0 + 1
            char r5 = r8.charAt(r5)
            int r5 = defpackage.ps3.h(r5)
            char r6 = r8.charAt(r4)
            int r6 = defpackage.ps3.h(r6)
            r7 = -1
            if (r5 == r7) goto L52
            if (r6 == r7) goto L52
            int r0 = r5 << 4
            int r0 = r0 + r6
            r1.o0(r0)
            r0 = r4
            goto L55
        L48:
            if (r9 != r2) goto L52
            if (r11 == 0) goto L52
            r4 = 32
            r1.o0(r4)
            goto L55
        L52:
            r1.w0(r9)
        L55:
            int r9 = java.lang.Character.charCount(r9)
            int r0 = r0 + r9
            goto L1d
        L5b:
            java.lang.String r8 = r1.e0()
            return r8
        L60:
            java.lang.String r8 = r8.substring(r9, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf1.p(java.lang.String, int, int, boolean):java.lang.String");
    }

    public static boolean r(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && ps3.h(str.charAt(i + 1)) != -1 && ps3.h(str.charAt(i3)) != -1;
    }

    public static List<String> s(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public final String e() {
        if (this.c.isEmpty()) {
            return "";
        }
        return this.i.substring(this.i.indexOf(58, this.a.length() + 3) + 1, this.i.indexOf(64));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof tf1) && ((tf1) obj).i.equals(this.i);
    }

    public final String f() {
        int iIndexOf = this.i.indexOf(47, this.a.length() + 3);
        String str = this.i;
        return this.i.substring(iIndexOf, ps3.k(str, iIndexOf, str.length(), "?#"));
    }

    public final List<String> g() {
        int iIndexOf = this.i.indexOf(47, this.a.length() + 3);
        String str = this.i;
        int iK = ps3.k(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iK) {
            int i = iIndexOf + 1;
            int iJ = ps3.j(this.i, i, iK, '/');
            arrayList.add(this.i.substring(i, iJ));
            iIndexOf = iJ;
        }
        return arrayList;
    }

    public final String h() {
        if (this.g == null) {
            return null;
        }
        int iIndexOf = this.i.indexOf(63) + 1;
        String str = this.i;
        return this.i.substring(iIndexOf, ps3.j(str, iIndexOf, str.length(), '#'));
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String i() {
        if (this.b.isEmpty()) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return this.i.substring(length, ps3.k(str, length, str.length(), ":@"));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final a l() {
        a aVar = new a();
        aVar.a = this.a;
        aVar.b = i();
        aVar.c = e();
        aVar.d = this.d;
        aVar.e = this.e != d(this.a) ? this.e : -1;
        aVar.f.clear();
        aVar.f.addAll(g());
        aVar.c(h());
        aVar.h = this.h == null ? null : this.i.substring(this.i.indexOf(35) + 1);
        return aVar;
    }

    public final a m(String str) {
        try {
            a aVar = new a();
            aVar.d(this, str);
            return aVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final List<String> q(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? p(str, 0, str.length(), z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    public final URI t() {
        a aVarL = l();
        int size = aVarL.f.size();
        for (int i = 0; i < size; i++) {
            aVarL.f.set(i, b((String) aVarL.f.get(i), "[]", true, true, false, true));
        }
        List<String> list = aVarL.g;
        if (list != null) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str = aVarL.g.get(i2);
                if (str != null) {
                    aVarL.g.set(i2, b(str, "\\^`{|}", true, true, true, true));
                }
            }
        }
        String str2 = aVarL.h;
        if (str2 != null) {
            aVarL.h = b(str2, " \"#<>\\^`{|}", true, true, false, false);
        }
        String string = aVarL.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final String toString() {
        return this.i;
    }

    public final URL u() {
        try {
            return new URL(this.i);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
}
