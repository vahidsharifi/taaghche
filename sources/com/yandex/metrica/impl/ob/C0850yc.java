package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0850yc implements InterfaceC0676rd {

    @NonNull
    private final Rm a;

    @NonNull
    private final Rc b;

    @VisibleForTesting
    public C0850yc(@NonNull Rc rc, @NonNull Rm rm) {
        this.b = rc;
        this.a = rm;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0676rd
    public void a() {
        this.b.a(this.a.b());
    }
}
