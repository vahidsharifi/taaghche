package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.gpllibrary.a;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Kc {

    @NonNull
    public final a.EnumC0116a a;
    public final long b;
    public final long c;

    public Kc(@NonNull a.EnumC0116a enumC0116a, long j, long j2) {
        this.a = enumC0116a;
        this.b = j;
        this.c = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Kc.class != obj.getClass()) {
            return false;
        }
        Kc kc = (Kc) obj;
        return this.b == kc.b && this.c == kc.c && this.a == kc.a;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sbA = p12.a("GplArguments{priority=");
        sbA.append(this.a);
        sbA.append(", durationSeconds=");
        sbA.append(this.b);
        sbA.append(", intervalSeconds=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }
}
