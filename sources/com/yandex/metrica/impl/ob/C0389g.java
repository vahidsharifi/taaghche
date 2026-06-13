package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0389g {
    public static final int[] a = new int[0];
    public static final String[] b = new String[0];
    public static final byte[][] c = new byte[0][];
    public static final byte[] d = new byte[0];

    public static int a(int i, int i2) {
        return (i << 3) | i2;
    }

    public static final int a(C0236a c0236a, int i) throws C0314d {
        int iB = c0236a.b();
        c0236a.f(i);
        int i2 = 1;
        while (c0236a.l() == i) {
            c0236a.f(i);
            i2++;
        }
        c0236a.e(iB);
        return i2;
    }
}
