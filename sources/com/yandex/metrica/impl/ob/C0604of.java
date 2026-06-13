package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.of, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0604of implements InterfaceC0629pf {

    @NonNull
    private final C0612on a;

    public C0604of() {
        this(new C0612on());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0629pf
    @NonNull
    public byte[] a(@NonNull C0252af c0252af, @NonNull C0556mh c0556mh) {
        byte[] bArrA = new byte[0];
        try {
            bArrA = V0.a(c0252af.b);
        } catch (Throwable unused) {
        }
        byte[] bArrA2 = this.a.a(c0252af.r).a(bArrA);
        return bArrA2 == null ? new byte[0] : bArrA2;
    }

    @VisibleForTesting
    public C0604of(@NonNull C0612on c0612on) {
        this.a = c0612on;
    }
}
