package com.yandex.metrica.impl.ob;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import com.yandex.metrica.impl.ob.ResultReceiverC0564n0;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0316d1 extends InterfaceC0789w1, ResultReceiverC0564n0.a, Y0 {
    @NonNull
    @WorkerThread
    W0 a(@NonNull com.yandex.metrica.a aVar);

    @Nullable
    @AnyThread
    String a();

    @WorkerThread
    void a(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener);

    @WorkerThread
    void a(DeferredDeeplinkListener deferredDeeplinkListener);

    @WorkerThread
    void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener);

    @WorkerThread
    void a(IIdentifierCallback iIdentifierCallback, @NonNull List<String> list);

    @WorkerThread
    void a(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull com.yandex.metrica.b bVar);

    @Nullable
    @AnyThread
    String c();

    @WorkerThread
    void c(@NonNull com.yandex.metrica.a aVar);

    @Nullable
    @AnyThread
    C0714t1 d();
}
