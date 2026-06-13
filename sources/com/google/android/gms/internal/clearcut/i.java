package com.google.android.gms.internal.clearcut;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import defpackage.sg4;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends g {
    public static int e(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            g gVar = f.a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            byte bA = sg4.a(bArr, j);
            g gVar2 = f.a;
            if (i > -12 || bA > -65) {
                return -1;
            }
            return i ^ (bA << 8);
        }
        if (i2 != 2) {
            throw new AssertionError();
        }
        byte bA2 = sg4.a(bArr, j);
        byte bA3 = sg4.a(bArr, j + 1);
        g gVar3 = f.a;
        if (i > -12 || bA2 > -65 || bA3 > -65) {
            return -1;
        }
        return (i ^ (bA2 << 8)) ^ (bA3 << 16);
    }

    @Override // com.google.android.gms.internal.clearcut.g
    public final int a(CharSequence charSequence, byte[] bArr, int i, int i2) {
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
            sg4.k(bArr, j4, (byte) cCharAt);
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
                    sg4.k(bArr, j4, (byte) ((cCharAt3 >>> 6) | 960));
                    sg4.k(bArr, j6, (byte) ((cCharAt3 & '?') | 128));
                    j2 = j6 + j;
                    j3 = j;
                } else {
                    if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || j4 > j5 - 3) {
                        if (j4 > j5 - 4) {
                            if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                                throw new zzfi(i4, length);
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
                                sg4.k(bArr, j4, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                long j8 = j7 + 1;
                                sg4.k(bArr, j7, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j9 = j8 + 1;
                                sg4.k(bArr, j8, (byte) (((codePoint >>> 6) & 63) | 128));
                                j3 = 1;
                                j2 = j9 + 1;
                                sg4.k(bArr, j9, (byte) ((codePoint & 63) | 128));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new zzfi(i4 - 1, length);
                    }
                    long j10 = j4 + j;
                    sg4.k(bArr, j4, (byte) ((cCharAt3 >>> '\f') | 480));
                    long j11 = j10 + j;
                    sg4.k(bArr, j10, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                    sg4.k(bArr, j11, (byte) ((cCharAt3 & '?') | 128));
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
                sg4.k(bArr, j4, (byte) cCharAt3);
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
    @Override // com.google.android.gms.internal.clearcut.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(byte[] r13, int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.i.b(byte[], int, int):int");
    }

    @Override // com.google.android.gms.internal.clearcut.g
    public final void c(CharSequence charSequence, ByteBuffer byteBuffer) {
        char c;
        int i;
        long j;
        int i2;
        char cCharAt;
        ByteBuffer byteBuffer2 = byteBuffer;
        long jK = sg4.d.k(byteBuffer2, sg4.h);
        long jPosition = ((long) byteBuffer.position()) + jK;
        long jLimit = ((long) byteBuffer.limit()) + jK;
        int length = charSequence.length();
        if (length > jLimit - jPosition) {
            char cCharAt2 = charSequence.charAt(length - 1);
            int iLimit = byteBuffer.limit();
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(iLimit);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i3 = 0;
        while (true) {
            c = 128;
            if (i3 >= length || (cCharAt = charSequence.charAt(i3)) >= 128) {
                break;
            }
            sg4.c(jPosition, (byte) cCharAt);
            i3++;
            jPosition = 1 + jPosition;
        }
        if (i3 == length) {
            i = (int) (jPosition - jK);
        } else {
            while (i3 < length) {
                char cCharAt3 = charSequence.charAt(i3);
                if (cCharAt3 < c && jPosition < jLimit) {
                    sg4.c(jPosition, (byte) cCharAt3);
                    jPosition++;
                    j = jK;
                } else if (cCharAt3 >= 2048 || jPosition > jLimit - 2) {
                    j = jK;
                    if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || jPosition > jLimit - 3) {
                        if (jPosition > jLimit - 4) {
                            if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i2 = i3 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i2)))) {
                                throw new zzfi(i3, length);
                            }
                            StringBuilder sb2 = new StringBuilder(46);
                            sb2.append("Failed writing ");
                            sb2.append(cCharAt3);
                            sb2.append(" at index ");
                            sb2.append(jPosition);
                            throw new ArrayIndexOutOfBoundsException(sb2.toString());
                        }
                        int i4 = i3 + 1;
                        if (i4 != length) {
                            char cCharAt4 = charSequence.charAt(i4);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                long j2 = jPosition + 1;
                                sg4.c(jPosition, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                long j3 = j2 + 1;
                                sg4.c(j2, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j4 = j3 + 1;
                                sg4.c(j3, (byte) (((codePoint >>> 6) & 63) | 128));
                                long j5 = j4 + 1;
                                sg4.c(j4, (byte) ((codePoint & 63) | 128));
                                i3 = i4;
                                jPosition = j5;
                            } else {
                                i3 = i4;
                            }
                        }
                        throw new zzfi(i3 - 1, length);
                    }
                    long j6 = jPosition + 1;
                    sg4.c(jPosition, (byte) ((cCharAt3 >>> '\f') | 480));
                    long j7 = j6 + 1;
                    sg4.c(j6, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                    sg4.c(j7, (byte) ((cCharAt3 & '?') | 128));
                    jPosition = j7 + 1;
                } else {
                    j = jK;
                    long j8 = jPosition + 1;
                    sg4.c(jPosition, (byte) ((cCharAt3 >>> 6) | 960));
                    sg4.c(j8, (byte) ((cCharAt3 & '?') | 128));
                    jPosition = j8 + 1;
                }
                i3++;
                jK = j;
                c = 128;
            }
            i = (int) (jPosition - jK);
            byteBuffer2 = byteBuffer;
        }
        byteBuffer2.position(i);
    }
}
