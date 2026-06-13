package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0494k5 extends AbstractC0420h5 {
    public C0494k5(Z3 z3) {
        super(z3);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0420h5
    public boolean a(@NonNull C0489k0 c0489k0, @NonNull H4 h4) {
        Bundle bundleK = c0489k0.k();
        a().a(bundleK != null ? (ResultReceiver) bundleK.getParcelable("com.yandex.metrica.impl.referrer.common.ReferrerResultReceiver") : null);
        return false;
    }
}
