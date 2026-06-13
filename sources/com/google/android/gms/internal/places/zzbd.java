package com.google.android.gms.internal.places;

import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbd {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] zziz;

    static {
        Charset.forName(C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        zziz = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length < 0) {
                throw zzbk.b();
            }
            if ((0 - 0) + length > Integer.MAX_VALUE) {
                throw zzbk.a();
            }
        } catch (zzbk e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Object a(Object obj, Object obj2) {
        return ((zzck) obj).zzbk().zzb((zzck) obj2).zzbe();
    }

    public static int hashCode(byte[] bArr) {
        int length = bArr.length;
        int i = length;
        for (int i2 = 0; i2 < 0 + length; i2++) {
            i = (i * 31) + bArr[i2];
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public static int zze(boolean z) {
        return z ? 1231 : 1237;
    }

    public static boolean zze(byte[] bArr) {
        return e.a.j(bArr, 0, bArr.length) == 0;
    }

    public static String zzf(byte[] bArr) {
        return new String(bArr, a);
    }

    public static int zzl(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
