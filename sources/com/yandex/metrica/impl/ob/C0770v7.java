package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0770v7 implements InterfaceC0425ha<C0621p7, byte[]> {

    @NonNull
    private final C0795w7<C0621p7> a;

    public C0770v7() {
        this(new C0795w7(new F7()));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0621p7 a(@NonNull byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public byte[] b(@NonNull C0621p7 c0621p7) {
        return this.a.a(c0621p7);
    }

    @VisibleForTesting
    public C0770v7(@NonNull C0795w7<C0621p7> c0795w7) {
        this.a = c0795w7;
    }

    @NonNull
    public byte[] a(@NonNull C0621p7 c0621p7) {
        return this.a.a(c0621p7);
    }
}
