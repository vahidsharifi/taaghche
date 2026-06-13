package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.o12;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0613p {
    public final int a;
    public final int b;

    public C0613p(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0613p.class != obj.getClass()) {
            return false;
        }
        C0613p c0613p = (C0613p) obj;
        return this.a == c0613p.a && this.b == c0613p.b;
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }

    @NonNull
    public String toString() {
        StringBuilder sbA = p12.a("BillingConfig{sendFrequencySeconds=");
        sbA.append(this.a);
        sbA.append(", firstCollectingInappMaxAgeSeconds=");
        return o12.a(sbA, this.b, "}");
    }
}
