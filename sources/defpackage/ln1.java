package defpackage;

import com.google.gson.stream.MalformedJsonException;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ln1 implements Closeable {
    public static final char[] p = ")]}'\n".toCharArray();
    public final Reader a;
    public long i;
    public int j;
    public String k;
    public int[] l;
    public String[] n;
    public int[] o;
    public boolean b = false;
    public final char[] c = new char[1024];
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int m = 1;

    public class a extends tj1 {
        public final void l(ln1 ln1Var) throws IOException {
            if (ln1Var instanceof on1) {
                on1 on1Var = (on1) ln1Var;
                on1Var.p0(5);
                Map.Entry entry = (Map.Entry) ((Iterator) on1Var.q0()).next();
                on1Var.s0(entry.getValue());
                on1Var.s0(new kn1((String) entry.getKey()));
                return;
            }
            int iX = ln1Var.h;
            if (iX == 0) {
                iX = ln1Var.x();
            }
            if (iX == 13) {
                ln1Var.h = 9;
                return;
            }
            if (iX == 12) {
                ln1Var.h = 8;
            } else {
                if (iX == 14) {
                    ln1Var.h = 10;
                    return;
                }
                StringBuilder sbA = p12.a("Expected a name but was ");
                sbA.append(b7.d(ln1Var.i0()));
                sbA.append(ln1Var.V());
                throw new IllegalStateException(sbA.toString());
            }
        }
    }

    static {
        tj1.a = new a();
    }

    public ln1(Reader reader) {
        int[] iArr = new int[32];
        this.l = iArr;
        iArr[0] = 6;
        this.n = new String[32];
        this.o = new int[32];
        this.a = reader;
    }

    public void E() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX != 2) {
            StringBuilder sbA = p12.a("Expected END_OBJECT but was ");
            sbA.append(b7.d(i0()));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
        int i = this.m - 1;
        this.m = i;
        this.n[i] = null;
        int[] iArr = this.o;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }

    public final boolean I(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.c;
        int i4 = this.g;
        int i5 = this.d;
        this.g = i4 - i5;
        int i6 = this.e;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.e = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.e = 0;
        }
        this.d = 0;
        do {
            Reader reader = this.a;
            int i8 = this.e;
            int i9 = reader.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.e + i9;
            this.e = i2;
            if (this.f == 0 && (i3 = this.g) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.d++;
                this.g = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public boolean N() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        return (iX == 2 || iX == 4) ? false : true;
    }

    public final boolean R(char c) throws MalformedJsonException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        g();
        return false;
    }

    public final String V() {
        return " at line " + (this.f + 1) + " column " + ((this.d - this.g) + 1) + " path " + getPath();
    }

    public boolean X() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 5) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iX != 6) {
            StringBuilder sbA = p12.a("Expected a boolean but was ");
            sbA.append(b7.d(i0()));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
        this.h = 0;
        int[] iArr2 = this.o;
        int i2 = this.m - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public double Z() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iX == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else if (iX == 8 || iX == 9) {
            this.k = f0(iX == 8 ? '\'' : '\"');
        } else if (iX == 10) {
            this.k = h0();
        } else if (iX != 11) {
            StringBuilder sbA = p12.a("Expected a double but was ");
            sbA.append(b7.d(i0()));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        if (!this.b && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d + V());
        }
        this.k = null;
        this.h = 0;
        int[] iArr2 = this.o;
        int i2 = this.m - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public void a() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 3) {
            j0(1);
            this.o[this.m - 1] = 0;
            this.h = 0;
        } else {
            StringBuilder sbA = p12.a("Expected BEGIN_ARRAY but was ");
            sbA.append(b7.d(i0()));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
    }

    public int a0() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 15) {
            long j = this.i;
            int i = (int) j;
            if (j != i) {
                StringBuilder sbA = p12.a("Expected an int but was ");
                sbA.append(this.i);
                sbA.append(V());
                throw new NumberFormatException(sbA.toString());
            }
            this.h = 0;
            int[] iArr = this.o;
            int i2 = this.m - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iX == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iX != 8 && iX != 9 && iX != 10) {
                StringBuilder sbA2 = p12.a("Expected an int but was ");
                sbA2.append(b7.d(i0()));
                sbA2.append(V());
                throw new IllegalStateException(sbA2.toString());
            }
            if (iX == 10) {
                this.k = h0();
            } else {
                this.k = f0(iX == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.k);
                this.h = 0;
                int[] iArr2 = this.o;
                int i4 = this.m - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        int i5 = (int) d;
        if (i5 != d) {
            StringBuilder sbA3 = p12.a("Expected an int but was ");
            sbA3.append(this.k);
            sbA3.append(V());
            throw new NumberFormatException(sbA3.toString());
        }
        this.k = null;
        this.h = 0;
        int[] iArr3 = this.o;
        int i6 = this.m - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public void b() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 1) {
            j0(3);
            this.h = 0;
        } else {
            StringBuilder sbA = p12.a("Expected BEGIN_OBJECT but was ");
            sbA.append(b7.d(i0()));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
    }

    public long b0() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iX == 16) {
            this.k = new String(this.c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iX != 8 && iX != 9 && iX != 10) {
                StringBuilder sbA = p12.a("Expected a long but was ");
                sbA.append(b7.d(i0()));
                sbA.append(V());
                throw new IllegalStateException(sbA.toString());
            }
            if (iX == 10) {
                this.k = h0();
            } else {
                this.k = f0(iX == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.k);
                this.h = 0;
                int[] iArr2 = this.o;
                int i2 = this.m - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        long j2 = (long) d;
        if (j2 != d) {
            StringBuilder sbA2 = p12.a("Expected a long but was ");
            sbA2.append(this.k);
            sbA2.append(V());
            throw new NumberFormatException(sbA2.toString());
        }
        this.k = null;
        this.h = 0;
        int[] iArr3 = this.o;
        int i3 = this.m - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String c0() throws IOException {
        String strF0;
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 14) {
            strF0 = h0();
        } else if (iX == 12) {
            strF0 = f0('\'');
        } else {
            if (iX != 13) {
                StringBuilder sbA = p12.a("Expected a name but was ");
                sbA.append(b7.d(i0()));
                sbA.append(V());
                throw new IllegalStateException(sbA.toString());
            }
            strF0 = f0('\"');
        }
        this.h = 0;
        this.n[this.m - 1] = strF0;
        return strF0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.h = 0;
        this.l[0] = 8;
        this.m = 1;
        this.a.close();
    }

    public final int d0(boolean z) throws IOException {
        char[] cArr = this.c;
        int i = this.d;
        int i2 = this.e;
        while (true) {
            boolean z2 = true;
            if (i == i2) {
                this.d = i;
                if (!I(1)) {
                    if (!z) {
                        return -1;
                    }
                    StringBuilder sbA = p12.a("End of input");
                    sbA.append(V());
                    throw new EOFException(sbA.toString());
                }
                i = this.d;
                i2 = this.e;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.f++;
                this.g = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.d = i3;
                    if (i3 == i2) {
                        this.d = i3 - 1;
                        boolean zI = I(2);
                        this.d++;
                        if (!zI) {
                            return c;
                        }
                    }
                    g();
                    int i4 = this.d;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.d = i4 + 1;
                        while (true) {
                            if (this.d + 2 > this.e && !I(2)) {
                                z2 = false;
                                break;
                            }
                            char[] cArr2 = this.c;
                            int i5 = this.d;
                            if (cArr2[i5] != '\n') {
                                for (int i6 = 0; i6 < 2; i6++) {
                                    if (this.c[this.d + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                }
                                break;
                            }
                            this.f++;
                            this.g = i5 + 1;
                            this.d++;
                        }
                        if (!z2) {
                            o0("Unterminated comment");
                            throw null;
                        }
                        i = this.d + 2;
                        i2 = this.e;
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.d = i4 + 1;
                        m0();
                        i = this.d;
                        i2 = this.e;
                    }
                } else {
                    if (c != '#') {
                        this.d = i3;
                        return c;
                    }
                    this.d = i3;
                    g();
                    m0();
                    i = this.d;
                    i2 = this.e;
                }
            }
            i = i3;
        }
    }

    public void e0() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX != 7) {
            StringBuilder sbA = p12.a("Expected null but was ");
            sbA.append(b7.d(i0()));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
        this.h = 0;
        int[] iArr = this.o;
        int i = this.m - 1;
        iArr[i] = iArr[i] + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r2 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        r2 = new java.lang.StringBuilder(java.lang.Math.max((r3 - r4) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        r2.append(r0, r4, r3 - r4);
        r10.d = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String f0(char r11) throws com.google.gson.stream.MalformedJsonException {
        /*
            r10 = this;
            char[] r0 = r10.c
            r1 = 0
            r2 = r1
        L4:
            int r3 = r10.d
            int r4 = r10.e
        L8:
            r5 = r4
            r4 = r3
        La:
            r6 = 16
            r7 = 1
            if (r3 >= r5) goto L5d
            int r8 = r3 + 1
            char r3 = r0[r3]
            if (r3 != r11) goto L29
            r10.d = r8
            int r8 = r8 - r4
            int r8 = r8 - r7
            if (r2 != 0) goto L21
            java.lang.String r11 = new java.lang.String
            r11.<init>(r0, r4, r8)
            return r11
        L21:
            r2.append(r0, r4, r8)
            java.lang.String r11 = r2.toString()
            return r11
        L29:
            r9 = 92
            if (r3 != r9) goto L50
            r10.d = r8
            int r8 = r8 - r4
            int r8 = r8 - r7
            if (r2 != 0) goto L41
            int r2 = r8 + 1
            int r2 = r2 * 2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = java.lang.Math.max(r2, r6)
            r3.<init>(r2)
            r2 = r3
        L41:
            r2.append(r0, r4, r8)
            char r3 = r10.k0()
            r2.append(r3)
            int r3 = r10.d
            int r4 = r10.e
            goto L8
        L50:
            r6 = 10
            if (r3 != r6) goto L5b
            int r3 = r10.f
            int r3 = r3 + r7
            r10.f = r3
            r10.g = r8
        L5b:
            r3 = r8
            goto La
        L5d:
            if (r2 != 0) goto L6d
            int r2 = r3 - r4
            int r2 = r2 * 2
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r2 = java.lang.Math.max(r2, r6)
            r5.<init>(r2)
            r2 = r5
        L6d:
            int r5 = r3 - r4
            r2.append(r0, r4, r5)
            r10.d = r3
            boolean r3 = r10.I(r7)
            if (r3 == 0) goto L7b
            goto L4
        L7b:
            java.lang.String r11 = "Unterminated string"
            r10.o0(r11)
            goto L82
        L81:
            throw r1
        L82:
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln1.f0(char):java.lang.String");
    }

    public final void g() throws MalformedJsonException {
        if (this.b) {
            return;
        }
        o0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public String g0() throws IOException {
        String str;
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX == 10) {
            str = h0();
        } else if (iX == 8) {
            str = f0('\'');
        } else if (iX == 9) {
            str = f0('\"');
        } else if (iX == 11) {
            str = this.k;
            this.k = null;
        } else if (iX == 15) {
            str = Long.toString(this.i);
        } else {
            if (iX != 16) {
                StringBuilder sbA = p12.a("Expected a string but was ");
                sbA.append(b7.d(i0()));
                sbA.append(V());
                throw new IllegalStateException(sbA.toString());
            }
            str = new String(this.c, this.d, this.j);
            this.d += this.j;
        }
        this.h = 0;
        int[] iArr = this.o;
        int i = this.m - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.l[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.o[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String[] strArr = this.n;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        g();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String h0() throws com.google.gson.stream.MalformedJsonException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = 0
        L3:
            int r3 = r6.d
            int r4 = r3 + r2
            int r5 = r6.e
            if (r4 >= r5) goto L4e
            char[] r4 = r6.c
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.g()
            goto L5c
        L4e:
            char[] r3 = r6.c
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.I(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r0 = r2
            goto L7e
        L5e:
            if (r1 != 0) goto L6b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r1.<init>(r3)
        L6b:
            char[] r3 = r6.c
            int r4 = r6.d
            r1.append(r3, r4, r2)
            int r3 = r6.d
            int r3 = r3 + r2
            r6.d = r3
            r2 = 1
            boolean r2 = r6.I(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r1 != 0) goto L8a
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.c
            int r3 = r6.d
            r1.<init>(r2, r3, r0)
            goto L95
        L8a:
            char[] r2 = r6.c
            int r3 = r6.d
            r1.append(r2, r3, r0)
            java.lang.String r1 = r1.toString()
        L95:
            int r2 = r6.d
            int r2 = r2 + r0
            r6.d = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln1.h0():java.lang.String");
    }

    public int i0() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        switch (iX) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void j0(int i) {
        int i2 = this.m;
        int[] iArr = this.l;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.l = Arrays.copyOf(iArr, i3);
            this.o = Arrays.copyOf(this.o, i3);
            this.n = (String[]) Arrays.copyOf(this.n, i3);
        }
        int[] iArr2 = this.l;
        int i4 = this.m;
        this.m = i4 + 1;
        iArr2[i4] = i;
    }

    public final char k0() throws MalformedJsonException {
        int i;
        int i2;
        if (this.d == this.e && !I(1)) {
            o0("Unterminated escape sequence");
            throw null;
        }
        char[] cArr = this.c;
        int i3 = this.d;
        int i4 = i3 + 1;
        this.d = i4;
        char c = cArr[i3];
        if (c == '\n') {
            this.f++;
            this.g = i4;
        } else if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
            if (c == 'b') {
                return '\b';
            }
            if (c == 'f') {
                return '\f';
            }
            if (c == 'n') {
                return '\n';
            }
            if (c == 'r') {
                return '\r';
            }
            if (c == 't') {
                return '\t';
            }
            if (c != 'u') {
                o0("Invalid escape sequence");
                throw null;
            }
            if (i4 + 4 > this.e && !I(4)) {
                o0("Unterminated escape sequence");
                throw null;
            }
            char c2 = 0;
            int i5 = this.d;
            int i6 = i5 + 4;
            while (i5 < i6) {
                char c3 = this.c[i5];
                char c4 = (char) (c2 << 4);
                if (c3 < '0' || c3 > '9') {
                    if (c3 >= 'a' && c3 <= 'f') {
                        i = c3 - 'a';
                    } else {
                        if (c3 < 'A' || c3 > 'F') {
                            StringBuilder sbA = p12.a("\\u");
                            sbA.append(new String(this.c, this.d, 4));
                            throw new NumberFormatException(sbA.toString());
                        }
                        i = c3 - 'A';
                    }
                    i2 = i + 10;
                } else {
                    i2 = c3 - '0';
                }
                c2 = (char) (i2 + c4);
                i5++;
            }
            this.d += 4;
            return c2;
        }
        return c;
    }

    public final void l0(char c) throws MalformedJsonException {
        char[] cArr = this.c;
        do {
            int i = this.d;
            int i2 = this.e;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.d = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.d = i3;
                    k0();
                    i = this.d;
                    i2 = this.e;
                } else {
                    if (c2 == '\n') {
                        this.f++;
                        this.g = i3;
                    }
                    i = i3;
                }
            }
            this.d = i;
        } while (I(1));
        o0("Unterminated string");
        throw null;
    }

    public final void m0() {
        char c;
        do {
            if (this.d >= this.e && !I(1)) {
                return;
            }
            char[] cArr = this.c;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            c = cArr[i];
            if (c == '\n') {
                this.f++;
                this.g = i2;
                return;
            }
        } while (c != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a1, code lost:
    
        g();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x009b. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln1.n0():void");
    }

    public final IOException o0(String str) throws MalformedJsonException {
        StringBuilder sbA = p12.a(str);
        sbA.append(V());
        throw new MalformedJsonException(sbA.toString());
    }

    public String toString() {
        return getClass().getSimpleName() + V();
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0205, code lost:
    
        if (R(r6) != false) goto L113;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0174 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0266 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int x() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 795
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln1.x():int");
    }

    public void y() throws IOException {
        int iX = this.h;
        if (iX == 0) {
            iX = x();
        }
        if (iX != 4) {
            StringBuilder sbA = p12.a("Expected END_ARRAY but was ");
            sbA.append(b7.d(i0()));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
        int i = this.m - 1;
        this.m = i;
        int[] iArr = this.o;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }
}
