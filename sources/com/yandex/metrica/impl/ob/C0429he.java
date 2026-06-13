package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.he, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0429he implements InterfaceC0404ge {
    private final boolean a;

    public C0429he(boolean z) {
        this.a = z;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0404ge
    public boolean a(@NonNull String str) {
        if ("android.permission.ACCESS_FINE_LOCATION".equals(str) || "android.permission.ACCESS_COARSE_LOCATION".equals(str)) {
            return this.a;
        }
        return true;
    }

    public String toString() {
        return defpackage.p0.b(p12.a("LocationFlagStrategy{mEnabled="), this.a, '}');
    }
}
