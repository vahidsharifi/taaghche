package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class F5 extends AbstractC0693s5 {
    private final C0395g5<AbstractC0693s5, C0369f4> b;

    public F5(C0369f4 c0369f4) {
        super(c0369f4);
        this.b = new C0395g5<>(new C0345e5(c0369f4), c0369f4);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        return this.b.a(c0489k0);
    }
}
