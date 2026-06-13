package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityLte;
import com.yandex.metrica.DoNotInline;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(17)
@DoNotInline
public final class C0733tk implements InterfaceC0659qk<CellIdentityLte> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0659qk
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Integer b(CellIdentityLte cellIdentityLte) {
        return Integer.valueOf(cellIdentityLte.getMcc());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0659qk
    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Integer a(CellIdentityLte cellIdentityLte) {
        return Integer.valueOf(cellIdentityLte.getMnc());
    }
}
