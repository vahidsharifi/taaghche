package com.google.android.gms.internal.auth;

import com.google.android.exoplayer2.C;
import defpackage.kk4;
import defpackage.re4;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class zzev {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] zzc;
    public static final ByteBuffer zzd;
    public static final zzee zze;

    static {
        Charset.forName(C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        zzc = bArr;
        zzd = ByteBuffer.wrap(bArr);
        re4 re4Var = new re4();
        try {
            int i = re4Var.a + re4Var.b;
            re4Var.a = i;
            if (i > 0) {
                re4Var.b = i;
                re4Var.a = 0;
            } else {
                re4Var.b = 0;
            }
            zze = re4Var;
        } catch (zzew e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Object a(Object obj, Object obj2) {
        return ((zzfq) obj).zze().zzc((zzfq) obj2).zzg();
    }

    public static int zza(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int zzb(byte[] bArr) {
        int length = bArr.length;
        for (byte b : bArr) {
            length = (length * 31) + b;
        }
        if (length == 0) {
            return 1;
        }
        return length;
    }

    public static int zzc(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static String zzh(byte[] bArr) {
        return new String(bArr, a);
    }

    public static boolean zzi(byte[] bArr) {
        return kk4.a.d(bArr, 0, bArr.length);
    }
}
