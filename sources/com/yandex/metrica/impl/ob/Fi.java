package com.yandex.metrica.impl.ob;

import defpackage.p12;
import defpackage.ui1;

/* JADX INFO: loaded from: classes2.dex */
public class Fi {
    public final int a;
    public final int b;

    public Fi(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Fi.class != obj.getClass()) {
            return false;
        }
        Fi fi2 = (Fi) obj;
        return this.a == fi2.a && this.b == fi2.b;
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }

    public String toString() {
        StringBuilder sbA = p12.a("RetryPolicyConfig{maxIntervalSeconds=");
        sbA.append(this.a);
        sbA.append(", exponentialMultiplier=");
        return ui1.a(sbA, this.b, '}');
    }
}
