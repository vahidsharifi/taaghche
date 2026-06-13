package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityLte;
import com.yandex.metrica.DoNotInline;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ik, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(28)
@DoNotInline
public final class C0459ik {
    public static final C0459ik a = new C0459ik();

    private C0459ik() {
    }

    public static final int a(CellIdentityLte cellIdentityLte) {
        return cellIdentityLte.getBandwidth();
    }
}
