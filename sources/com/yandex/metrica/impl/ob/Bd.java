package com.yandex.metrica.impl.ob;

import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Bd {
    public final boolean a;
    public final boolean b;

    public Bd(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Bd.class != obj.getClass()) {
            return false;
        }
        Bd bd = (Bd) obj;
        return this.a == bd.a && this.b == bd.b;
    }

    public int hashCode() {
        return ((this.a ? 1 : 0) * 31) + (this.b ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("ProviderAccessFlags{lastKnownEnabled=");
        sbA.append(this.a);
        sbA.append(", scanningEnabled=");
        return defpackage.p0.b(sbA, this.b, '}');
    }
}
