package com.yandex.metrica.impl.ob;

import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Gc {
    public final long a;
    public final long b;

    public Gc(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Gc.class != obj.getClass()) {
            return false;
        }
        Gc gc = (Gc) obj;
        return this.a == gc.a && this.b == gc.b;
    }

    public int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.b;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sbA = p12.a("ForcedCollectingArguments{durationSeconds=");
        sbA.append(this.a);
        sbA.append(", intervalSeconds=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
