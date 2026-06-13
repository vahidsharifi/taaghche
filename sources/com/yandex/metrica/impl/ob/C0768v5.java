package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0768v5 extends AbstractC0693s5 {

    @NonNull
    private final J8 b;

    public C0768v5(@NonNull C0369f4 c0369f4) {
        this(c0369f4, c0369f4.w());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        C0369f4 c0369f4A = a();
        if (this.b.k()) {
            return false;
        }
        if (!this.b.l()) {
            c0369f4A.r().a(C0489k0.b(c0489k0));
        }
        this.b.a(true);
        return false;
    }

    @VisibleForTesting
    public C0768v5(@NonNull C0369f4 c0369f4, @NonNull J8 j8) {
        super(c0369f4);
        this.b = j8;
    }
}
