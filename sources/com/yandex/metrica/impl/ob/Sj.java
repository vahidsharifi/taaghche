package com.yandex.metrica.impl.ob;

import android.location.Location;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Sj implements InterfaceC0316d1 {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @NonNull
    public W0 a(@NonNull com.yandex.metrica.a aVar) {
        return new Pj();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @Nullable
    public String a() {
        return null;
    }

    @Override // com.yandex.metrica.impl.ob.ResultReceiverC0564n0.a
    public void a(int i, @NonNull Bundle bundle) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void a(@Nullable Location location) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    public void a(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    public void a(DeferredDeeplinkListener deferredDeeplinkListener) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    public void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    public void a(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull com.yandex.metrica.b bVar) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void a(boolean z) {
    }

    @Override // com.yandex.metrica.impl.ob.Y0
    @NonNull
    public X0 b() {
        return new Qj();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void b(boolean z) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @Nullable
    public String c() {
        return null;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    public void c(@NonNull com.yandex.metrica.a aVar) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void c(String str, String str2) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @Nullable
    public C0714t1 d() {
        return new C0714t1(new Nj());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void setStatisticsSending(boolean z) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void setUserProfileID(@Nullable String str) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    public void a(IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        iIdentifierCallback.onRequestError(IIdentifierCallback.Reason.UNKNOWN);
    }
}
