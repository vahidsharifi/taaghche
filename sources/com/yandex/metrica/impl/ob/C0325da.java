package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0356eg;
import com.yandex.metrica.impl.ob.H;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0325da implements InterfaceC0425ha<H, C0356eg.a> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0356eg.a b(@NonNull H h) {
        C0356eg.a aVar = new C0356eg.a();
        H.a aVar2 = h.a;
        if (aVar2 != null) {
            int iOrdinal = aVar2.ordinal();
            if (iOrdinal == 0) {
                aVar.b = 1;
            } else if (iOrdinal == 1) {
                aVar.b = 2;
            } else if (iOrdinal == 2) {
                aVar.b = 3;
            } else if (iOrdinal == 3) {
                aVar.b = 4;
            } else if (iOrdinal == 4) {
                aVar.b = 5;
            }
        }
        Boolean bool = h.b;
        if (bool != null) {
            if (bool.booleanValue()) {
                aVar.c = 1;
            } else {
                aVar.c = 0;
            }
        }
        return aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public H a(@NonNull C0356eg.a aVar) {
        H.a aVar2;
        int i = aVar.b;
        Boolean bool = null;
        if (i == 1) {
            aVar2 = H.a.ACTIVE;
        } else if (i == 2) {
            aVar2 = H.a.WORKING_SET;
        } else if (i == 3) {
            aVar2 = H.a.FREQUENT;
        } else if (i != 4) {
            aVar2 = i != 5 ? null : H.a.RESTRICTED;
        } else {
            aVar2 = H.a.RARE;
        }
        int i2 = aVar.c;
        if (i2 == 0) {
            bool = Boolean.FALSE;
        } else if (i2 == 1) {
            bool = Boolean.TRUE;
        }
        return new H(aVar2, bool);
    }
}
