package com.google.android.gms.internal.clearcut;

import androidx.exifinterface.media.ExifInterface;
import defpackage.v1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk {
    public static int a(byte[] bArr, int i) {
        return ((bArr[i + 3] & ExifInterface.MARKER) << 24) | (bArr[i] & ExifInterface.MARKER) | ((bArr[i + 1] & ExifInterface.MARKER) << 8) | ((bArr[i + 2] & ExifInterface.MARKER) << 16);
    }

    public static long b(long j, long j2, long j3) {
        long j4 = (j ^ j2) * j3;
        long j5 = ((j4 ^ (j4 >>> 47)) ^ j2) * j3;
        return (j5 ^ (j5 >>> 47)) * j3;
    }

    public static void c(byte[] bArr, int i, long j, long j2, long[] jArr) {
        long jD = d(bArr, i);
        long jD2 = d(bArr, i + 8);
        long jD3 = d(bArr, i + 16);
        long jD4 = d(bArr, i + 24);
        long j3 = j + jD;
        long j4 = jD2 + j3 + jD3;
        long jRotateRight = Long.rotateRight(j4, 44) + Long.rotateRight(j2 + j3 + jD4, 21);
        jArr[0] = j4 + jD4;
        jArr[1] = jRotateRight + j3;
    }

    public static long d(byte[] bArr, int i) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, 8);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getLong();
    }

    public static long zza(byte[] bArr) {
        int length = bArr.length;
        if (length < 0 || length > bArr.length) {
            throw new IndexOutOfBoundsException(v1.b(67, "Out of bound index with offput: 0 and length: ", length));
        }
        int i = 37;
        long j = -5435081209227447693L;
        if (length <= 32) {
            if (length > 16) {
                long j2 = ((long) (length << 1)) - 7286425919675154353L;
                long jD = d(bArr, 0) * (-5435081209227447693L);
                long jD2 = d(bArr, 8);
                int i2 = length + 0;
                long jD3 = d(bArr, i2 - 8) * j2;
                return b((d(bArr, i2 - 16) * (-7286425919675154353L)) + Long.rotateRight(jD3, 30) + Long.rotateRight(jD + jD2, 43), Long.rotateRight(jD2 - 7286425919675154353L, 18) + jD + jD3, j2);
            }
            if (length >= 8) {
                long j3 = ((long) (length << 1)) - 7286425919675154353L;
                long jD4 = d(bArr, 0) - 7286425919675154353L;
                long jD5 = d(bArr, (length + 0) - 8);
                return b((Long.rotateRight(jD5, 37) * j3) + jD4, (Long.rotateRight(jD4, 25) + jD5) * j3, j3);
            }
            if (length >= 4) {
                return b(((long) length) + ((((long) a(bArr, 0)) & 4294967295L) << 3), ((long) a(bArr, (length + 0) - 4)) & 4294967295L, ((long) (length << 1)) - 7286425919675154353L);
            }
            if (length <= 0) {
                return -7286425919675154353L;
            }
            long j4 = (((long) ((bArr[0] & ExifInterface.MARKER) + ((bArr[(length >> 1) + 0] & ExifInterface.MARKER) << 8))) * (-7286425919675154353L)) ^ (((long) (length + ((bArr[(length - 1) + 0] & ExifInterface.MARKER) << 2))) * (-4348849565147123417L));
            return (j4 ^ (j4 >>> 47)) * (-7286425919675154353L);
        }
        if (length <= 64) {
            long j5 = ((long) (length << 1)) - 7286425919675154353L;
            long jD6 = d(bArr, 0) * (-7286425919675154353L);
            long jD7 = d(bArr, 8);
            int i3 = length + 0;
            long jD8 = d(bArr, i3 - 8) * j5;
            long jRotateRight = Long.rotateRight(jD8, 30) + Long.rotateRight(jD6 + jD7, 43) + (d(bArr, i3 - 16) * (-7286425919675154353L));
            long jB = b(jRotateRight, Long.rotateRight(jD7 - 7286425919675154353L, 18) + jD6 + jD8, j5);
            long jD9 = d(bArr, 16) * j5;
            long jD10 = d(bArr, 24);
            long jD11 = (d(bArr, i3 - 32) + jRotateRight) * j5;
            return b(Long.rotateRight(jD11, 30) + Long.rotateRight(jD9 + jD10, 43) + ((d(bArr, i3 - 24) + jB) * j5), Long.rotateRight(jD10 + jD6, 18) + jD9 + jD11, j5);
        }
        long j6 = 2480279821605975764L;
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        int i4 = length - 1;
        int i5 = ((i4 / 64) << 6) + 0;
        int i6 = i4 & 63;
        int i7 = (i5 + i6) - 63;
        long jD12 = d(bArr, 0) + 95310865018149119L;
        char c = 0;
        long j7 = 1390051526045402406L;
        int i8 = 0;
        while (true) {
            int i9 = i6;
            long jRotateRight2 = Long.rotateRight(d(bArr, i8 + 8) + jD12 + j6 + jArr[c], i) * j;
            long jRotateRight3 = Long.rotateRight(d(bArr, i8 + 48) + j6 + jArr[1], 42) * j;
            long j8 = jRotateRight2 ^ jArr2[1];
            long jD13 = d(bArr, i8 + 40) + jArr[0] + jRotateRight3;
            long jRotateRight4 = Long.rotateRight(j7 + jArr2[0], 33) * j;
            int i10 = i5;
            c(bArr, i8, jArr[1] * j, j8 + jArr2[0], jArr);
            c(bArr, i8 + 32, jArr2[1] + jRotateRight4, d(bArr, i8 + 16) + jD13, jArr2);
            i8 += 64;
            if (i8 == i10) {
                long j9 = ((j8 & 255) << 1) - 5435081209227447693L;
                jArr2[0] = jArr2[0] + ((long) i9);
                jArr[0] = jArr[0] + jArr2[0];
                jArr2[0] = jArr2[0] + jArr[0];
                long jRotateRight5 = Long.rotateRight(d(bArr, i7 + 8) + jRotateRight4 + jD13 + jArr[0], 37) * j9;
                long jRotateRight6 = Long.rotateRight(d(bArr, i7 + 48) + jD13 + jArr[1], 42) * j9;
                long j10 = jRotateRight5 ^ (jArr2[1] * 9);
                long jD14 = d(bArr, i7 + 40) + (jArr[0] * 9) + jRotateRight6;
                long jRotateRight7 = Long.rotateRight(j8 + jArr2[0], 33) * j9;
                c(bArr, i7, jArr[1] * j9, j10 + jArr2[0], jArr);
                c(bArr, i7 + 32, jArr2[1] + jRotateRight7, d(bArr, i7 + 16) + jD14, jArr2);
                return b((((jD14 >>> 47) ^ jD14) * (-4348849565147123417L)) + b(jArr[0], jArr2[0], j9) + j10, b(jArr[1], jArr2[1], j9) + jRotateRight7, j9);
            }
            i = 37;
            c = 0;
            i5 = i10;
            i6 = i9;
            j = -5435081209227447693L;
            j6 = jD13;
            j7 = j8;
            jD12 = jRotateRight4;
        }
    }
}
