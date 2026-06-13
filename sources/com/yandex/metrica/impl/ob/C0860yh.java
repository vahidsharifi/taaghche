package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.qy3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0860yh implements InterfaceC0447i7 {

    @NonNull
    private final qy3 a;

    public C0860yh(@NonNull qy3 qy3Var) {
        this.a = qy3Var;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0447i7
    public void a(@Nullable Throwable th, @NonNull C0347e7 c0347e7) {
        this.a.reportException(th == null ? "" : th.getClass().getName(), th);
    }
}
