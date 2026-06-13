package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.C;
import defpackage.zm4;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class zzkh {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] zzc;
    public static final ByteBuffer zzd;
    public static final zzjc zze;

    static {
        Charset.forName(C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        zzc = bArr;
        zzd = ByteBuffer.wrap(bArr);
        zm4 zm4Var = new zm4();
        try {
            int i = zm4Var.a + zm4Var.b;
            zm4Var.a = i;
            if (i > 0) {
                zm4Var.b = i;
                zm4Var.a = 0;
            } else {
                zm4Var.b = 0;
            }
            zze = zm4Var;
        } catch (zzkj e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Object a(Object obj, Object obj2) {
        return ((zzlg) obj).zzbD().zzau((zzlg) obj2).zzaC();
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
        return b.a.l(bArr, 0, bArr.length);
    }
}
