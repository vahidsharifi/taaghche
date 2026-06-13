package com.google.android.gms.common.server.response;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.Base64Utils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.yandex.metrica.impl.ob.C0289c0;
import defpackage.v1;
import defpackage.v6;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public class FastParser<T extends FastJsonResponse> {
    public static final char[] g = {'u', 'l', 'l'};
    public static final char[] h = {'r', 'u', 'e'};
    public static final char[] i = {'r', 'u', 'e', '\"'};
    public static final char[] j = {'a', 'l', 's', 'e'};
    public static final char[] k = {'a', 'l', 's', 'e', '\"'};
    public static final char[] l = {'\n'};
    public static final i<Integer> m = new a();
    public static final i<Long> n = new b();
    public static final i<Float> o = new c();
    public static final i<Double> p = new d();
    public static final i<Boolean> q = new e();
    public static final i<String> r = new f();
    public static final i<BigInteger> s = new g();
    public static final i<BigDecimal> t = new h();
    public final char[] a = new char[1];
    public final char[] b = new char[32];
    public final char[] c = new char[1024];
    public final StringBuilder d = new StringBuilder(32);
    public final StringBuilder e = new StringBuilder(1024);
    public final Stack<Integer> f = new Stack<>();

    @ShowFirstParty
    @KeepForSdk
    public static class ParseException extends Exception {
        public ParseException(@NonNull String str) {
            super(str);
        }

        public ParseException(@NonNull String str, @NonNull Throwable th) {
            super("Error instantiating inner object", th);
        }

        public ParseException(@NonNull Throwable th) {
            super(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        throw new com.google.android.gms.common.server.response.FastParser.ParseException("Unexpected control character while reading string");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String a(java.io.BufferedReader r8, char[] r9, java.lang.StringBuilder r10, @androidx.annotation.Nullable char[] r11) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r0 = 0
            r10.setLength(r0)
            int r1 = r9.length
            r8.mark(r1)
            r1 = 0
            r2 = 0
        La:
            int r3 = r8.read(r9)
            r4 = -1
            if (r3 == r4) goto L68
            r4 = 0
        L12:
            if (r4 >= r3) goto L60
            char r5 = r9[r4]
            boolean r6 = java.lang.Character.isISOControl(r5)
            if (r6 == 0) goto L31
            if (r11 == 0) goto L29
            r6 = 0
        L1f:
            if (r6 > 0) goto L29
            char r7 = r11[r6]
            if (r7 != r5) goto L26
            goto L31
        L26:
            int r6 = r6 + 1
            goto L1f
        L29:
            com.google.android.gms.common.server.response.FastParser$ParseException r8 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r9 = "Unexpected control character while reading string"
            r8.<init>(r9)
            throw r8
        L31:
            r6 = 34
            r7 = 1
            if (r5 != r6) goto L53
            if (r2 != 0) goto L5c
            r10.append(r9, r0, r4)
            r8.reset()
            int r4 = r4 + r7
            long r2 = (long) r4
            r8.skip(r2)
            if (r1 == 0) goto L4e
            java.lang.String r8 = r10.toString()
            java.lang.String r8 = com.google.android.gms.common.util.JsonUtils.unescapeString(r8)
            return r8
        L4e:
            java.lang.String r8 = r10.toString()
            return r8
        L53:
            r6 = 92
            if (r5 != r6) goto L5c
            r1 = r2 ^ 1
            r2 = r1
            r1 = 1
            goto L5d
        L5c:
            r2 = 0
        L5d:
            int r4 = r4 + 1
            goto L12
        L60:
            r10.append(r9, r0, r3)
            int r3 = r9.length
            r8.mark(r3)
            goto La
        L68:
            com.google.android.gms.common.server.response.FastParser$ParseException r8 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r9 = "Unexpected EOF while parsing string"
            r8.<init>(r9)
            goto L71
        L70:
            throw r8
        L71:
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.a(java.io.BufferedReader, char[], java.lang.StringBuilder, char[]):java.lang.String");
    }

    public final char b(BufferedReader bufferedReader) {
        if (bufferedReader.read(this.a) == -1) {
            return (char) 0;
        }
        while (Character.isWhitespace(this.a[0])) {
            if (bufferedReader.read(this.a) == -1) {
                return (char) 0;
            }
        }
        return this.a[0];
    }

    public final double c(BufferedReader bufferedReader) throws ParseException, IOException {
        int iF = f(bufferedReader, this.c);
        return iF == 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : Double.parseDouble(new String(this.c, 0, iF));
    }

    public final float d(BufferedReader bufferedReader) throws ParseException, IOException {
        int iF = f(bufferedReader, this.c);
        if (iF == 0) {
            return 0.0f;
        }
        return Float.parseFloat(new String(this.c, 0, iF));
    }

    public final int e(BufferedReader bufferedReader) throws ParseException, IOException {
        int i2;
        int i3;
        int iF = f(bufferedReader, this.c);
        if (iF == 0) {
            return 0;
        }
        char[] cArr = this.c;
        if (iF <= 0) {
            throw new ParseException("No number to parse");
        }
        char c = cArr[0];
        int i4 = c == '-' ? Integer.MIN_VALUE : -2147483647;
        int i5 = c == '-' ? 1 : 0;
        if (i5 < iF) {
            i2 = i5 + 1;
            int iDigit = Character.digit(cArr[i5], 10);
            if (iDigit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            i3 = -iDigit;
        } else {
            i2 = i5;
            i3 = 0;
        }
        while (i2 < iF) {
            int i6 = i2 + 1;
            int iDigit2 = Character.digit(cArr[i2], 10);
            if (iDigit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (i3 < -214748364) {
                throw new ParseException("Number too large");
            }
            int i7 = i3 * 10;
            if (i7 < i4 + iDigit2) {
                throw new ParseException("Number too large");
            }
            i3 = i7 - iDigit2;
            i2 = i6;
        }
        if (i5 == 0) {
            return -i3;
        }
        if (i2 > 1) {
            return i3;
        }
        throw new ParseException("No digits to parse");
    }

    public final int f(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i2;
        char cB = b(bufferedReader);
        if (cB == 0) {
            throw new ParseException("Unexpected EOF");
        }
        if (cB == ',') {
            throw new ParseException("Missing value");
        }
        if (cB == 'n') {
            p(bufferedReader, g);
            return 0;
        }
        bufferedReader.mark(1024);
        if (cB == '\"') {
            i2 = 0;
            boolean z = false;
            while (i2 < 1024 && bufferedReader.read(cArr, i2, 1) != -1) {
                char c = cArr[i2];
                if (Character.isISOControl(c)) {
                    throw new ParseException("Unexpected control character while reading string");
                }
                if (c != '\"') {
                    z = c == '\\' ? !z : false;
                    i2++;
                } else if (!z) {
                    bufferedReader.reset();
                    bufferedReader.skip(i2 + 1);
                    return i2;
                }
                i2++;
            }
        } else {
            cArr[0] = cB;
            i2 = 1;
            while (i2 < 1024 && bufferedReader.read(cArr, i2, 1) != -1) {
                char c2 = cArr[i2];
                if (c2 == '}' || c2 == ',' || Character.isWhitespace(c2) || cArr[i2] == ']') {
                    bufferedReader.reset();
                    bufferedReader.skip(i2 - 1);
                    cArr[i2] = 0;
                    return i2;
                }
                i2++;
            }
        }
        if (i2 == 1024) {
            throw new ParseException("Absurdly long value");
        }
        throw new ParseException("Unexpected EOF");
    }

    public final long g(BufferedReader bufferedReader) throws ParseException, IOException {
        long j2;
        int i2;
        int iF = f(bufferedReader, this.c);
        if (iF == 0) {
            return 0L;
        }
        char[] cArr = this.c;
        if (iF <= 0) {
            throw new ParseException("No number to parse");
        }
        char c = cArr[0];
        long j3 = c == '-' ? Long.MIN_VALUE : C.TIME_UNSET;
        int i3 = c == '-' ? 1 : 0;
        if (i3 < iF) {
            i2 = i3 + 1;
            int iDigit = Character.digit(cArr[i3], 10);
            if (iDigit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            j2 = -iDigit;
        } else {
            j2 = 0;
            i2 = i3;
        }
        while (i2 < iF) {
            int i4 = i2 + 1;
            int iDigit2 = Character.digit(cArr[i2], 10);
            if (iDigit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (j2 < -922337203685477580L) {
                throw new ParseException("Number too large");
            }
            long j4 = j2 * 10;
            long j5 = iDigit2;
            if (j4 < j3 + j5) {
                throw new ParseException("Number too large");
            }
            j2 = j4 - j5;
            i2 = i4;
        }
        if (i3 == 0) {
            return -j2;
        }
        if (i2 > 1) {
            return j2;
        }
        throw new ParseException("No digits to parse");
    }

    @Nullable
    public final String h(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, @Nullable char[] cArr2) throws ParseException, IOException {
        char cB = b(bufferedReader);
        if (cB == '\"') {
            return a(bufferedReader, cArr, sb, cArr2);
        }
        if (cB != 'n') {
            throw new ParseException("Expected string");
        }
        p(bufferedReader, g);
        return null;
    }

    @Nullable
    public final String i(BufferedReader bufferedReader) throws ParseException, IOException {
        this.f.push(2);
        char cB = b(bufferedReader);
        if (cB == '\"') {
            this.f.push(3);
            String strA = a(bufferedReader, this.b, this.d, null);
            o(3);
            if (b(bufferedReader) == ':') {
                return strA;
            }
            throw new ParseException("Expected key/value separator");
        }
        if (cB == ']') {
            o(2);
            o(1);
            o(5);
            return null;
        }
        if (cB == '}') {
            o(2);
            return null;
        }
        StringBuilder sb = new StringBuilder(19);
        sb.append("Unexpected token: ");
        sb.append(cB);
        throw new ParseException(sb.toString());
    }

    @Nullable
    public final String j(BufferedReader bufferedReader) throws ParseException, IOException {
        bufferedReader.mark(1024);
        char cB = b(bufferedReader);
        int i2 = 1;
        if (cB == '\"') {
            if (bufferedReader.read(this.a) == -1) {
                throw new ParseException("Unexpected EOF while parsing string");
            }
            char c = this.a[0];
            boolean z = false;
            do {
                if (c == '\"') {
                    if (z) {
                        c = '\"';
                        z = true;
                    }
                }
                z = c == '\\' ? !z : false;
                if (bufferedReader.read(this.a) == -1) {
                    throw new ParseException("Unexpected EOF while parsing string");
                }
                c = this.a[0];
            } while (!Character.isISOControl(c));
            throw new ParseException("Unexpected control character while reading string");
        }
        if (cB == ',') {
            throw new ParseException("Missing value");
        }
        if (cB == '[') {
            this.f.push(5);
            bufferedReader.mark(32);
            if (b(bufferedReader) == ']') {
                o(5);
            } else {
                bufferedReader.reset();
                boolean z2 = false;
                loop1: while (true) {
                    boolean z3 = false;
                    while (i2 > 0) {
                        char cB2 = b(bufferedReader);
                        if (cB2 == 0) {
                            throw new ParseException("Unexpected EOF while parsing array");
                        }
                        if (Character.isISOControl(cB2)) {
                            throw new ParseException("Unexpected control character while reading array");
                        }
                        if (cB2 == '\"') {
                            if (!z3) {
                                z2 = !z2;
                            }
                            cB2 = '\"';
                        }
                        if (cB2 == '[') {
                            if (!z2) {
                                i2++;
                            }
                            cB2 = '[';
                        }
                        if (cB2 == ']' && !z2) {
                            i2--;
                        }
                        if (cB2 != '\\' || !z2) {
                            break;
                        }
                        z3 = !z3;
                    }
                    o(5);
                }
            }
        } else if (cB != '{') {
            bufferedReader.reset();
            f(bufferedReader, this.c);
        } else {
            this.f.push(1);
            bufferedReader.mark(32);
            char cB3 = b(bufferedReader);
            if (cB3 == '}') {
                o(1);
            } else {
                if (cB3 != '\"') {
                    StringBuilder sb = new StringBuilder(18);
                    sb.append("Unexpected token ");
                    sb.append(cB3);
                    throw new ParseException(sb.toString());
                }
                bufferedReader.reset();
                i(bufferedReader);
                while (j(bufferedReader) != null) {
                }
                o(1);
            }
        }
        char cB4 = b(bufferedReader);
        if (cB4 == ',') {
            o(2);
            return i(bufferedReader);
        }
        if (cB4 == '}') {
            o(2);
            return null;
        }
        StringBuilder sb2 = new StringBuilder(18);
        sb2.append("Unexpected token ");
        sb2.append(cB4);
        throw new ParseException(sb2.toString());
    }

    @Nullable
    public final BigDecimal k(BufferedReader bufferedReader) throws ParseException, IOException {
        int iF = f(bufferedReader, this.c);
        if (iF == 0) {
            return null;
        }
        return new BigDecimal(new String(this.c, 0, iF));
    }

    @Nullable
    public final BigInteger l(BufferedReader bufferedReader) throws ParseException, IOException {
        int iF = f(bufferedReader, this.c);
        if (iF == 0) {
            return null;
        }
        return new BigInteger(new String(this.c, 0, iF));
    }

    @Nullable
    public final <O> ArrayList<O> m(BufferedReader bufferedReader, i<O> iVar) throws ParseException, IOException {
        char cB = b(bufferedReader);
        if (cB == 'n') {
            p(bufferedReader, g);
            return null;
        }
        if (cB != '[') {
            throw new ParseException("Expected start of array");
        }
        this.f.push(5);
        ArrayList<O> arrayList = new ArrayList<>();
        while (true) {
            bufferedReader.mark(1024);
            char cB2 = b(bufferedReader);
            if (cB2 == 0) {
                throw new ParseException("Unexpected EOF");
            }
            if (cB2 != ',') {
                if (cB2 == ']') {
                    o(5);
                    return arrayList;
                }
                bufferedReader.reset();
                arrayList.add(iVar.a(this, bufferedReader));
            }
        }
    }

    @Nullable
    public final <T extends FastJsonResponse> ArrayList<T> n(BufferedReader bufferedReader, FastJsonResponse.Field<?, ?> field) throws ParseException, IOException {
        C0289c0.a aVar = (ArrayList<T>) new ArrayList();
        char cB = b(bufferedReader);
        if (cB == ']') {
            o(5);
            return aVar;
        }
        if (cB == 'n') {
            p(bufferedReader, g);
            o(5);
            return null;
        }
        if (cB != '{') {
            StringBuilder sb = new StringBuilder(19);
            sb.append("Unexpected token: ");
            sb.append(cB);
            throw new ParseException(sb.toString());
        }
        this.f.push(1);
        while (true) {
            try {
                FastJsonResponse fastJsonResponseZad = field.zad();
                if (!r(bufferedReader, fastJsonResponseZad)) {
                    return aVar;
                }
                aVar.add(fastJsonResponseZad);
                char cB2 = b(bufferedReader);
                if (cB2 != ',') {
                    if (cB2 == ']') {
                        o(5);
                        return aVar;
                    }
                    StringBuilder sb2 = new StringBuilder(19);
                    sb2.append("Unexpected token: ");
                    sb2.append(cB2);
                    throw new ParseException(sb2.toString());
                }
                if (b(bufferedReader) != '{') {
                    throw new ParseException("Expected start of next object in array");
                }
                this.f.push(1);
            } catch (IllegalAccessException e) {
                throw new ParseException("Error instantiating inner object", e);
            } catch (InstantiationException e2) {
                throw new ParseException("Error instantiating inner object", e2);
            }
        }
    }

    public final void o(int i2) throws ParseException {
        if (this.f.isEmpty()) {
            throw new ParseException(v6.a(46, "Expected state ", i2, " but had empty stack"));
        }
        int iIntValue = this.f.pop().intValue();
        if (iIntValue != i2) {
            throw new ParseException(defpackage.b.c(46, "Expected state ", i2, " but had ", iIntValue));
        }
    }

    public final void p(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i2 = 0;
        while (true) {
            int length = cArr.length;
            if (i2 >= length) {
                return;
            }
            int i3 = bufferedReader.read(this.b, 0, length - i2);
            if (i3 == -1) {
                throw new ParseException("Unexpected EOF");
            }
            for (int i4 = 0; i4 < i3; i4++) {
                if (cArr[i4 + i2] != this.b[i4]) {
                    throw new ParseException("Unexpected character");
                }
            }
            i2 += i3;
        }
    }

    @KeepForSdk
    public void parse(@NonNull InputStream inputStream, @NonNull T t2) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 1024);
        try {
            try {
                this.f.push(0);
                char cB = b(bufferedReader);
                if (cB == 0) {
                    throw new ParseException("No data to parse");
                }
                if (cB == '[') {
                    this.f.push(5);
                    Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = t2.getFieldMappings();
                    if (fieldMappings.size() != 1) {
                        throw new ParseException("Object array response class must have a single Field");
                    }
                    FastJsonResponse.Field<?, ?> value = fieldMappings.entrySet().iterator().next().getValue();
                    t2.addConcreteTypeArrayInternal(value, value.f, n(bufferedReader, value));
                } else {
                    if (cB != '{') {
                        StringBuilder sb = new StringBuilder(19);
                        sb.append("Unexpected token: ");
                        sb.append(cB);
                        throw new ParseException(sb.toString());
                    }
                    this.f.push(1);
                    r(bufferedReader, t2);
                }
                o(0);
            } catch (IOException e) {
                throw new ParseException(e);
            }
        } finally {
            try {
                bufferedReader.close();
            } catch (IOException unused) {
            }
        }
    }

    public final boolean q(BufferedReader bufferedReader, boolean z) throws ParseException, IOException {
        char cB = b(bufferedReader);
        if (cB == '\"') {
            if (z) {
                throw new ParseException("No boolean value found in string");
            }
            return q(bufferedReader, true);
        }
        if (cB == 'f') {
            p(bufferedReader, z ? k : j);
            return false;
        }
        if (cB == 'n') {
            p(bufferedReader, g);
            return false;
        }
        if (cB == 't') {
            p(bufferedReader, z ? i : h);
            return true;
        }
        StringBuilder sb = new StringBuilder(19);
        sb.append("Unexpected token: ");
        sb.append(cB);
        throw new ParseException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean r(BufferedReader bufferedReader, FastJsonResponse fastJsonResponse) throws ParseException, IOException {
        HashMap map;
        Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = fastJsonResponse.getFieldMappings();
        String strI = i(bufferedReader);
        if (strI == null) {
            o(1);
            return false;
        }
        while (strI != null) {
            FastJsonResponse.Field<?, ?> field = fieldMappings.get(strI);
            if (field == null) {
                strI = j(bufferedReader);
            } else {
                this.f.push(4);
                int i2 = field.b;
                switch (i2) {
                    case 0:
                        if (!field.c) {
                            fastJsonResponse.zau(field, e(bufferedReader));
                        } else {
                            fastJsonResponse.zav(field, m(bufferedReader, m));
                        }
                        break;
                    case 1:
                        if (!field.c) {
                            fastJsonResponse.zae(field, l(bufferedReader));
                        } else {
                            fastJsonResponse.zag(field, m(bufferedReader, s));
                        }
                        break;
                    case 2:
                        if (!field.c) {
                            fastJsonResponse.zax(field, g(bufferedReader));
                        } else {
                            fastJsonResponse.zay(field, m(bufferedReader, n));
                        }
                        break;
                    case 3:
                        if (!field.c) {
                            fastJsonResponse.zaq(field, d(bufferedReader));
                        } else {
                            fastJsonResponse.zas(field, m(bufferedReader, o));
                        }
                        break;
                    case 4:
                        if (!field.c) {
                            fastJsonResponse.zam(field, c(bufferedReader));
                        } else {
                            fastJsonResponse.zao(field, m(bufferedReader, p));
                        }
                        break;
                    case 5:
                        if (!field.c) {
                            fastJsonResponse.zaa(field, k(bufferedReader));
                        } else {
                            fastJsonResponse.zac(field, m(bufferedReader, t));
                        }
                        break;
                    case 6:
                        if (!field.c) {
                            fastJsonResponse.zai(field, q(bufferedReader, false));
                        } else {
                            fastJsonResponse.zaj(field, m(bufferedReader, q));
                        }
                        break;
                    case 7:
                        if (!field.c) {
                            fastJsonResponse.zaA(field, h(bufferedReader, this.b, this.d, null));
                        } else {
                            fastJsonResponse.zaC(field, m(bufferedReader, r));
                        }
                        break;
                    case 8:
                        fastJsonResponse.zal(field, Base64Utils.decode(h(bufferedReader, this.c, this.e, l)));
                        break;
                    case 9:
                        fastJsonResponse.zal(field, Base64Utils.decodeUrlSafe(h(bufferedReader, this.c, this.e, l)));
                        break;
                    case 10:
                        char cB = b(bufferedReader);
                        if (cB == 'n') {
                            p(bufferedReader, g);
                            map = null;
                        } else {
                            if (cB != '{') {
                                throw new ParseException("Expected start of a map object");
                            }
                            this.f.push(1);
                            map = new HashMap();
                            while (true) {
                                char cB2 = b(bufferedReader);
                                if (cB2 == 0) {
                                    throw new ParseException("Unexpected EOF");
                                }
                                if (cB2 == '\"') {
                                    String strA = a(bufferedReader, this.b, this.d, null);
                                    if (b(bufferedReader) != ':') {
                                        String strValueOf = String.valueOf(strA);
                                        throw new ParseException(strValueOf.length() != 0 ? "No map value found for key ".concat(strValueOf) : new String("No map value found for key "));
                                    }
                                    if (b(bufferedReader) != '\"') {
                                        String strValueOf2 = String.valueOf(strA);
                                        throw new ParseException(strValueOf2.length() != 0 ? "Expected String value for key ".concat(strValueOf2) : new String("Expected String value for key "));
                                    }
                                    map.put(strA, a(bufferedReader, this.b, this.d, null));
                                    char cB3 = b(bufferedReader);
                                    if (cB3 != ',') {
                                        if (cB3 != '}') {
                                            StringBuilder sb = new StringBuilder(48);
                                            sb.append("Unexpected character while parsing string map: ");
                                            sb.append(cB3);
                                            throw new ParseException(sb.toString());
                                        }
                                        o(1);
                                    }
                                } else if (cB2 == '}') {
                                    o(1);
                                }
                            }
                        }
                        fastJsonResponse.zaB(field, map);
                        break;
                    case 11:
                        if (field.c) {
                            char cB4 = b(bufferedReader);
                            if (cB4 == 'n') {
                                p(bufferedReader, g);
                                fastJsonResponse.addConcreteTypeArrayInternal(field, field.f, null);
                            } else {
                                this.f.push(5);
                                if (cB4 != '[') {
                                    throw new ParseException("Expected array start");
                                }
                                fastJsonResponse.addConcreteTypeArrayInternal(field, field.f, n(bufferedReader, field));
                            }
                        } else {
                            char cB5 = b(bufferedReader);
                            if (cB5 == 'n') {
                                p(bufferedReader, g);
                                fastJsonResponse.addConcreteTypeInternal(field, field.f, null);
                            } else {
                                this.f.push(1);
                                if (cB5 != '{') {
                                    throw new ParseException("Expected start of object");
                                }
                                try {
                                    FastJsonResponse fastJsonResponseZad = field.zad();
                                    r(bufferedReader, fastJsonResponseZad);
                                    fastJsonResponse.addConcreteTypeInternal(field, field.f, fastJsonResponseZad);
                                } catch (IllegalAccessException e) {
                                    throw new ParseException("Error instantiating inner object", e);
                                } catch (InstantiationException e2) {
                                    throw new ParseException("Error instantiating inner object", e2);
                                }
                            }
                        }
                        break;
                    default:
                        throw new ParseException(v1.b(30, "Invalid field type ", i2));
                }
                o(4);
                o(2);
                char cB6 = b(bufferedReader);
                if (cB6 == ',') {
                    strI = i(bufferedReader);
                } else {
                    if (cB6 != '}') {
                        StringBuilder sb2 = new StringBuilder(55);
                        sb2.append("Expected end of object or field separator, but found: ");
                        sb2.append(cB6);
                        throw new ParseException(sb2.toString());
                    }
                    strI = null;
                }
            }
        }
        o(1);
        return true;
    }
}
