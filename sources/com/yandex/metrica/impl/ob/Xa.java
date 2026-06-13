package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.th3;

/* JADX INFO: loaded from: classes2.dex */
public class Xa implements InterfaceC0376fb {

    @NonNull
    private final Km a;

    public Xa(@NonNull Km km) {
        this.a = km;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0376fb
    public long a(@NonNull G9 g9) {
        return g9.a(new Be(th3.a("LAST_ACTIVATION_DIAGNOSTICS_SENT_TIME_", ((Gm) this.a).b()), null).a(), Long.MAX_VALUE);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0376fb
    public void a(@NonNull G9 g9, long j) {
    }
}
