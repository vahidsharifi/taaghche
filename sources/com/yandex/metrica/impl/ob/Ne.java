package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class Ne implements InterfaceC0425ha<E0, Integer> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer b(@NonNull E0 e0) {
        int iOrdinal = e0.ordinal();
        if (iOrdinal == 1) {
            return 1;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? 0 : 2;
        }
        return 3;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public E0 a(@NonNull Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return E0.APP;
        }
        if (iIntValue == 2) {
            return E0.RETAIL;
        }
        if (iIntValue != 3) {
            return E0.UNDEFINED;
        }
        return E0.SATELLITE;
    }
}
