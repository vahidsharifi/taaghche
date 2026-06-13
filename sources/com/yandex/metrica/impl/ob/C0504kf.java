package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0504kf implements InterfaceC0629pf, Ye {
    @Override // com.yandex.metrica.impl.ob.Ye
    public int a(@NonNull EnumC0637pn enumC0637pn) {
        return 2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0629pf
    @NonNull
    public byte[] a(@NonNull C0252af c0252af, @NonNull C0556mh c0556mh) {
        return TextUtils.isEmpty(c0252af.b) ? new byte[0] : Base64.decode(c0252af.b, 0);
    }
}
