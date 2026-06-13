package com.yandex.metrica.impl.ob;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0290c1 {
    @NonNull
    C a();

    void a(@NonNull com.yandex.metrica.b bVar, @NonNull Y0 y0);

    @WorkerThread
    void a(@Nullable Map<String, Object> map);

    @NonNull
    InterfaceExecutorC0786vn b();

    @NonNull
    Handler c();

    @NonNull
    InterfaceC0601oc d();
}
