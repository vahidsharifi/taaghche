package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: classes2.dex */
public final class Le extends D0<Oe> {
    @Override // com.yandex.metrica.impl.ob.D0
    public boolean a(Oe oe, Oe oe2) {
        Oe oe3 = oe;
        Oe oe4 = oe2;
        if (oe3.c) {
            if (oe4.c) {
                int iIntValue = a().a(oe3.e).intValue();
                Integer numA = a().a(oe4.e);
                defpackage.kb.e(numA, "priorities[oldData.source]");
                if (defpackage.kb.h(iIntValue, numA.intValue()) > 0) {
                }
            }
            return true;
        }
        return false;
    }
}
