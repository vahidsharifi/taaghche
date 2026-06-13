package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0339e {
    public volatile int a = -1;

    public static final byte[] a(AbstractC0339e abstractC0339e) {
        int iA = abstractC0339e.a();
        abstractC0339e.a = iA;
        byte[] bArr = new byte[iA];
        try {
            C0262b c0262bA = C0262b.a(bArr, 0, iA);
            abstractC0339e.a(c0262bA);
            c0262bA.a();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public int a() {
        return 0;
    }

    public abstract AbstractC0339e a(C0236a c0236a);

    public void a(C0262b c0262b) {
    }

    public String toString() {
        return C0364f.a(this);
    }

    public static final <T extends AbstractC0339e> T a(T t, byte[] bArr) throws C0314d {
        try {
            C0236a c0236aA = C0236a.a(bArr, 0, bArr.length);
            t.a(c0236aA);
            c0236aA.a(0);
            return t;
        } catch (C0314d e) {
            throw e;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }
}
