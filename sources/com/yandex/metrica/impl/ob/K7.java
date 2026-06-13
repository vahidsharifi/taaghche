package com.yandex.metrica.impl.ob;

import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public final class K7 {
    private final O7 a;
    private final String b;

    /* JADX WARN: Multi-variable type inference failed */
    public K7() {
        this(null, 0 == true ? 1 : 0, 3);
    }

    public K7(O7 o7, String str) {
        this.a = o7;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final O7 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K7)) {
            return false;
        }
        K7 k7 = (K7) obj;
        return defpackage.kb.a(this.a, k7.a) && defpackage.kb.a(this.b, k7.b);
    }

    public int hashCode() {
        O7 o7 = this.a;
        int iHashCode = (o7 != null ? o7.hashCode() : 0) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("NativeCrashHandlerDescription(source=");
        sbA.append(this.a);
        sbA.append(", handlerVersion=");
        return defpackage.h0.a(sbA, this.b, ")");
    }

    public /* synthetic */ K7(O7 o7, String str, int i) {
        this((i & 1) != 0 ? O7.UNKNOWN : null, null);
    }
}
