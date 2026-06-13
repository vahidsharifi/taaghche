package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Jc extends Fd<Mc> {
    @VisibleForTesting
    public Jc(@NonNull Rc rc, @NonNull R2 r2) {
        super(rc, r2);
    }

    @Override // com.yandex.metrica.impl.ob.Fd
    @NonNull
    public String a() {
        return "fused";
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0775vc
    public boolean a(@NonNull Object obj) {
        Kc kc = ((Mc) obj).b;
        return kc != null && a(kc.c);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0775vc
    public boolean b(@NonNull Object obj) {
        return ((Mc) obj).a.a;
    }
}
