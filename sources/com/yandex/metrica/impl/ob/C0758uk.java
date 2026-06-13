package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityLte;
import com.yandex.metrica.DoNotInline;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.uk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(28)
@DoNotInline
public final class C0758uk implements InterfaceC0659qk<CellIdentityLte> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0659qk
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Integer b(CellIdentityLte cellIdentityLte) {
        return C0439i.b(cellIdentityLte.getMccString());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0659qk
    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Integer a(CellIdentityLte cellIdentityLte) {
        return C0439i.b(cellIdentityLte.getMncString());
    }
}
