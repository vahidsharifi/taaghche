package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Ec<T> implements Ac<T> {

    @NonNull
    private InterfaceExecutorC0786vn a;

    @Nullable
    private volatile Runnable b;

    public Ec(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this.a = interfaceExecutorC0786vn;
    }

    public void a(@NonNull Runnable runnable, long j) {
        ((C0761un) this.a).a(runnable, j, TimeUnit.SECONDS);
        this.b = runnable;
    }

    @Override // com.yandex.metrica.impl.ob.Ac
    public void a() {
        Runnable runnable = this.b;
        if (runnable != null) {
            ((C0761un) this.a).a(runnable);
            this.b = null;
        }
    }
}
