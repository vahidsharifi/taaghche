package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0818x5 extends AbstractC0693s5 {

    @NonNull
    private final J8 b;

    public C0818x5(@NonNull C0369f4 c0369f4) {
        super(c0369f4);
        this.b = c0369f4.w();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        C0369f4 c0369f4A = a();
        c0369f4A.e().toString();
        if (!this.b.k() || !c0369f4A.A()) {
            return false;
        }
        c0369f4A.r().d(C0489k0.a(c0489k0, c0369f4A));
        return false;
    }
}
