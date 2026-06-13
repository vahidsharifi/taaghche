package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0579nf implements InterfaceC0629pf {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0629pf
    @NonNull
    public byte[] a(@NonNull C0252af c0252af, @NonNull C0556mh c0556mh) {
        return !TextUtils.isEmpty(c0252af.b) ? O2.c(c0252af.b) : new byte[0];
    }
}
