package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0427hc;
import com.yandex.metrica.impl.ob.C0465j1;
import defpackage.qy3;
import defpackage.uy3;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@AnyThread
public class C0467j3 implements InterfaceC0290c1 {

    @NonNull
    private final Context a;

    @NonNull
    private final Handler b;

    @NonNull
    private final Z c;

    @NonNull
    private final C0427hc d;

    @NonNull
    private final InterfaceExecutorC0786vn e;

    @NonNull
    private final C f;

    @Nullable
    private volatile P1 g;

    @Nullable
    private AbstractC0397g7 h;

    @NonNull
    private final qy3 i;

    @NonNull
    private final C0640q1 j;
    private boolean k;

    public C0467j3(@NonNull Context context, @NonNull C0736tn c0736tn) {
        this(context.getApplicationContext(), c0736tn.b(), c0736tn.a());
    }

    private void e() {
        if (!C0465j1.a("com.yandex.metrica.CounterConfiguration")) {
            throw new C0465j1.a("\nClass com.yandex.metrica.CounterConfiguration isn't found.\nPerhaps this is due to obfuscation.\nIf you build your application with ProGuard,\nyou need to keep the Metrica for Apps.\nPlease try to use the following lines of code:\n##########################################\n-keep class com.yandex.metrica.** { *; }\n-dontwarn com.yandex.metrica.**\n##########################################");
        }
        ((C0761un) this.e).execute(new Hm(this.a));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    public synchronized void a(@NonNull com.yandex.metrica.b bVar, @NonNull Y0 y0) {
        if (!this.k) {
            Boolean bool = bVar.crashReporting;
            Boolean bool2 = Boolean.TRUE;
            if (bool == null) {
                bool = bool2;
            }
            if (bool.booleanValue() && this.g == null) {
                C0860yh c0860yh = new C0860yh(this.i);
                C0496k7 c0496k7 = new C0496k7(this.a, new S2(y0, "20799a27-fa80-4b36-b2db-0f8141f24180"), new C0393g3(this), (uy3) null);
                C0496k7 c0496k72 = new C0496k7(this.a, new S2(y0, "0e5e9c33-f8c3-4568-86c5-2e4f57523f72"), new C0418h3(this), (uy3) null);
                if (this.h == null) {
                    this.h = new C0496k7(this.a, new C0664r1(y0, bVar), new C0443i3(this), bVar.l);
                }
                this.g = new P1(Thread.getDefaultUncaughtExceptionHandler(), Arrays.asList(c0860yh, c0496k7, c0496k72, this.h), Y.g().j(), new C3(), new E3());
                Thread.setDefaultUncaughtExceptionHandler(this.g);
            }
            Boolean bool3 = bVar.appOpenTrackingEnabled;
            if (bool3 != null) {
                bool2 = bool3;
            }
            if (bool2.booleanValue()) {
                this.f.a();
            }
            this.k = true;
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    @NonNull
    public InterfaceExecutorC0786vn b() {
        return this.e;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    @NonNull
    public Handler c() {
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    @NonNull
    public InterfaceC0601oc d() {
        return this.d;
    }

    private C0467j3(@NonNull Context context, @NonNull C0761un c0761un, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(context, new C0427hc(new C0427hc.c(), new C0427hc.e(), new C0427hc.e(), c0761un, "Client"), c0761un, new Z(), new C(interfaceExecutorC0786vn), new Ah(), new C0640q1());
    }

    @VisibleForTesting
    public C0467j3(@NonNull Context context, @NonNull C0427hc c0427hc, @NonNull C0761un c0761un, @NonNull Z z, @NonNull C c, @NonNull Ah ah, @NonNull C0640q1 c0640q1) {
        this.k = false;
        this.a = context;
        this.e = c0761un;
        this.f = c;
        this.j = c0640q1;
        Dm.a(context);
        B2.b();
        this.d = c0427hc;
        c0427hc.c(context);
        this.b = c0761un.a();
        this.c = z;
        z.a();
        this.i = ah.a(context);
        e();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    public void a(@Nullable Map<String, Object> map) {
        this.j.a(map);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0290c1
    @NonNull
    public C a() {
        return this.f;
    }
}
