package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class Lc extends Ec<Mc> {
    public Lc(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        super(interfaceExecutorC0786vn);
    }

    @Override // com.yandex.metrica.impl.ob.Ac
    public void a(@NonNull Runnable runnable, @NonNull Object obj) {
        Kc kc = ((Mc) obj).b;
        if (kc != null) {
            a(runnable, kc.b);
        }
    }
}
