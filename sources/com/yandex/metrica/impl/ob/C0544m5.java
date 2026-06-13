package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0544m5 extends AbstractC0693s5 {

    @NonNull
    private final J8 b;

    @NonNull
    private final Om c;

    public C0544m5(@NonNull C0369f4 c0369f4) {
        this(c0369f4, c0369f4.w(), Om.c());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        C0369f4 c0369f4A = a();
        if (this.b.k() || this.b.l()) {
            return false;
        }
        if (c0369f4A.m().Q()) {
            this.c.b();
        }
        a().j().a();
        return false;
    }

    @VisibleForTesting
    public C0544m5(@NonNull C0369f4 c0369f4, @NonNull J8 j8, @NonNull Om om) {
        super(c0369f4);
        this.b = j8;
        this.c = om;
    }
}
