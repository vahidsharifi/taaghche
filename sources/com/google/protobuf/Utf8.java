package com.google.protobuf;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import defpackage.m5;
import defpackage.p12;
import defpackage.zq3;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class Utf8 {
    public static final b a;

    public static class UnpairedSurrogateException extends IllegalArgumentException {
        public UnpairedSurrogateException(int i, int i2) {
            super("Unpaired surrogate at index " + i + " of " + i2);
        }
    }

    public static class a {
        public static void a(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (!f(b2)) {
                if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !f(b3) && !f(b4)) {
                    int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                    cArr[i] = (char) ((i2 >>> 10) + 55232);
                    cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                    return;
                }
            }
            throw InvalidProtocolBufferException.c();
        }

        public static boolean b(byte b) {
            return b < -32;
        }

        public static void c(byte b, byte b2, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (b < -62 || f(b2)) {
                throw InvalidProtocolBufferException.c();
            }
            cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
        }

        public static boolean d(byte b) {
            return b < -16;
        }

        public static void e(byte b, byte b2, byte b3, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (f(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || f(b3)))) {
                throw InvalidProtocolBufferException.c();
            }
            cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
        }

        public static boolean f(byte b) {
            return b > -65;
        }
    }

    public static abstract class b {
        public abstract String a(byte[] bArr, int i, int i2);

        public final String b(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = byteBuffer.get(i);
                if (!(b >= 0)) {
                    break;
                }
                i++;
                cArr[i4] = (char) b;
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = byteBuffer.get(i);
                if (b2 >= 0) {
                    int i7 = i5 + 1;
                    cArr[i5] = (char) b2;
                    i = i6;
                    while (true) {
                        i5 = i7;
                        if (i >= i3) {
                            break;
                        }
                        byte b3 = byteBuffer.get(i);
                        if (!(b3 >= 0)) {
                            break;
                        }
                        i++;
                        i7 = i5 + 1;
                        cArr[i5] = (char) b3;
                    }
                } else if (a.b(b2)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.c();
                    }
                    a.c(b2, byteBuffer.get(i6), cArr, i5);
                    i = i6 + 1;
                    i5++;
                } else if (a.d(b2)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.c();
                    }
                    int i8 = i6 + 1;
                    a.e(b2, byteBuffer.get(i6), byteBuffer.get(i8), cArr, i5);
                    i = i8 + 1;
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.c();
                    }
                    int i9 = i6 + 1;
                    byte b4 = byteBuffer.get(i6);
                    int i10 = i9 + 1;
                    a.a(b2, b4, byteBuffer.get(i9), byteBuffer.get(i10), cArr, i5);
                    i5 = i5 + 1 + 1;
                    i = i10 + 1;
                }
            }
            return new String(cArr, 0, i5);
        }

        public abstract String c(ByteBuffer byteBuffer, int i, int i2);

        public abstract int d(CharSequence charSequence, byte[] bArr, int i, int i2);

        public abstract int e(int i, byte[] bArr, int i2, int i3);
    }

    public static final class c extends b {
        @Override // com.google.protobuf.Utf8.b
        public final String a(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = bArr[i];
                if (!(b >= 0)) {
                    break;
                }
                i++;
                cArr[i4] = (char) b;
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = bArr[i];
                if (b2 >= 0) {
                    int i7 = i5 + 1;
                    cArr[i5] = (char) b2;
                    while (i6 < i3) {
                        byte b3 = bArr[i6];
                        if (!(b3 >= 0)) {
                            break;
                        }
                        i6++;
                        cArr[i7] = (char) b3;
                        i7++;
                    }
                    i = i6;
                    i5 = i7;
                } else if (a.b(b2)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.c();
                    }
                    a.c(b2, bArr[i6], cArr, i5);
                    i = i6 + 1;
                    i5++;
                } else if (a.d(b2)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.c();
                    }
                    int i8 = i6 + 1;
                    a.e(b2, bArr[i6], bArr[i8], cArr, i5);
                    i = i8 + 1;
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.c();
                    }
                    int i9 = i6 + 1;
                    byte b4 = bArr[i6];
                    int i10 = i9 + 1;
                    a.a(b2, b4, bArr[i9], bArr[i10], cArr, i5);
                    i = i10 + 1;
                    i5 = i5 + 1 + 1;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // com.google.protobuf.Utf8.b
        public final String c(ByteBuffer byteBuffer, int i, int i2) {
            return b(byteBuffer, i, i2);
        }

        @Override // com.google.protobuf.Utf8.b
        public final int d(CharSequence charSequence, byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            int i5;
            char cCharAt;
            int length = charSequence.length();
            int i6 = i2 + i;
            int i7 = 0;
            while (i7 < length && (i5 = i7 + i) < i6 && (cCharAt = charSequence.charAt(i7)) < 128) {
                bArr[i5] = (byte) cCharAt;
                i7++;
            }
            if (i7 == length) {
                return i + length;
            }
            int i8 = i + i7;
            while (i7 < length) {
                char cCharAt2 = charSequence.charAt(i7);
                if (cCharAt2 >= 128 || i8 >= i6) {
                    if (cCharAt2 < 2048 && i8 <= i6 - 2) {
                        int i9 = i8 + 1;
                        bArr[i8] = (byte) ((cCharAt2 >>> 6) | 960);
                        i8 = i9 + 1;
                        bArr[i9] = (byte) ((cCharAt2 & '?') | 128);
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i8 > i6 - 3) {
                            if (i8 > i6 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i4 = i7 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i4)))) {
                                    throw new UnpairedSurrogateException(i7, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i8);
                            }
                            int i10 = i7 + 1;
                            if (i10 != charSequence.length()) {
                                char cCharAt3 = charSequence.charAt(i10);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i11 = i8 + 1;
                                    bArr[i8] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                    int i12 = i11 + 1;
                                    bArr[i11] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i13 = i12 + 1;
                                    bArr[i12] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i8 = i13 + 1;
                                    bArr[i13] = (byte) ((codePoint & 63) | 128);
                                    i7 = i10;
                                } else {
                                    i7 = i10;
                                }
                            }
                            throw new UnpairedSurrogateException(i7 - 1, length);
                        }
                        int i14 = i8 + 1;
                        bArr[i8] = (byte) ((cCharAt2 >>> '\f') | 480);
                        int i15 = i14 + 1;
                        bArr[i14] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                        i3 = i15 + 1;
                        bArr[i15] = (byte) ((cCharAt2 & '?') | 128);
                    }
                    i7++;
                } else {
                    i3 = i8 + 1;
                    bArr[i8] = (byte) cCharAt2;
                }
                i8 = i3;
                i7++;
            }
            return i8;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        
            if (r13[r14] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
        
            if (r13[r14] > (-65)) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0082, code lost:
        
            if (r13[r14] > (-65)) goto L50;
         */
        @Override // com.google.protobuf.Utf8.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int e(int r12, byte[] r13, int r14, int r15) {
            /*
                Method dump skipped, instruction units count: 242
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.c.e(int, byte[], int, int):int");
        }
    }

    public static final class d extends b {
        public static int f(byte[] bArr, int i, long j, int i2) {
            if (i2 == 0) {
                b bVar = Utf8.a;
                if (i > -12) {
                    return -1;
                }
                return i;
            }
            if (i2 == 1) {
                return Utf8.e(i, zq3.j(bArr, j));
            }
            if (i2 == 2) {
                return Utf8.f(i, zq3.j(bArr, j), zq3.j(bArr, j + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.protobuf.Utf8.b
        public final String a(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte bJ = zq3.j(bArr, i);
                if (!(bJ >= 0)) {
                    break;
                }
                i++;
                cArr[i4] = (char) bJ;
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte bJ2 = zq3.j(bArr, i);
                if (bJ2 >= 0) {
                    int i7 = i5 + 1;
                    cArr[i5] = (char) bJ2;
                    while (i6 < i3) {
                        byte bJ3 = zq3.j(bArr, i6);
                        if (!(bJ3 >= 0)) {
                            break;
                        }
                        i6++;
                        cArr[i7] = (char) bJ3;
                        i7++;
                    }
                    i = i6;
                    i5 = i7;
                } else if (a.b(bJ2)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.c();
                    }
                    a.c(bJ2, zq3.j(bArr, i6), cArr, i5);
                    i = i6 + 1;
                    i5++;
                } else if (a.d(bJ2)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.c();
                    }
                    int i8 = i6 + 1;
                    a.e(bJ2, zq3.j(bArr, i6), zq3.j(bArr, i8), cArr, i5);
                    i = i8 + 1;
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.c();
                    }
                    int i9 = i6 + 1;
                    byte bJ4 = zq3.j(bArr, i6);
                    int i10 = i9 + 1;
                    a.a(bJ2, bJ4, zq3.j(bArr, i9), zq3.j(bArr, i10), cArr, i5);
                    i = i10 + 1;
                    i5 = i5 + 1 + 1;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // com.google.protobuf.Utf8.b
        public final String c(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            long jB = zq3.b(byteBuffer) + ((long) i);
            long j = ((long) i2) + jB;
            char[] cArr = new char[i2];
            int i3 = 0;
            while (jB < j) {
                byte bI = zq3.i(jB);
                if (!(bI >= 0)) {
                    break;
                }
                jB++;
                cArr[i3] = (char) bI;
                i3++;
            }
            while (true) {
                int i4 = i3;
                while (jB < j) {
                    long j2 = jB + 1;
                    byte bI2 = zq3.i(jB);
                    if (bI2 >= 0) {
                        cArr[i4] = (char) bI2;
                        i4++;
                        jB = j2;
                        while (jB < j) {
                            byte bI3 = zq3.i(jB);
                            if (!(bI3 >= 0)) {
                                break;
                            }
                            jB++;
                            cArr[i4] = (char) bI3;
                            i4++;
                        }
                    } else if (a.b(bI2)) {
                        if (j2 >= j) {
                            throw InvalidProtocolBufferException.c();
                        }
                        jB = j2 + 1;
                        a.c(bI2, zq3.i(j2), cArr, i4);
                        i4++;
                    } else if (a.d(bI2)) {
                        if (j2 >= j - 1) {
                            throw InvalidProtocolBufferException.c();
                        }
                        long j3 = j2 + 1;
                        a.e(bI2, zq3.i(j2), zq3.i(j3), cArr, i4);
                        i4++;
                        jB = j3 + 1;
                    } else {
                        if (j2 >= j - 2) {
                            throw InvalidProtocolBufferException.c();
                        }
                        long j4 = j2 + 1;
                        byte bI4 = zq3.i(j2);
                        long j5 = j4 + 1;
                        byte bI5 = zq3.i(j4);
                        jB = j5 + 1;
                        a.a(bI2, bI4, bI5, zq3.i(j5), cArr, i4);
                        i3 = i4 + 1 + 1;
                    }
                }
                return new String(cArr, 0, i4);
            }
        }

        @Override // com.google.protobuf.Utf8.b
        public final int d(CharSequence charSequence, byte[] bArr, int i, int i2) {
            char c;
            long j;
            long j2;
            int i3;
            char cCharAt;
            long j3 = i;
            long j4 = ((long) i2) + j3;
            int length = charSequence.length();
            if (length > i2 || bArr.length - i2 < i) {
                StringBuilder sbA = p12.a("Failed writing ");
                sbA.append(charSequence.charAt(length - 1));
                sbA.append(" at index ");
                sbA.append(i + i2);
                throw new ArrayIndexOutOfBoundsException(sbA.toString());
            }
            int i4 = 0;
            while (true) {
                c = 128;
                j = 1;
                if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                    break;
                }
                zq3.s(bArr, j3, (byte) cCharAt);
                i4++;
                j3 = 1 + j3;
            }
            if (i4 == length) {
                return (int) j3;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 >= c || j3 >= j4) {
                    if (cCharAt2 < 2048 && j3 <= j4 - 2) {
                        long j5 = j3 + j;
                        zq3.s(bArr, j3, (byte) ((cCharAt2 >>> 6) | 960));
                        zq3.s(bArr, j5, (byte) ((cCharAt2 & '?') | 128));
                        j3 = j5 + j;
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j3 > j4 - 3) {
                            if (j3 > j4 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                                    throw new UnpairedSurrogateException(i4, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j3);
                            }
                            int i5 = i4 + 1;
                            if (i5 != length) {
                                char cCharAt3 = charSequence.charAt(i5);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    long j6 = j3 + 1;
                                    zq3.s(bArr, j3, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    long j7 = 1 + j6;
                                    zq3.s(bArr, j6, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j8 = 1 + j7;
                                    zq3.s(bArr, j7, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j = 1;
                                    zq3.s(bArr, j8, (byte) ((codePoint & 63) | 128));
                                    i4 = i5;
                                    j3 = j8 + 1;
                                } else {
                                    i4 = i5;
                                }
                            }
                            throw new UnpairedSurrogateException(i4 - 1, length);
                        }
                        long j9 = j3 + j;
                        zq3.s(bArr, j3, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j10 = j + j9;
                        zq3.s(bArr, j9, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        j2 = j10 + 1;
                        zq3.s(bArr, j10, (byte) ((cCharAt2 & '?') | 128));
                        j = 1;
                    }
                    i4++;
                    c = 128;
                } else {
                    j2 = j3 + j;
                    zq3.s(bArr, j3, (byte) cCharAt2);
                }
                j3 = j2;
                i4++;
                c = 128;
            }
            return (int) j3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
        
            if (defpackage.zq3.j(r26, r8) > (-65)) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
        
            if (defpackage.zq3.j(r26, r8) > (-65)) goto L32;
         */
        @Override // com.google.protobuf.Utf8.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int e(int r25, byte[] r26, int r27, int r28) {
            /*
                Method dump skipped, instruction units count: 378
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.d.e(int, byte[], int, int):int");
        }
    }

    static {
        a = (!(zq3.f && zq3.e) || m5.a()) ? new c() : new d();
    }

    public static int a(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            if (b2 > -12) {
                b2 = -1;
            }
            return b2;
        }
        if (i3 == 1) {
            return e(b2, bArr[i]);
        }
        if (i3 == 2) {
            return f(b2, bArr[i], bArr[i + 1]);
        }
        throw new AssertionError();
    }

    public static String b(byte[] bArr, int i, int i2) {
        return a.a(bArr, i, i2);
    }

    public static int c(CharSequence charSequence, byte[] bArr, int i, int i2) {
        return a.d(charSequence, bArr, i, i2);
    }

    public static int d(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt < 2048) {
                i3 += (127 - cCharAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char cCharAt2 = charSequence.charAt(i2);
                    if (cCharAt2 < 2048) {
                        i += (127 - cCharAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) < 65536) {
                                throw new UnpairedSurrogateException(i2, length2);
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        StringBuilder sbA = p12.a("UTF-8 length does not fit in int: ");
        sbA.append(((long) i3) + 4294967296L);
        throw new IllegalArgumentException(sbA.toString());
    }

    public static int e(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static int f(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    public static boolean g(byte[] bArr, int i, int i2) {
        return a.e(0, bArr, i, i2) == 0;
    }
}
