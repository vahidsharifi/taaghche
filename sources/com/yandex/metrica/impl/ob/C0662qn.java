package com.yandex.metrica.impl.ob;

import android.util.Base64;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0662qn implements InterfaceC0587nn {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0587nn
    public C0562mn a(C0489k0 c0489k0) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0587nn
    public byte[] a(byte[] bArr) {
        try {
            return Base64.decode(bArr, 0);
        } catch (Throwable unused) {
            return new byte[0];
        }
    }
}
