package com.yandex.metrica.impl.ob;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Rj implements InterfaceC0290c1 {

    @NonNull
    private final Handler a;

    @NonNull
    private final InterfaceExecutorC0786vn b;

    @NonNull
    private final InterfaceExecutorC0786vn c;

    @VisibleForTesting
    public Rj(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Handler handler, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn2, @NonNull Z z) {
        this.b = interfaceExecutorC0786vn;
        this.a = handler;
        this.c = interfaceExecutorC0786vn2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    @NonNull
    public C a() {
        return new C(this.c);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    public void a(@NonNull com.yandex.metrica.b bVar, @NonNull Y0 y0) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    public void a(@Nullable Map<String, Object> map) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    @NonNull
    public InterfaceExecutorC0786vn b() {
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    @NonNull
    public Handler c() {
        return this.a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    @NonNull
    public InterfaceC0601oc d() {
        return new C0452ic();
    }
}
