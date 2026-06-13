package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0795w7<T> {

    @NonNull
    private final InterfaceC0425ha<T, ? extends AbstractC0339e> a;

    public C0795w7(@NonNull InterfaceC0425ha<T, ? extends AbstractC0339e> interfaceC0425ha) {
        this.a = interfaceC0425ha;
    }

    @NonNull
    public byte[] a(@NonNull T t) {
        return AbstractC0339e.a(this.a.b(t));
    }
}
