package defpackage;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class kt implements Serializable, Comparable<kt> {
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final kt e = y(new byte[0]);
    public final byte[] a;
    public transient int b;
    public transient String c;

    public kt(byte[] bArr) {
        this.a = bArr;
    }

    public static kt b(String str) {
        int i;
        int i2;
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("base64 == null");
        }
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length = i2;
        }
        int i3 = (int) ((((long) length) * 6) / 8);
        byte[] bArr = new byte[i3];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i4 < length) {
                char cCharAt2 = str.charAt(i4);
                if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                    i = cCharAt2 - 'A';
                } else if (cCharAt2 >= 'a' && cCharAt2 <= 'z') {
                    i = cCharAt2 - 'G';
                } else if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                    i = cCharAt2 + 4;
                } else if (cCharAt2 != '+' && cCharAt2 != '-') {
                    if (cCharAt2 != '/' && cCharAt2 != '_') {
                        if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                            break;
                        }
                        i4++;
                    } else {
                        i = 63;
                    }
                } else {
                    i = 62;
                }
                i6 = (i6 << 6) | ((byte) i);
                i5++;
                if (i5 % 4 == 0) {
                    int i8 = i7 + 1;
                    bArr[i7] = (byte) (i6 >> 16);
                    int i9 = i8 + 1;
                    bArr[i8] = (byte) (i6 >> 8);
                    bArr[i9] = (byte) i6;
                    i7 = i9 + 1;
                }
                i4++;
            } else {
                int i10 = i5 % 4;
                if (i10 == 1) {
                    break;
                }
                if (i10 == 2) {
                    bArr[i7] = (byte) ((i6 << 12) >> 16);
                    i7++;
                } else if (i10 == 3) {
                    int i11 = i6 << 6;
                    int i12 = i7 + 1;
                    bArr[i7] = (byte) (i11 >> 16);
                    i7 = i12 + 1;
                    bArr[i12] = (byte) (i11 >> 8);
                }
                if (i7 != i3) {
                    byte[] bArr2 = new byte[i7];
                    System.arraycopy(bArr, 0, bArr2, 0, i7);
                    bArr = bArr2;
                }
            }
        }
        bArr = null;
        if (bArr != null) {
            return new kt(bArr);
        }
        return null;
    }

    public static kt c(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException(th3.a("Unexpected hex string: ", str));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (d(str.charAt(i2 + 1)) + (d(str.charAt(i2)) << 4));
        }
        return y(bArr);
    }

    public static int d(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a' || c > 'f') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c);
            }
        }
        return (c - c2) + 10;
    }

    public static kt i(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        kt ktVar = new kt(str.getBytes(qs3.a));
        ktVar.c = str;
        return ktVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new IllegalArgumentException(ad0.d("byteCount < 0: ", i));
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = objectInputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        kt ktVar = new kt(bArr);
        try {
            Field declaredField = kt.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            declaredField.set(this, ktVar.a);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.a.length);
        objectOutputStream.write(this.a);
    }

    public static kt y(byte... bArr) {
        if (bArr != null) {
            return new kt((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public boolean I(int i, byte[] bArr, int i2, int i3) {
        boolean z;
        if (i >= 0) {
            byte[] bArr2 = this.a;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
                Charset charset = qs3.a;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        z = true;
                        break;
                    }
                    if (bArr2[i4 + i] != bArr[i4 + i2]) {
                        z = false;
                        break;
                    }
                    i4++;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean R(kt ktVar, int i) {
        return ktVar.I(0, this.a, 0, i);
    }

    public int V() {
        return this.a.length;
    }

    public kt X() {
        byte[] bArr = this.a;
        if (64 > bArr.length) {
            throw new IllegalArgumentException(o12.a(p12.a("endIndex > length("), this.a.length, ")"));
        }
        if (64 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[64];
        System.arraycopy(bArr, 0, bArr2, 0, 64);
        return new kt(bArr2);
    }

    public String a() {
        byte[] bArr = this.a;
        byte[] bArr2 = ky0.b;
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int i3 = i + 1;
            bArr3[i] = bArr2[(bArr[i2] & ExifInterface.MARKER) >> 2];
            int i4 = i3 + 1;
            int i5 = i2 + 1;
            bArr3[i3] = bArr2[((bArr[i2] & 3) << 4) | ((bArr[i5] & ExifInterface.MARKER) >> 4)];
            int i6 = i4 + 1;
            int i7 = (bArr[i5] & 15) << 2;
            int i8 = i2 + 2;
            bArr3[i4] = bArr2[i7 | ((bArr[i8] & ExifInterface.MARKER) >> 6)];
            i = i6 + 1;
            bArr3[i6] = bArr2[bArr[i8] & 63];
        }
        int length2 = bArr.length % 3;
        if (length2 == 1) {
            int i9 = i + 1;
            bArr3[i] = bArr2[(bArr[length] & ExifInterface.MARKER) >> 2];
            int i10 = i9 + 1;
            bArr3[i9] = bArr2[(bArr[length] & 3) << 4];
            bArr3[i10] = 61;
            bArr3[i10 + 1] = 61;
        } else if (length2 == 2) {
            int i11 = i + 1;
            bArr3[i] = bArr2[(bArr[length] & ExifInterface.MARKER) >> 2];
            int i12 = i11 + 1;
            int i13 = (bArr[length] & 3) << 4;
            int i14 = length + 1;
            bArr3[i11] = bArr2[((bArr[i14] & ExifInterface.MARKER) >> 4) | i13];
            bArr3[i12] = bArr2[(bArr[i14] & 15) << 2];
            bArr3[i12 + 1] = 61;
        }
        try {
            return new String(bArr3, C.ASCII_NAME);
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    public kt a0() {
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new kt(bArr2);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int compareTo(defpackage.kt r10) {
        /*
            r9 = this;
            kt r10 = (defpackage.kt) r10
            int r0 = r9.V()
            int r1 = r10.V()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = 0
        L10:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2b
            byte r7 = r9.j(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.j(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L25
            int r4 = r4 + 1
            goto L10
        L25:
            if (r7 >= r8) goto L29
        L27:
            r3 = -1
            goto L31
        L29:
            r3 = 1
            goto L31
        L2b:
            if (r0 != r1) goto L2e
            goto L31
        L2e:
            if (r0 >= r1) goto L29
            goto L27
        L31:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt.compareTo(java.lang.Object):int");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kt) {
            kt ktVar = (kt) obj;
            int iV = ktVar.V();
            byte[] bArr = this.a;
            if (iV == bArr.length && ktVar.I(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public final kt h(String str) {
        try {
            return y(MessageDigest.getInstance(str).digest(this.a));
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.a);
        this.b = iHashCode;
        return iHashCode;
    }

    public byte j(int i) {
        return this.a[i];
    }

    public String l() {
        byte[] bArr = this.a;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = d;
            cArr[i] = cArr2[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public byte[] n0() {
        return (byte[]) this.a.clone();
    }

    public String o0() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.a, qs3.a);
        this.c = str2;
        return str2;
    }

    public void p0(fs fsVar) {
        byte[] bArr = this.a;
        fsVar.n0(bArr, 0, bArr.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        r3 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r9 = this;
            byte[] r0 = r9.a
            int r0 = r0.length
            if (r0 != 0) goto L8
            java.lang.String r0 = "[size=0]"
            return r0
        L8:
            java.lang.String r0 = r9.o0()
            int r1 = r0.length()
            r2 = 0
            r3 = 0
            r4 = 0
        L13:
            r5 = 64
            r6 = -1
            if (r3 >= r1) goto L3c
            if (r4 != r5) goto L1b
            goto L40
        L1b:
            int r7 = r0.codePointAt(r3)
            boolean r8 = java.lang.Character.isISOControl(r7)
            if (r8 == 0) goto L2d
            r8 = 10
            if (r7 == r8) goto L2d
            r8 = 13
            if (r7 != r8) goto L32
        L2d:
            r8 = 65533(0xfffd, float:9.1831E-41)
            if (r7 != r8) goto L34
        L32:
            r3 = -1
            goto L40
        L34:
            int r4 = r4 + 1
            int r5 = java.lang.Character.charCount(r7)
            int r3 = r3 + r5
            goto L13
        L3c:
            int r3 = r0.length()
        L40:
            java.lang.String r1 = "…]"
            java.lang.String r4 = "[size="
            java.lang.String r7 = "]"
            if (r3 != r6) goto L84
            byte[] r0 = r9.a
            int r0 = r0.length
            if (r0 > r5) goto L62
            java.lang.String r0 = "[hex="
            java.lang.StringBuilder r0 = defpackage.p12.a(r0)
            java.lang.String r1 = r9.l()
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            goto L83
        L62:
            java.lang.StringBuilder r0 = defpackage.p12.a(r4)
            byte[] r2 = r9.a
            int r2 = r2.length
            r0.append(r2)
            java.lang.String r2 = " hex="
            r0.append(r2)
            kt r2 = r9.X()
            java.lang.String r2 = r2.l()
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L83:
            return r0
        L84:
            java.lang.String r2 = r0.substring(r2, r3)
            java.lang.String r5 = "\\"
            java.lang.String r6 = "\\\\"
            java.lang.String r2 = r2.replace(r5, r6)
            java.lang.String r5 = "\n"
            java.lang.String r6 = "\\n"
            java.lang.String r2 = r2.replace(r5, r6)
            java.lang.String r5 = "\r"
            java.lang.String r6 = "\\r"
            java.lang.String r2 = r2.replace(r5, r6)
            int r0 = r0.length()
            if (r3 >= r0) goto Lc0
            java.lang.StringBuilder r0 = defpackage.p12.a(r4)
            byte[] r3 = r9.a
            int r3 = r3.length
            r0.append(r3)
            java.lang.String r3 = " text="
            r0.append(r3)
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto Lc6
        Lc0:
            java.lang.String r0 = "[text="
            java.lang.String r0 = defpackage.ze.d(r0, r2, r7)
        Lc6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt.toString():java.lang.String");
    }

    public byte[] x() {
        return this.a;
    }
}
