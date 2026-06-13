package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0469j5 extends AbstractC0420h5 {
    public C0469j5(Z3 z3) {
        super(z3);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0420h5
    public boolean a(@NonNull C0489k0 c0489k0, @NonNull H4 h4) {
        Bundle bundleK = c0489k0.k();
        a().a(bundleK != null ? (C0366f1) bundleK.getParcelable("com.yandex.metrica.impl.IdentifiersData") : null);
        return false;
    }
}
