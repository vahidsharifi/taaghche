package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Mc {

    @NonNull
    public final Bd a;

    @Nullable
    public final Kc b;

    public Mc(@NonNull Bd bd, @Nullable Kc kc) {
        this.a = bd;
        this.b = kc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Mc.class != obj.getClass()) {
            return false;
        }
        Mc mc = (Mc) obj;
        if (!this.a.equals(mc.a)) {
            return false;
        }
        Kc kc = this.b;
        Kc kc2 = mc.b;
        return kc != null ? kc.equals(kc2) : kc2 == null;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Kc kc = this.b;
        return iHashCode + (kc != null ? kc.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("GplCollectingConfig{providerAccessFlags=");
        sbA.append(this.a);
        sbA.append(", arguments=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
