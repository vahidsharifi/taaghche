package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Hc {

    @NonNull
    public final Bd a;

    @Nullable
    public final Gc b;

    public Hc(@NonNull Bd bd, @Nullable Gc gc) {
        this.a = bd;
        this.b = gc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Hc.class != obj.getClass()) {
            return false;
        }
        Hc hc = (Hc) obj;
        if (!this.a.equals(hc.a)) {
            return false;
        }
        Gc gc = this.b;
        Gc gc2 = hc.b;
        return gc != null ? gc.equals(gc2) : gc2 == null;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Gc gc = this.b;
        return iHashCode + (gc != null ? gc.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("ForcedCollectingConfig{providerAccessFlags=");
        sbA.append(this.a);
        sbA.append(", arguments=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
