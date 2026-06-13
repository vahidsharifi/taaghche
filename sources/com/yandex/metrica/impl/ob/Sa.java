package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
class Sa implements InterfaceC0876z8 {

    @NonNull
    private final InterfaceC0876z8 a;

    public Sa(@NonNull Context context, @NonNull E8 e8, @NonNull InterfaceC0876z8 interfaceC0876z8) {
        this.a = interfaceC0876z8;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0876z8
    public void a(@NonNull String str, @NonNull byte[] bArr) {
        this.a.a(str, bArr);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0876z8
    public void b(@NonNull String str) {
        this.a.b(str);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0876z8
    public byte[] a(@NonNull String str) {
        return this.a.a(str);
    }
}
