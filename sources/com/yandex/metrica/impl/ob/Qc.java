package com.yandex.metrica.impl.ob;

import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Qc {
    public final long a;
    public final long b;

    public Qc(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public String toString() {
        StringBuilder sbA = p12.a("IntervalRange{minInterval=");
        sbA.append(this.a);
        sbA.append(", maxInterval=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
