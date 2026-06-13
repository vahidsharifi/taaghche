package com.google.android.gms.internal.auth;

import defpackage.b;
import defpackage.be4;
import defpackage.da;
import defpackage.gd4;
import defpackage.od4;
import defpackage.v6;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzeb implements Iterable<Byte>, Serializable {
    public static final zzeb zzb = new be4(zzev.zzc);
    public int a = 0;

    static {
        int i = gd4.a;
    }

    public static int d(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(v6.a(32, "Beginning index: ", i, " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException(b.c(66, "Beginning index larger than ending index: ", i, ", ", i2));
        }
        throw new IndexOutOfBoundsException(b.c(37, "End index: ", i2, " >= ", i3));
    }

    public static zzeb zzk(byte[] bArr, int i, int i2) {
        d(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new be4(bArr2);
    }

    public static zzeb zzl(String str) {
        return new be4(str.getBytes(zzev.a));
    }

    public abstract byte a(int i);

    public abstract int b(int i, int i2);

    public abstract String c(Charset charset);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iB = this.a;
        if (iB == 0) {
            int iZzd = zzd();
            iB = b(iZzd, iZzd);
            if (iB == 0) {
                iB = 1;
            }
            this.a = iB;
        }
        return iB;
    }

    @Override // java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return new od4(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(zzd());
        objArr[2] = zzd() <= 50 ? da.t(this) : String.valueOf(da.t(zzf(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract byte zza(int i);

    public abstract int zzd();

    public abstract zzeb zzf(int i, int i2);

    public abstract boolean zzh();

    public final String zzm(Charset charset) {
        return zzd() == 0 ? "" : c(charset);
    }
}
