package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.p12;
import defpackage.s31;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0528le {

    @NonNull
    public final String a;
    public final boolean b;

    public C0528le(@NonNull String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0528le.class != obj.getClass()) {
            return false;
        }
        C0528le c0528le = (C0528le) obj;
        if (this.b != c0528le.b) {
            return false;
        }
        return this.a.equals(c0528le.a);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + (this.b ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("PermissionState{name='");
        s31.b(sbA, this.a, '\'', ", granted=");
        return defpackage.p0.b(sbA, this.b, '}');
    }
}
