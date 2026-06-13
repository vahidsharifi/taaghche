package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: classes2.dex */
public final class P9 extends O9<C0406gg> {
    @Override // com.yandex.metrica.impl.ob.Z9
    public Object a() {
        return new C0406gg();
    }

    @Override // com.yandex.metrica.impl.ob.Z9
    public Object a(byte[] bArr) {
        C0406gg c0406gg = (C0406gg) AbstractC0339e.a(new C0406gg(), bArr);
        defpackage.kb.e(c0406gg, "ClidsInfoProto.ClidsInfo.parseFrom(data)");
        return c0406gg;
    }
}
