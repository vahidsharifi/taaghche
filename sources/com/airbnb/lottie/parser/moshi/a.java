package com.airbnb.lottie.parser.moshi;

import defpackage.p12;
import defpackage.rc2;
import defpackage.v1;
import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Closeable {
    public static final String[] e = new String[128];
    public int a;
    public int[] b = new int[32];
    public String[] c = new String[32];
    public int[] d = new int[32];

    /* JADX INFO: renamed from: com.airbnb.lottie.parser.moshi.a$a, reason: collision with other inner class name */
    public static final class C0060a {
        public final String[] a;
        public final rc2 b;

        public C0060a(String[] strArr, rc2 rc2Var) {
            this.a = strArr;
            this.b = rc2Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[Catch: IOException -> 0x006d, TryCatch #0 {IOException -> 0x006d, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0046, B:19:0x003a, B:20:0x003d, B:23:0x004b, B:24:0x004e, B:25:0x005d), top: B:31:0x0000 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static com.airbnb.lottie.parser.moshi.a.C0060a a(java.lang.String... r12) {
            /*
                int r0 = r12.length     // Catch: java.io.IOException -> L6d
                kt[] r0 = new defpackage.kt[r0]     // Catch: java.io.IOException -> L6d
                fs r1 = new fs     // Catch: java.io.IOException -> L6d
                r1.<init>()     // Catch: java.io.IOException -> L6d
                r2 = 0
                r3 = 0
            La:
                int r4 = r12.length     // Catch: java.io.IOException -> L6d
                if (r3 >= r4) goto L5d
                r4 = r12[r3]     // Catch: java.io.IOException -> L6d
                java.lang.String[] r5 = com.airbnb.lottie.parser.moshi.a.e     // Catch: java.io.IOException -> L6d
                r6 = 34
                r1.o0(r6)     // Catch: java.io.IOException -> L6d
                int r7 = r4.length()     // Catch: java.io.IOException -> L6d
                r8 = 0
                r9 = 0
            L1c:
                if (r8 >= r7) goto L49
                char r10 = r4.charAt(r8)     // Catch: java.io.IOException -> L6d
                r11 = 128(0x80, float:1.8E-43)
                if (r10 >= r11) goto L2b
                r10 = r5[r10]     // Catch: java.io.IOException -> L6d
                if (r10 != 0) goto L38
                goto L46
            L2b:
                r11 = 8232(0x2028, float:1.1535E-41)
                if (r10 != r11) goto L32
                java.lang.String r10 = "\\u2028"
                goto L38
            L32:
                r11 = 8233(0x2029, float:1.1537E-41)
                if (r10 != r11) goto L46
                java.lang.String r10 = "\\u2029"
            L38:
                if (r9 >= r8) goto L3d
                r1.v0(r4, r9, r8)     // Catch: java.io.IOException -> L6d
            L3d:
                int r9 = r10.length()     // Catch: java.io.IOException -> L6d
                r1.v0(r10, r2, r9)     // Catch: java.io.IOException -> L6d
                int r9 = r8 + 1
            L46:
                int r8 = r8 + 1
                goto L1c
            L49:
                if (r9 >= r7) goto L4e
                r1.v0(r4, r9, r7)     // Catch: java.io.IOException -> L6d
            L4e:
                r1.o0(r6)     // Catch: java.io.IOException -> L6d
                r1.readByte()     // Catch: java.io.IOException -> L6d
                kt r4 = r1.Z()     // Catch: java.io.IOException -> L6d
                r0[r3] = r4     // Catch: java.io.IOException -> L6d
                int r3 = r3 + 1
                goto La
            L5d:
                com.airbnb.lottie.parser.moshi.a$a r1 = new com.airbnb.lottie.parser.moshi.a$a     // Catch: java.io.IOException -> L6d
                java.lang.Object r12 = r12.clone()     // Catch: java.io.IOException -> L6d
                java.lang.String[] r12 = (java.lang.String[]) r12     // Catch: java.io.IOException -> L6d
                rc2 r0 = defpackage.rc2.b(r0)     // Catch: java.io.IOException -> L6d
                r1.<init>(r12, r0)     // Catch: java.io.IOException -> L6d
                return r1
            L6d:
                r12 = move-exception
                java.lang.AssertionError r0 = new java.lang.AssertionError
                r0.<init>(r12)
                goto L75
            L74:
                throw r0
            L75:
                goto L74
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.a.C0060a.a(java.lang.String[]):com.airbnb.lottie.parser.moshi.a$a");
        }
    }

    static {
        for (int i = 0; i <= 31; i++) {
            e[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract boolean E();

    public abstract double I();

    public abstract int N();

    public abstract String R();

    public abstract String V();

    public abstract int X();

    public final void Z(int i) {
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                StringBuilder sbA = p12.a("Nesting too deep at ");
                sbA.append(getPath());
                throw new JsonDataException(sbA.toString());
            }
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.c;
            this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.b;
        int i3 = this.a;
        this.a = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract void a();

    public abstract int a0(C0060a c0060a);

    public abstract void b();

    public abstract void b0();

    public abstract void c0();

    public final JsonEncodingException d0(String str) throws JsonEncodingException {
        StringBuilder sbE = v1.e(str, " at path ");
        sbE.append(getPath());
        throw new JsonEncodingException(sbE.toString());
    }

    public abstract void g();

    public final String getPath() {
        int i = this.a;
        int[] iArr = this.b;
        String[] strArr = this.c;
        int[] iArr2 = this.d;
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(iArr2[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    public abstract void x();

    public abstract boolean y();
}
