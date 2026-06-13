package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellSignalStrengthLte;
import com.yandex.metrica.DoNotInline;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(29)
@DoNotInline
public final class C0484jk {
    public static final C0484jk a = new C0484jk();

    private C0484jk() {
    }

    public static final int a(CellSignalStrengthLte cellSignalStrengthLte) {
        return cellSignalStrengthLte.getRssi();
    }
}
