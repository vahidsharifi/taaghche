package com.google.android.gms.internal.clearcut;

import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class zzci {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] zzkt;

    static {
        Charset.forName(C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        zzkt = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length < 0) {
                throw new zzco("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if ((0 - 0) + length > Integer.MAX_VALUE) {
                throw zzco.a();
            }
        } catch (zzco e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Object a(Object obj, Object obj2) {
        return ((zzdo) obj).zzbc().zza((zzdo) obj2).zzbi();
    }

    public static <T> T b(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException("schema");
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

    public static int zzc(boolean z) {
        return z ? 1231 : 1237;
    }

    public static boolean zze(byte[] bArr) {
        return f.a.b(bArr, 0, bArr.length) == 0;
    }

    public static String zzf(byte[] bArr) {
        return new String(bArr, a);
    }

    public static int zzl(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
