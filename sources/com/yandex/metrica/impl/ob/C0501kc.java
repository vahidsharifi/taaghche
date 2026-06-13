package com.yandex.metrica.impl.ob;

import defpackage.hy3;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0501kc {
    private final String a;
    private final hy3 b;

    public C0501kc(String str, hy3 hy3Var) {
        this.a = str;
        this.b = hy3Var;
    }

    public final String a() {
        return this.a;
    }

    public final hy3 b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0501kc)) {
            return false;
        }
        C0501kc c0501kc = (C0501kc) obj;
        return defpackage.kb.a(this.a, c0501kc.a) && defpackage.kb.a(this.b, c0501kc.b);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        hy3 hy3Var = this.b;
        return iHashCode + (hy3Var != null ? hy3Var.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("AppSetId(id=");
        sbA.append(this.a);
        sbA.append(", scope=");
        sbA.append(this.b);
        sbA.append(")");
        return sbA.toString();
    }
}
