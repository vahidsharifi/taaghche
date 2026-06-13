package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0825xc extends Ec<Hc> {
    public C0825xc(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        super(interfaceExecutorC0786vn);
    }

    @Override // com.yandex.metrica.impl.ob.Ac
    public void a(@NonNull Runnable runnable, @NonNull Object obj) {
        Gc gc = ((Hc) obj).b;
        if (gc != null) {
            a(runnable, gc.a);
        }
    }
}
