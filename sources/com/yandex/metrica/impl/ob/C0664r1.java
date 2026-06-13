package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0664r1 extends S2 {

    @NonNull
    private final com.yandex.metrica.b c;

    public C0664r1(@NonNull Y0 y0, @NonNull com.yandex.metrica.b bVar) {
        super(y0, bVar.apiKey);
        this.c = bVar;
    }

    @Override // com.yandex.metrica.impl.ob.S2
    @NonNull
    public InterfaceC0264b1 a() {
        return this.b.b().a(this.c);
    }
}
