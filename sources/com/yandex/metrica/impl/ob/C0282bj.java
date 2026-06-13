package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0282bj implements InterfaceC0308cj {
    private final Vi a;

    public C0282bj(@NonNull Vi vi) {
        this.a = vi;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0308cj
    public void a() {
        K2 k2B;
        R1 r1L = P0.i().l();
        if (r1L == null || (k2B = this.a.b()) == null) {
            return;
        }
        r1L.b(k2B);
    }
}
