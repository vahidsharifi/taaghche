package com.yandex.metrica.impl.ob;

import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Ci {
    public final long a;

    public Ci(long j) {
        this.a = j;
    }

    public String toString() {
        StringBuilder sbA = p12.a("IdentityLightCollectingConfig{mIntervalSeconds=");
        sbA.append(this.a);
        sbA.append('}');
        return sbA.toString();
    }
}
