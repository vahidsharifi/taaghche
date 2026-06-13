package com.yandex.metrica.impl.ob;

import defpackage.p12;
import defpackage.ui1;

/* JADX INFO: loaded from: classes2.dex */
public class Kn extends Hn {
    public final int b;

    public Kn(int i, int i2) {
        super(i2);
        this.b = i;
    }

    @Override // com.yandex.metrica.impl.ob.Hn
    public String toString() {
        StringBuilder sbA = p12.a("CollectionTrimInfo{itemsDropped=");
        sbA.append(this.b);
        sbA.append(", bytesTruncated=");
        return ui1.a(sbA, this.a, '}');
    }
}
