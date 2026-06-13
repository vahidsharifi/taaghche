package com.google.android.gms.internal.places;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import defpackage.oa0;
import defpackage.tj1;
import defpackage.zd4;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends tj1 {
    public static int l(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            tj1 tj1Var = e.a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            byte bA = zd4.a(bArr, j);
            tj1 tj1Var2 = e.a;
            if (i > -12 || bA > -65) {
                return -1;
            }
            return i ^ (bA << 8);
        }
        if (i2 != 2) {
            throw new AssertionError();
        }
        byte bA2 = zd4.a(bArr, j);
        byte bA3 = zd4.a(bArr, j + 1);
        tj1 tj1Var3 = e.a;
        if (i > -12 || bA2 > -65 || bA3 > -65) {
            return -1;
        }
        return (i ^ (bA2 << 8)) ^ (bA3 << 16);
    }

    @Override // defpackage.tj1
    public final int i(CharSequence charSequence, byte[] bArr, int i, int i2) {
        char c;
        long j;
        long j2;
        long j3;
        int i3;
        char cCharAt;
        long j4 = i;
        long j5 = ((long) i2) + j4;
        int length = charSequence.length();
        if (length > i2 || bArr.length - i2 < i) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(i + i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i4 = 0;
        while (true) {
            c = 128;
            j = 1;
            if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                break;
            }
            zd4.i(bArr, j4, (byte) cCharAt);
            i4++;
            j4 = 1 + j4;
        }
        if (i4 == length) {
            return (int) j4;
        }
        while (i4 < length) {
            char cCharAt3 = charSequence.charAt(i4);
            if (cCharAt3 >= c || j4 >= j5) {
                if (cCharAt3 < 2048 && j4 <= j5 - 2) {
                    long j6 = j4 + j;
                    zd4.i(bArr, j4, (byte) ((cCharAt3 >>> 6) | 960));
                    zd4.i(bArr, j6, (byte) ((cCharAt3 & '?') | 128));
                    j2 = j6 + j;
                    j3 = j;
                } else {
                    if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || j4 > j5 - 3) {
                        if (j4 > j5 - 4) {
                            if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                                throw new zzee(i4, length);
                            }
                            StringBuilder sb2 = new StringBuilder(46);
                            sb2.append("Failed writing ");
                            sb2.append(cCharAt3);
                            sb2.append(" at index ");
                            sb2.append(j4);
                            throw new ArrayIndexOutOfBoundsException(sb2.toString());
                        }
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            char cCharAt4 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                long j7 = j4 + 1;
                                zd4.i(bArr, j4, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                long j8 = j7 + 1;
                                zd4.i(bArr, j7, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j9 = j8 + 1;
                                zd4.i(bArr, j8, (byte) (((codePoint >>> 6) & 63) | 128));
                                j3 = 1;
                                j2 = j9 + 1;
                                zd4.i(bArr, j9, (byte) ((codePoint & 63) | 128));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new zzee(i4 - 1, length);
                    }
                    long j10 = j4 + j;
                    zd4.i(bArr, j4, (byte) ((cCharAt3 >>> '\f') | 480));
                    long j11 = j10 + j;
                    zd4.i(bArr, j10, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                    zd4.i(bArr, j11, (byte) ((cCharAt3 & '?') | 128));
                    j2 = j11 + 1;
                    j3 = 1;
                }
                i4++;
                c = 128;
                long j12 = j3;
                j4 = j2;
                j = j12;
            } else {
                long j13 = j4 + j;
                zd4.i(bArr, j4, (byte) cCharAt3);
                j3 = j;
                j2 = j13;
            }
            i4++;
            c = 128;
            long j122 = j3;
            j4 = j2;
            j = j122;
        }
        return (int) j4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0085, code lost:
    
        return -1;
     */
    @Override // defpackage.tj1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int j(byte[] r13, int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.places.g.j(byte[], int, int):int");
    }

    @Override // defpackage.tj1
    public final String k(byte[] bArr, int i, int i2) throws zzbk {
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte bA = zd4.a(bArr, i);
            if (!(bA >= 0)) {
                break;
            }
            i++;
            cArr[i4] = (char) bA;
            i4++;
        }
        int i5 = i4;
        while (i < i3) {
            int i6 = i + 1;
            byte bA2 = zd4.a(bArr, i);
            if (bA2 >= 0) {
                int i7 = i5 + 1;
                cArr[i5] = (char) bA2;
                while (i6 < i3) {
                    byte bA3 = zd4.a(bArr, i6);
                    if (!(bA3 >= 0)) {
                        break;
                    }
                    i6++;
                    cArr[i7] = (char) bA3;
                    i7++;
                }
                i = i6;
                i5 = i7;
            } else {
                if (!(bA2 < -32)) {
                    if (bA2 < -16) {
                        if (i6 >= i3 - 1) {
                            throw zzbk.g();
                        }
                        int i8 = i6 + 1;
                        oa0.o(bA2, zd4.a(bArr, i6), zd4.a(bArr, i8), cArr, i5);
                        i = i8 + 1;
                        i5++;
                    } else {
                        if (i6 >= i3 - 2) {
                            throw zzbk.g();
                        }
                        int i9 = i6 + 1;
                        byte bA4 = zd4.a(bArr, i6);
                        int i10 = i9 + 1;
                        oa0.n(bA2, bA4, zd4.a(bArr, i9), zd4.a(bArr, i10), cArr, i5);
                        i = i10 + 1;
                        i5 = i5 + 1 + 1;
                    }
                } else {
                    if (i6 >= i3) {
                        throw zzbk.g();
                    }
                    oa0.p(bA2, zd4.a(bArr, i6), cArr, i5);
                    i = i6 + 1;
                    i5++;
                }
            }
        }
        return new String(cArr, 0, i5);
    }
}
