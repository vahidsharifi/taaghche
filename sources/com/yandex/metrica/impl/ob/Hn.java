package com.yandex.metrica.impl.ob;

import defpackage.p12;
import defpackage.ui1;

/* JADX INFO: loaded from: classes2.dex */
public class Hn implements In {
    public final int a;

    public Hn(int i) {
        this.a = i;
    }

    @Override // com.yandex.metrica.impl.ob.In
    public int a() {
        return this.a;
    }

    public String toString() {
        return ui1.a(p12.a("BytesTruncatedInfo{bytesTruncated="), this.a, '}');
    }

    public static In a(In... inArr) {
        int iA = 0;
        for (In in : inArr) {
            if (in != null) {
                iA = in.a() + iA;
            }
        }
        return new Hn(iA);
    }
}
