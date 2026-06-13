package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0567n3 implements InterfaceC0316d1 {
    private static final EnumMap<IIdentifierCallback.Reason, AppMetricaDeviceIDListener.Reason> n;

    @NonNull
    private final Context a;

    @NonNull
    private final I9 b;

    @NonNull
    private final Li c;

    @NonNull
    private final Gg d;

    @NonNull
    private final U3 e;

    @NonNull
    private final C0516l2 f;

    @NonNull
    private final C0566n2 g;

    @NonNull
    private final C0738u0 h;

    @NonNull
    private final C0326db i;

    @NonNull
    private final C j;

    @NonNull
    private final I2 k;

    @Nullable
    private volatile C0714t1 l;

    @Nullable
    private IIdentifierCallback m;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n3$a */
    public class a implements IIdentifierCallback {
        public final /* synthetic */ AppMetricaDeviceIDListener a;

        public a(AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
            this.a = appMetricaDeviceIDListener;
        }

        @Override // com.yandex.metrica.IIdentifierCallback
        public void onReceive(Map<String, String> map) {
            C0567n3.a(C0567n3.this, (IIdentifierCallback) null);
            this.a.onLoaded(map.get("appmetrica_device_id_hash"));
        }

        @Override // com.yandex.metrica.IIdentifierCallback
        public void onRequestError(IIdentifierCallback.Reason reason) {
            C0567n3.a(C0567n3.this, (IIdentifierCallback) null);
            this.a.onError((AppMetricaDeviceIDListener.Reason) C0567n3.n.get(reason));
        }
    }

    static {
        EnumMap<IIdentifierCallback.Reason, AppMetricaDeviceIDListener.Reason> enumMap = new EnumMap<>(IIdentifierCallback.Reason.class);
        n = enumMap;
        enumMap.put(IIdentifierCallback.Reason.UNKNOWN, AppMetricaDeviceIDListener.Reason.UNKNOWN);
        enumMap.put(IIdentifierCallback.Reason.INVALID_RESPONSE, AppMetricaDeviceIDListener.Reason.INVALID_RESPONSE);
        enumMap.put(IIdentifierCallback.Reason.NETWORK, AppMetricaDeviceIDListener.Reason.NETWORK);
    }

    @WorkerThread
    public C0567n3(@NonNull Context context, @NonNull InterfaceC0290c1 interfaceC0290c1) {
        this(context.getApplicationContext(), interfaceC0290c1, new I9(Ta.a(context.getApplicationContext()).c()));
    }

    public static /* synthetic */ IIdentifierCallback a(C0567n3 c0567n3, IIdentifierCallback iIdentifierCallback) {
        c0567n3.m = null;
        return null;
    }

    @Override // com.yandex.metrica.impl.ob.Y0
    @NonNull
    @AnyThread
    public X0 b() {
        return this.f;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @WorkerThread
    public void c(@NonNull com.yandex.metrica.a aVar) {
        this.f.c(aVar);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @Nullable
    @AnyThread
    public C0714t1 d() {
        return this.l;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    @WorkerThread
    public void setStatisticsSending(boolean z) {
        this.l.b().setStatisticsSending(z);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    @WorkerThread
    public void setUserProfileID(@Nullable String str) {
        this.l.b().setUserProfileID(str);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @WorkerThread
    public void a(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull com.yandex.metrica.b bVar) {
        this.i.a(this.a, this.c).a(yandexMetricaConfig, this.c.c());
        Lm lmB = Cm.b(bVar.apiKey);
        Am amA = Cm.a(bVar.apiKey);
        this.h.getClass();
        if (this.l != null) {
            if (lmB.c()) {
                lmB.c("Appmetrica already has been activated!");
                return;
            }
            return;
        }
        this.d.a();
        this.c.a(lmB);
        this.c.a(bVar.d);
        this.c.a(bVar.b);
        this.c.a(bVar.c);
        if (U2.a((Object) bVar.c)) {
            this.c.b("api");
        }
        this.e.b(bVar);
        this.g.a(bVar.locationTracking, bVar.statisticsSending, (Boolean) null);
        C0689s1 c0689s1A = this.f.a(bVar, false, this.b);
        this.l = new C0714t1(c0689s1A, new C0663r0(c0689s1A));
        this.j.a(this.l.a());
        this.k.a(c0689s1A);
        this.c.g();
        U2.a(bVar.apiKey);
        if (Boolean.TRUE.equals(bVar.logs)) {
            lmB.e();
            amA.e();
            Lm.g().e();
            Am.g().e();
            return;
        }
        lmB.d();
        amA.d();
        Lm.g().d();
        Am.g().d();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    @WorkerThread
    public void b(boolean z) {
        this.l.b().b(z);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @Nullable
    @AnyThread
    public String c() {
        return this.c.b();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    @WorkerThread
    public void c(String str, String str2) {
        this.l.b().c(str, str2);
    }

    @WorkerThread
    private C0567n3(@NonNull Context context, @NonNull InterfaceC0290c1 interfaceC0290c1, @NonNull I9 i9) {
        this(context, interfaceC0290c1, i9, new X(context), new C0592o3(), Y.g(), new C0326db());
    }

    @VisibleForTesting
    @WorkerThread
    public C0567n3(@NonNull Context context, @NonNull InterfaceC0290c1 interfaceC0290c1, @NonNull I9 i9, @NonNull X x, @NonNull C0592o3 c0592o3, @NonNull Y y, @NonNull C0326db c0326db) {
        this.a = context;
        this.b = i9;
        Handler handlerC = interfaceC0290c1.c();
        U3 u3A = c0592o3.a(context, c0592o3.a(handlerC, this));
        this.e = u3A;
        C0738u0 c0738u0F = y.f();
        this.h = c0738u0F;
        C0566n2 c0566n2A = c0592o3.a(u3A, context, interfaceC0290c1.b());
        this.g = c0566n2A;
        c0738u0F.a(c0566n2A);
        x.a(context);
        Li liA = c0592o3.a(context, c0566n2A, i9, handlerC);
        this.c = liA;
        this.j = interfaceC0290c1.a();
        this.i = c0326db;
        c0566n2A.a(liA);
        this.d = c0592o3.a(c0566n2A, i9, handlerC);
        this.f = c0592o3.a(context, u3A, c0566n2A, handlerC, liA);
        this.k = y.k();
    }

    @Override // com.yandex.metrica.impl.ob.ResultReceiverC0564n0.a
    @AnyThread
    public void a(int i, @NonNull Bundle bundle) {
        this.c.a(bundle, (Bi) null);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @WorkerThread
    public void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.d.a(deferredDeeplinkParametersListener);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @WorkerThread
    public void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        this.d.a(deferredDeeplinkListener);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @WorkerThread
    public void a(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        a aVar = new a(appMetricaDeviceIDListener);
        this.m = aVar;
        this.c.a(aVar, Collections.singletonList("appmetrica_device_id_hash"), this.e.a());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @NonNull
    @WorkerThread
    public W0 a(@NonNull com.yandex.metrica.a aVar) {
        return this.f.b(aVar);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @Nullable
    @AnyThread
    public String a() {
        return this.c.e();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0316d1
    @WorkerThread
    public void a(IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        this.c.a(iIdentifierCallback, list, this.e.a());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    @WorkerThread
    public void a(@Nullable Location location) {
        this.l.b().a(location);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    @WorkerThread
    public void a(boolean z) {
        this.l.b().a(z);
    }
}
