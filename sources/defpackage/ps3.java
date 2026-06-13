package defpackage;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.C;
import defpackage.qb2;
import defpackage.z81;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class ps3 {
    public static final byte[] a;
    public static final String[] b = new String[0];
    public static final px2 c;
    public static final kt d;
    public static final kt e;
    public static final kt f;
    public static final kt g;
    public static final kt h;
    public static final Charset i;
    public static final Charset j;
    public static final Charset k;
    public static final Charset l;
    public static final Charset m;
    public static final TimeZone n;
    public static final Comparator<String> o;
    public static final Method p;
    public static final Pattern q;

    public class a implements Comparator<String> {
        @Override // java.util.Comparator
        public final int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    }

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        fs fsVar = new fs();
        fsVar.m0(bArr);
        Method declaredMethod = null;
        c = new px2(null, 0, fsVar);
        dw2.c(null, bArr);
        d = kt.c("efbbbf");
        e = kt.c("feff");
        f = kt.c("fffe");
        g = kt.c("0000ffff");
        h = kt.c("ffff0000");
        i = Charset.forName("UTF-8");
        Charset.forName(C.ISO88591_NAME);
        j = Charset.forName("UTF-16BE");
        k = Charset.forName(C.UTF16LE_NAME);
        l = Charset.forName("UTF-32BE");
        m = Charset.forName("UTF-32LE");
        n = TimeZone.getTimeZone("GMT");
        o = new a();
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        p = declaredMethod;
        q = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static AssertionError a(String str, Exception exc) {
        AssertionError assertionError = new AssertionError(str);
        try {
            assertionError.initCause(exc);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    public static Charset b(js jsVar, Charset charset) {
        if (jsVar.W(d)) {
            jsVar.skip(r0.a.length);
            return i;
        }
        if (jsVar.W(e)) {
            jsVar.skip(r0.a.length);
            return j;
        }
        if (jsVar.W(f)) {
            jsVar.skip(r0.a.length);
            return k;
        }
        if (jsVar.W(g)) {
            jsVar.skip(r0.a.length);
            return l;
        }
        if (!jsVar.W(h)) {
            return charset;
        }
        jsVar.skip(r0.a.length);
        return m;
    }

    public static String c(String str) {
        int i2 = -1;
        boolean z = true;
        int i3 = 0;
        if (!str.contains(":")) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                int i4 = 0;
                while (true) {
                    if (i4 >= lowerCase.length()) {
                        z = false;
                        break;
                    }
                    char cCharAt = lowerCase.charAt(i4);
                    if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                        break;
                    }
                    i4++;
                }
                if (z) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressI = (str.startsWith("[") && str.endsWith("]")) ? i(str, 1, str.length() - 1) : i(str, 0, str.length());
        if (inetAddressI == null) {
            return null;
        }
        byte[] address = inetAddressI.getAddress();
        if (address.length != 16) {
            throw new AssertionError(ze.d("Invalid IPv6 address: '", str, "'"));
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < address.length) {
            int i7 = i5;
            while (i7 < 16 && address[i7] == 0 && address[i7 + 1] == 0) {
                i7 += 2;
            }
            int i8 = i7 - i5;
            if (i8 > i6 && i8 >= 4) {
                i2 = i5;
                i6 = i8;
            }
            i5 = i7 + 2;
        }
        fs fsVar = new fs();
        while (i3 < address.length) {
            if (i3 == i2) {
                fsVar.o0(58);
                i3 += i6;
                if (i3 == 16) {
                    fsVar.o0(58);
                }
            } else {
                if (i3 > 0) {
                    fsVar.o0(58);
                }
                fsVar.H(((address[i3] & ExifInterface.MARKER) << 8) | (address[i3 + 1] & ExifInterface.MARKER));
                i3 += 2;
            }
        }
        return fsVar.e0();
    }

    public static int d(long j2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (j2 < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        long millis = timeUnit.toMillis(j2);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout too large.");
        }
        if (millis != 0 || j2 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout too small.");
    }

    public static void e(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static void g(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e2) {
                if (!t(e2)) {
                    throw e2;
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused) {
            }
        }
    }

    public static int h(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        char c3 = 'a';
        if (c2 < 'a' || c2 > 'f') {
            c3 = 'A';
            if (c2 < 'A' || c2 > 'F') {
                return -1;
            }
        }
        return (c2 - c3) + 10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d4, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087 A[LOOP:2: B:24:0x004c->B:49:0x0087, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0097 A[EDGE_INSN: B:95:0x0097->B:52:0x0097 BREAK  A[LOOP:2: B:24:0x004c->B:49:0x0087], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.net.InetAddress i(java.lang.String r16, int r17, int r18) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps3.i(java.lang.String, int, int):java.net.InetAddress");
    }

    public static int j(String str, int i2, int i3, char c2) {
        while (i2 < i3) {
            if (str.charAt(i2) == c2) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int k(String str, int i2, int i3, String str2) {
        while (i2 < i3) {
            if (str2.indexOf(str.charAt(i2)) != -1) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static boolean l(hd3 hd3Var) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            return v(hd3Var, 100);
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean m(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static String n(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static String o(tf1 tf1Var, boolean z) {
        String strA = tf1Var.d.contains(":") ? h0.a(p12.a("["), tf1Var.d, "]") : tf1Var.d;
        if (!z && tf1Var.e == tf1.d(tf1Var.a)) {
            return strA;
        }
        StringBuilder sbE = v1.e(strA, ":");
        sbE.append(tf1Var.e);
        return sbE.toString();
    }

    public static <T> List<T> p(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <T> List<T> q(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static int r(String str) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                return i2;
            }
        }
        return -1;
    }

    public static String[] s(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i2]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i2++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean t(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static boolean u(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean v(hd3 hd3Var, int i2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jNanoTime = System.nanoTime();
        long jC = hd3Var.timeout().e() ? hd3Var.timeout().c() - jNanoTime : Long.MAX_VALUE;
        hd3Var.timeout().d(Math.min(jC, timeUnit.toNanos(i2)) + jNanoTime);
        try {
            fs fsVar = new fs();
            while (hd3Var.f(fsVar, 8192L) != -1) {
                fsVar.b();
            }
            if (jC == Long.MAX_VALUE) {
                hd3Var.timeout().a();
            } else {
                hd3Var.timeout().d(jNanoTime + jC);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                hd3Var.timeout().a();
            } else {
                hd3Var.timeout().d(jNanoTime + jC);
            }
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                hd3Var.timeout().a();
            } else {
                hd3Var.timeout().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static int w(String str, int i2, int i3) {
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int x(String str, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            char cCharAt = str.charAt(i4);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i4 + 1;
            }
        }
        return i2;
    }

    public static z81 y(List<v81> list) {
        z81.a aVar = new z81.a();
        for (v81 v81Var : list) {
            qb2.a aVar2 = oj1.a;
            String strO0 = v81Var.a.o0();
            String strO02 = v81Var.b.o0();
            aVar2.getClass();
            aVar.b(strO0, strO02);
        }
        return new z81(aVar);
    }

    public static String z(String str, int i2, int i3) {
        int iW = w(str, i2, i3);
        return str.substring(iW, x(str, iW, i3));
    }
}
