package com.airbnb.lottie.parser.moshi;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.a;
import defpackage.fs;
import defpackage.js;
import defpackage.kt;
import defpackage.p12;
import defpackage.tq2;
import defpackage.z6;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public static final kt l = kt.i("'\\");
    public static final kt m = kt.i("\"\\");
    public static final kt n = kt.i("{}[]:, \n\t\r\f/\\;#=");
    public static final kt o = kt.i("\n\r");
    public final js f;
    public final fs g;
    public int h = 0;
    public long i;
    public int j;

    @Nullable
    public String k;

    static {
        kt.i("*/");
    }

    public b(js jsVar) {
        this.f = jsVar;
        this.g = ((tq2) jsVar).a;
        Z(6);
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final boolean E() throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 5) {
            this.h = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iF0 == 6) {
            this.h = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        StringBuilder sbA = p12.a("Expected a boolean but was ");
        sbA.append(z6.c(X()));
        sbA.append(" at path ");
        sbA.append(getPath());
        throw new JsonDataException(sbA.toString());
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final double I() throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 16) {
            this.h = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iF0 == 17) {
            this.k = this.g.f0(this.j);
        } else if (iF0 == 9) {
            this.k = j0(m);
        } else if (iF0 == 8) {
            this.k = j0(l);
        } else if (iF0 == 10) {
            this.k = k0();
        } else if (iF0 != 11) {
            StringBuilder sbA = p12.a("Expected a double but was ");
            sbA.append(z6.c(X()));
            sbA.append(" at path ");
            sbA.append(getPath());
            throw new JsonDataException(sbA.toString());
        }
        this.h = 11;
        try {
            double d = Double.parseDouble(this.k);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + getPath());
            }
            this.k = null;
            this.h = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return d;
        } catch (NumberFormatException unused) {
            StringBuilder sbA2 = p12.a("Expected a double but was ");
            sbA2.append(this.k);
            sbA2.append(" at path ");
            sbA2.append(getPath());
            throw new JsonDataException(sbA2.toString());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final int N() throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 16) {
            long j = this.i;
            int i = (int) j;
            if (j == i) {
                this.h = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            StringBuilder sbA = p12.a("Expected an int but was ");
            sbA.append(this.i);
            sbA.append(" at path ");
            sbA.append(getPath());
            throw new JsonDataException(sbA.toString());
        }
        if (iF0 == 17) {
            this.k = this.g.f0(this.j);
        } else if (iF0 == 9 || iF0 == 8) {
            String strJ0 = iF0 == 9 ? j0(m) : j0(l);
            this.k = strJ0;
            try {
                int i3 = Integer.parseInt(strJ0);
                this.h = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iF0 != 11) {
            StringBuilder sbA2 = p12.a("Expected an int but was ");
            sbA2.append(z6.c(X()));
            sbA2.append(" at path ");
            sbA2.append(getPath());
            throw new JsonDataException(sbA2.toString());
        }
        this.h = 11;
        try {
            double d = Double.parseDouble(this.k);
            int i5 = (int) d;
            if (i5 != d) {
                StringBuilder sbA3 = p12.a("Expected an int but was ");
                sbA3.append(this.k);
                sbA3.append(" at path ");
                sbA3.append(getPath());
                throw new JsonDataException(sbA3.toString());
            }
            this.k = null;
            this.h = 0;
            int[] iArr3 = this.d;
            int i6 = this.a - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        } catch (NumberFormatException unused2) {
            StringBuilder sbA4 = p12.a("Expected an int but was ");
            sbA4.append(this.k);
            sbA4.append(" at path ");
            sbA4.append(getPath());
            throw new JsonDataException(sbA4.toString());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final String R() throws JsonEncodingException, EOFException {
        String strJ0;
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 14) {
            strJ0 = k0();
        } else if (iF0 == 13) {
            strJ0 = j0(m);
        } else if (iF0 == 12) {
            strJ0 = j0(l);
        } else {
            if (iF0 != 15) {
                StringBuilder sbA = p12.a("Expected a name but was ");
                sbA.append(z6.c(X()));
                sbA.append(" at path ");
                sbA.append(getPath());
                throw new JsonDataException(sbA.toString());
            }
            strJ0 = this.k;
        }
        this.h = 0;
        this.c[this.a - 1] = strJ0;
        return strJ0;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final String V() throws JsonEncodingException, EOFException {
        String strF0;
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 10) {
            strF0 = k0();
        } else if (iF0 == 9) {
            strF0 = j0(m);
        } else if (iF0 == 8) {
            strF0 = j0(l);
        } else if (iF0 == 11) {
            strF0 = this.k;
            this.k = null;
        } else if (iF0 == 16) {
            strF0 = Long.toString(this.i);
        } else {
            if (iF0 != 17) {
                StringBuilder sbA = p12.a("Expected a string but was ");
                sbA.append(z6.c(X()));
                sbA.append(" at path ");
                sbA.append(getPath());
                throw new JsonDataException(sbA.toString());
            }
            strF0 = this.g.f0(this.j);
        }
        this.h = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return strF0;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final int X() throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        switch (iF0) {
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
            case 15:
                return 5;
            case 16:
            case 17:
                return 7;
            case 18:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void a() throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 3) {
            Z(1);
            this.d[this.a - 1] = 0;
            this.h = 0;
        } else {
            StringBuilder sbA = p12.a("Expected BEGIN_ARRAY but was ");
            sbA.append(z6.c(X()));
            sbA.append(" at path ");
            sbA.append(getPath());
            throw new JsonDataException(sbA.toString());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final int a0(a.C0060a c0060a) throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 < 12 || iF0 > 15) {
            return -1;
        }
        if (iF0 == 15) {
            return g0(this.k, c0060a);
        }
        int iS = this.f.s(c0060a.b);
        if (iS != -1) {
            this.h = 0;
            this.c[this.a - 1] = c0060a.a[iS];
            return iS;
        }
        String str = this.c[this.a - 1];
        String strR = R();
        int iG0 = g0(strR, c0060a);
        if (iG0 == -1) {
            this.h = 15;
            this.k = strR;
            this.c[this.a - 1] = str;
        }
        return iG0;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void b() throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 1) {
            Z(3);
            this.h = 0;
        } else {
            StringBuilder sbA = p12.a("Expected BEGIN_OBJECT but was ");
            sbA.append(z6.c(X()));
            sbA.append(" at path ");
            sbA.append(getPath());
            throw new JsonDataException(sbA.toString());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void b0() throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 14) {
            n0();
        } else if (iF0 == 13) {
            m0(m);
        } else if (iF0 == 12) {
            m0(l);
        } else if (iF0 != 15) {
            StringBuilder sbA = p12.a("Expected a name but was ");
            sbA.append(z6.c(X()));
            sbA.append(" at path ");
            sbA.append(getPath());
            throw new JsonDataException(sbA.toString());
        }
        this.h = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void c0() throws JsonEncodingException, EOFException {
        int i = 0;
        do {
            int iF0 = this.h;
            if (iF0 == 0) {
                iF0 = f0();
            }
            if (iF0 == 3) {
                Z(1);
            } else if (iF0 == 1) {
                Z(3);
            } else {
                if (iF0 == 4) {
                    i--;
                    if (i < 0) {
                        StringBuilder sbA = p12.a("Expected a value but was ");
                        sbA.append(z6.c(X()));
                        sbA.append(" at path ");
                        sbA.append(getPath());
                        throw new JsonDataException(sbA.toString());
                    }
                    this.a--;
                } else if (iF0 == 2) {
                    i--;
                    if (i < 0) {
                        StringBuilder sbA2 = p12.a("Expected a value but was ");
                        sbA2.append(z6.c(X()));
                        sbA2.append(" at path ");
                        sbA2.append(getPath());
                        throw new JsonDataException(sbA2.toString());
                    }
                    this.a--;
                } else if (iF0 == 14 || iF0 == 10) {
                    n0();
                } else if (iF0 == 9 || iF0 == 13) {
                    m0(m);
                } else if (iF0 == 8 || iF0 == 12) {
                    m0(l);
                } else if (iF0 == 17) {
                    this.g.skip(this.j);
                } else if (iF0 == 18) {
                    StringBuilder sbA3 = p12.a("Expected a value but was ");
                    sbA3.append(z6.c(X()));
                    sbA3.append(" at path ");
                    sbA3.append(getPath());
                    throw new JsonDataException(sbA3.toString());
                }
                this.h = 0;
            }
            i++;
            this.h = 0;
        } while (i != 0);
        int[] iArr = this.d;
        int i2 = this.a;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.c[i2 - 1] = "null";
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.h = 0;
        this.b[0] = 8;
        this.a = 1;
        this.g.b();
        this.f.close();
    }

    public final void e0() throws JsonEncodingException {
        d0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x01aa, code lost:
    
        if (h0(r2) != false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01ad, code lost:
    
        if (r1 != 2) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01af, code lost:
    
        if (r6 == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01b5, code lost:
    
        if (r7 != Long.MIN_VALUE) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01b7, code lost:
    
        if (r9 == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x01bd, code lost:
    
        if (r7 != 0) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01bf, code lost:
    
        if (r9 != false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01c1, code lost:
    
        if (r9 == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01c4, code lost:
    
        r7 = -r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01c5, code lost:
    
        r17.i = r7;
        r17.g.skip(r5);
        r15 = 16;
        r17.h = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01d2, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01d3, code lost:
    
        if (r1 == r2) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01d6, code lost:
    
        if (r1 == 4) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01d9, code lost:
    
        if (r1 != 7) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01db, code lost:
    
        r17.j = r5;
        r15 = 17;
        r17.h = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0131, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0213 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0120 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0121  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int f0() throws com.airbnb.lottie.parser.moshi.JsonEncodingException, java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 713
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.b.f0():int");
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void g() throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 != 4) {
            StringBuilder sbA = p12.a("Expected END_ARRAY but was ");
            sbA.append(z6.c(X()));
            sbA.append(" at path ");
            sbA.append(getPath());
            throw new JsonDataException(sbA.toString());
        }
        int i = this.a - 1;
        this.a = i;
        int[] iArr = this.d;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }

    public final int g0(String str, a.C0060a c0060a) {
        int length = c0060a.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(c0060a.a[i])) {
                this.h = 0;
                this.c[this.a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final boolean h0(int i) throws JsonEncodingException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        e0();
        throw null;
    }

    public final int i0(boolean z) throws JsonEncodingException, EOFException {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!this.f.c(i2)) {
                if (z) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            byte bN = this.g.N(i);
            if (bN != 10 && bN != 32 && bN != 13 && bN != 9) {
                this.g.skip(i2 - 1);
                if (bN == 47) {
                    if (!this.f.c(2L)) {
                        return bN;
                    }
                    e0();
                    throw null;
                }
                if (bN != 35) {
                    return bN;
                }
                e0();
                throw null;
            }
            i = i2;
        }
    }

    public final String j0(kt ktVar) throws JsonEncodingException {
        StringBuilder sb = null;
        while (true) {
            long J = this.f.J(ktVar);
            if (J == -1) {
                d0("Unterminated string");
                throw null;
            }
            if (this.g.N(J) != 92) {
                if (sb == null) {
                    String strF0 = this.g.f0(J);
                    this.g.readByte();
                    return strF0;
                }
                sb.append(this.g.f0(J));
                this.g.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.g.f0(J));
            this.g.readByte();
            sb.append(l0());
        }
    }

    public final String k0() {
        long J = this.f.J(n);
        return J != -1 ? this.g.f0(J) : this.g.e0();
    }

    public final char l0() throws JsonEncodingException, EOFException {
        int i;
        int i2;
        if (!this.f.c(1L)) {
            d0("Unterminated escape sequence");
            throw null;
        }
        byte b = this.g.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            StringBuilder sbA = p12.a("Invalid escape sequence: \\");
            sbA.append((char) b);
            d0(sbA.toString());
            throw null;
        }
        if (!this.f.c(4L)) {
            StringBuilder sbA2 = p12.a("Unterminated escape sequence at path ");
            sbA2.append(getPath());
            throw new EOFException(sbA2.toString());
        }
        char c = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            byte bN = this.g.N(i3);
            char c2 = (char) (c << 4);
            if (bN < 48 || bN > 57) {
                if (bN >= 97 && bN <= 102) {
                    i = bN - 97;
                } else {
                    if (bN < 65 || bN > 70) {
                        StringBuilder sbA3 = p12.a("\\u");
                        sbA3.append(this.g.f0(4L));
                        d0(sbA3.toString());
                        throw null;
                    }
                    i = bN - 65;
                }
                i2 = i + 10;
            } else {
                i2 = bN - 48;
            }
            c = (char) (i2 + c2);
        }
        this.g.skip(4L);
        return c;
    }

    public final void m0(kt ktVar) throws JsonEncodingException, EOFException {
        while (true) {
            long J = this.f.J(ktVar);
            if (J == -1) {
                d0("Unterminated string");
                throw null;
            }
            if (this.g.N(J) != 92) {
                this.g.skip(J + 1);
                return;
            } else {
                this.g.skip(J + 1);
                l0();
            }
        }
    }

    public final void n0() throws EOFException {
        long J = this.f.J(n);
        fs fsVar = this.g;
        if (J == -1) {
            J = fsVar.b;
        }
        fsVar.skip(J);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("JsonReader(");
        sbA.append(this.f);
        sbA.append(")");
        return sbA.toString();
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void x() throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 != 2) {
            StringBuilder sbA = p12.a("Expected END_OBJECT but was ");
            sbA.append(z6.c(X()));
            sbA.append(" at path ");
            sbA.append(getPath());
            throw new JsonDataException(sbA.toString());
        }
        int i = this.a - 1;
        this.a = i;
        this.c[i] = null;
        int[] iArr = this.d;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final boolean y() throws JsonEncodingException, EOFException {
        int iF0 = this.h;
        if (iF0 == 0) {
            iF0 = f0();
        }
        return (iF0 == 2 || iF0 == 4 || iF0 == 18) ? false : true;
    }
}
