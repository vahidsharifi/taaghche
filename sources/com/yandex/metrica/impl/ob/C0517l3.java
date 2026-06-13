package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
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
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0517l3 implements Y0 {

    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C0517l3 f = null;
    private static volatile boolean g = false;

    @NonNull
    private final Context a;

    @NonNull
    private final C0492k3 b;

    @NonNull
    private final FutureTask<InterfaceC0316d1> c;

    @NonNull
    private final InterfaceC0290c1 d;

    @NonNull
    private final C0736tn e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l3$a */
    public class a implements Callable<InterfaceC0316d1> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public InterfaceC0316d1 call() {
            return C0517l3.a(C0517l3.this);
        }
    }

    private C0517l3(@NonNull Context context, @NonNull C0492k3 c0492k3, @NonNull C0736tn c0736tn) {
        this(context, c0492k3, c0492k3.a(context, c0736tn), c0736tn);
    }

    @NonNull
    @AnyThread
    public static C0517l3 a(@NonNull Context context) {
        if (f == null) {
            synchronized (C0517l3.class) {
                if (f == null) {
                    f = new C0517l3(context.getApplicationContext(), new C0492k3(), Y.g().d());
                    C0517l3 c0517l3 = f;
                    c0517l3.e.b().execute(new RunnableC0542m3(c0517l3));
                }
            }
        }
        return f;
    }

    @AnyThread
    private static InterfaceC0789w1 f() {
        return i() ? f.g() : Y.g().f();
    }

    @NonNull
    @AnyThread
    private InterfaceC0316d1 g() {
        try {
            return this.c.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @AnyThread
    public static synchronized boolean h() {
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    @androidx.annotation.AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized boolean i() {
        /*
            java.lang.Class<com.yandex.metrica.impl.ob.l3> r0 = com.yandex.metrica.impl.ob.C0517l3.class
            monitor-enter(r0)
            com.yandex.metrica.impl.ob.l3 r1 = com.yandex.metrica.impl.ob.C0517l3.f     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L1f
            com.yandex.metrica.impl.ob.l3 r1 = com.yandex.metrica.impl.ob.C0517l3.f     // Catch: java.lang.Throwable -> L22
            java.util.concurrent.FutureTask<com.yandex.metrica.impl.ob.d1> r1 = r1.c     // Catch: java.lang.Throwable -> L22
            boolean r1 = r1.isDone()     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L1f
            com.yandex.metrica.impl.ob.l3 r1 = com.yandex.metrica.impl.ob.C0517l3.f     // Catch: java.lang.Throwable -> L22
            com.yandex.metrica.impl.ob.d1 r1 = r1.g()     // Catch: java.lang.Throwable -> L22
            com.yandex.metrica.impl.ob.t1 r1 = r1.d()     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L1f
            r1 = 1
            goto L20
        L1f:
            r1 = 0
        L20:
            monitor-exit(r0)
            return r1
        L22:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0517l3.i():boolean");
    }

    @AnyThread
    public static synchronized void j() {
        g = true;
    }

    @Nullable
    @AnyThread
    public static C0517l3 k() {
        return f;
    }

    @Nullable
    @WorkerThread
    public C0714t1 d() {
        return g().d();
    }

    @NonNull
    @AnyThread
    public InterfaceC0601oc e() {
        return this.d.d();
    }

    @WorkerThread
    public static void b(boolean z) {
        f().a(z);
    }

    @WorkerThread
    public static void c(boolean z) {
        f().setStatisticsSending(z);
    }

    @VisibleForTesting
    public C0517l3(@NonNull Context context, @NonNull C0492k3 c0492k3, @NonNull InterfaceC0290c1 interfaceC0290c1, @NonNull C0736tn c0736tn) {
        this.a = context;
        this.b = c0492k3;
        this.d = interfaceC0290c1;
        this.e = c0736tn;
        FutureTask<InterfaceC0316d1> futureTask = new FutureTask<>(new a());
        this.c = futureTask;
        c0736tn.b().execute(futureTask);
    }

    @AnyThread
    public void b(@NonNull com.yandex.metrica.b bVar) {
        this.d.a(bVar, this);
    }

    @WorkerThread
    public void c(@NonNull com.yandex.metrica.a aVar) {
        g().c(aVar);
    }

    @WorkerThread
    public void b(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull com.yandex.metrica.b bVar) {
        g().a(yandexMetricaConfig, bVar);
    }

    @Nullable
    @AnyThread
    public String c() {
        return g().c();
    }

    @WorkerThread
    public void b(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        g().a(appMetricaDeviceIDListener);
    }

    @Override // com.yandex.metrica.impl.ob.Y0
    @NonNull
    public X0 b() {
        return g().b();
    }

    @WorkerThread
    public static void a(@Nullable Location location) {
        f().a(location);
    }

    @WorkerThread
    public static void a(boolean z) {
        f().b(z);
    }

    @WorkerThread
    public static void a(String str, String str2) {
        f().c(str, str2);
    }

    @WorkerThread
    public static void a(@Nullable String str) {
        f().setUserProfileID(str);
    }

    @WorkerThread
    public void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        g().a(deferredDeeplinkParametersListener);
    }

    @WorkerThread
    public void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        g().a(deferredDeeplinkListener);
    }

    @NonNull
    @WorkerThread
    public W0 a(@NonNull com.yandex.metrica.a aVar) {
        return g().a(aVar);
    }

    @Nullable
    @AnyThread
    public String a() {
        return g().a();
    }

    @WorkerThread
    public void a(@NonNull IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        g().a(iIdentifierCallback, list);
    }

    @WorkerThread
    public void a(@Nullable Map<String, Object> map) {
        this.d.a(map);
    }

    public static InterfaceC0316d1 a(C0517l3 c0517l3) {
        return c0517l3.b.a(c0517l3.a, c0517l3.d);
    }
}
