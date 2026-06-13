package com.yandex.metrica.impl.ob;

import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Xi {
    public final long a;

    public Xi(long j) {
        this.a = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Xi.class == obj.getClass() && this.a == ((Xi) obj).a;
    }

    public int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        StringBuilder sbA = p12.a("StatSending{disabledReportingInterval=");
        sbA.append(this.a);
        sbA.append('}');
        return sbA.toString();
    }
}
