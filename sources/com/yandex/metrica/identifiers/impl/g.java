package com.yandex.metrica.identifiers.impl;

import defpackage.h0;
import defpackage.kb;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public final l a;
    public final f b;
    public final String c;

    public g(l lVar, f fVar, String str) {
        this.a = lVar;
        this.b = fVar;
        this.c = str;
    }

    public /* synthetic */ g(l lVar, f fVar, String str, int i) {
        this(lVar, (i & 2) != 0 ? null : fVar, (i & 4) != 0 ? null : str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kb.a(this.a, gVar.a) && kb.a(this.b, gVar.b) && kb.a(this.c, gVar.c);
    }

    public final int hashCode() {
        l lVar = this.a;
        int iHashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
        f fVar = this.b;
        int iHashCode2 = (iHashCode + (fVar != null ? fVar.hashCode() : 0)) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AdsIdResult(status=");
        sbA.append(this.a);
        sbA.append(", adsIdInfo=");
        sbA.append(this.b);
        sbA.append(", errorExplanation=");
        return h0.a(sbA, this.c, ")");
    }
}
