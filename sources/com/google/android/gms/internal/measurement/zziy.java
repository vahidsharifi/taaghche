package com.google.android.gms.internal.measurement;

import defpackage.fm4;
import defpackage.m80;
import defpackage.mm4;
import defpackage.v6;
import defpackage.yl4;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zziy implements Iterable<Byte>, Serializable {
    public static final zziy zzb = new mm4(zzkh.zzc);
    public int a = 0;

    static {
        int i = yl4.a;
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(v6.a(32, "Beginning index: ", i, " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException(defpackage.b.c(66, "Beginning index larger than ending index: ", i, ", ", i2));
        }
        throw new IndexOutOfBoundsException(defpackage.b.c(37, "End index: ", i2, " >= ", i3));
    }

    public static zziy zzl(byte[] bArr, int i, int i2) {
        g(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new mm4(bArr2);
    }

    public static zziy zzm(String str) {
        return new mm4(str.getBytes(zzkh.a));
    }

    public abstract byte a(int i);

    public abstract int b(int i, int i2);

    public abstract String c(Charset charset);

    public abstract void d(zzin zzinVar);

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
        return new fm4(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(zzd());
        objArr[2] = zzd() <= 50 ? m80.l(this) : String.valueOf(m80.l(zzf(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract byte zza(int i);

    public abstract int zzd();

    public abstract zziy zzf(int i, int i2);

    public abstract boolean zzi();

    public final String zzn(Charset charset) {
        return zzd() == 0 ? "" : c(charset);
    }
}
