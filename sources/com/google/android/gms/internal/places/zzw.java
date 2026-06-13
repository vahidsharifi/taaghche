package com.google.android.gms.internal.places;

import defpackage.ct4;
import defpackage.e44;
import defpackage.l;
import defpackage.lu;
import defpackage.pr4;
import defpackage.v6;
import defpackage.y44;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzw implements Serializable, Iterable<Byte> {
    public static final e44 b;
    public static final zzw zzeg = new y44(zzbd.zziz);
    public int a = 0;

    static {
        ct4 ct4Var = null;
        b = pr4.a() ? new l(ct4Var) : new lu(ct4Var);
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

    public static zzw zzc(byte[] bArr, int i, int i2) {
        g(i, i + i2, bArr.length);
        return new y44(b.a(bArr, i, i2));
    }

    public static zzw zzi(String str) {
        return new y44(str.getBytes(zzbd.a));
    }

    public abstract int a(int i, int i2);

    public abstract String b(Charset charset);

    public abstract void c(zzt zztVar);

    public abstract void d(byte[] bArr, int i);

    public abstract boolean equals(Object obj);

    public abstract byte h(int i);

    public final int hashCode() {
        int iA = this.a;
        if (iA == 0) {
            int size = size();
            iA = a(size, size);
            if (iA == 0) {
                iA = 1;
            }
            this.a = iA;
        }
        return iA;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new ct4(this);
    }

    public abstract int size();

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return zzbd.zziz;
        }
        byte[] bArr = new byte[size];
        d(bArr, size);
        return bArr;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public final String zzad() {
        return size() == 0 ? "" : b(zzbd.a);
    }

    public abstract boolean zzae();

    public abstract zzw zzb(int i, int i2);

    public abstract byte zzi(int i);
}
