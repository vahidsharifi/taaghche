package com.google.android.gms.internal.clearcut;

import defpackage.b84;
import defpackage.d50;
import defpackage.d74;
import defpackage.e84;
import defpackage.h61;
import defpackage.v6;
import defpackage.w74;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbb implements Serializable, Iterable<Byte> {
    public static final b84 b;
    public static final zzbb zzfi = new e84(zzci.zzkt);
    public int a = 0;

    static {
        b = d74.a() ? new h61(null) : new d50();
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
            throw new IndexOutOfBoundsException(defpackage.b.c(66, "Beginning index larger than ending index: ", i, ", ", i2));
        }
        throw new IndexOutOfBoundsException(defpackage.b.c(37, "End index: ", i2, " >= ", i3));
    }

    public static zzbb zzb(byte[] bArr, int i, int i2) {
        return new e84(b.a(bArr, i, i2));
    }

    public static zzbb zzf(String str) {
        return new e84(str.getBytes(zzci.a));
    }

    public abstract int a(int i, int i2);

    public abstract String b(Charset charset);

    public abstract void c(zzba zzbaVar);

    public abstract boolean equals(Object obj);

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
        return new w74(this);
    }

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract zzbb zza(int i, int i2);

    public abstract boolean zzaa();

    public abstract byte zzj(int i);

    public final String zzz() {
        return size() == 0 ? "" : b(zzci.a);
    }
}
