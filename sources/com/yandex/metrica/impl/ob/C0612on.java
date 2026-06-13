package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.on, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0612on {

    @NonNull
    private final Im<EnumC0637pn, InterfaceC0587nn> a;

    @NonNull
    private final Im<EnumC0490k1, InterfaceC0587nn> b;

    public C0612on() {
        this(new C0537ln(), new C0662qn(), new C0462in());
    }

    @NonNull
    public InterfaceC0587nn a(EnumC0637pn enumC0637pn) {
        return this.a.a(enumC0637pn);
    }

    public C0612on(@NonNull InterfaceC0587nn interfaceC0587nn, @NonNull InterfaceC0587nn interfaceC0587nn2, @NonNull InterfaceC0587nn interfaceC0587nn3) {
        Im<EnumC0637pn, InterfaceC0587nn> im = new Im<>(interfaceC0587nn);
        this.a = im;
        im.a(EnumC0637pn.NONE, interfaceC0587nn);
        im.a(EnumC0637pn.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER, interfaceC0587nn2);
        im.a(EnumC0637pn.AES_VALUE_ENCRYPTION, interfaceC0587nn3);
        Im<EnumC0490k1, InterfaceC0587nn> im2 = new Im<>(interfaceC0587nn);
        this.b = im2;
        im2.a(EnumC0490k1.EVENT_TYPE_IDENTITY, interfaceC0587nn3);
    }

    @NonNull
    public InterfaceC0587nn a(@NonNull C0489k0 c0489k0) {
        return this.b.a(EnumC0490k1.a(c0489k0.n()));
    }
}
