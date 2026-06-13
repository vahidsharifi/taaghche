package com.yandex.metrica.impl.ob;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.yandex.metrica.impl.ob.Ig;
import defpackage.ad0;

/* JADX INFO: loaded from: classes2.dex */
public class Vg implements Pg {

    @NonNull
    private final InstallReferrerClient a;

    @NonNull
    private final InterfaceExecutorC0786vn b;

    public class a implements InstallReferrerStateListener {
        public final /* synthetic */ InterfaceC0254ah a;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vg$a$a, reason: collision with other inner class name */
        public class RunnableC0120a implements Runnable {
            public final /* synthetic */ Ig a;

            public RunnableC0120a(Ig ig) {
                this.a = ig;
            }

            @Override // java.lang.Runnable
            @WorkerThread
            public void run() {
                a.this.a.a(this.a);
            }
        }

        public a(InterfaceC0254ah interfaceC0254ah) {
            this.a = interfaceC0254ah;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        @MainThread
        public void onInstallReferrerServiceDisconnected() {
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        @MainThread
        public void onInstallReferrerSetupFinished(int i) {
            if (i == 0) {
                try {
                    ReferrerDetails installReferrer = Vg.this.a.getInstallReferrer();
                    Ig ig = new Ig(installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), installReferrer.getInstallBeginTimestampSeconds(), Ig.a.GP);
                    ((C0761un) Vg.this.b).execute(new RunnableC0120a(ig));
                } catch (Throwable th) {
                    Vg.a(Vg.this, this.a, th);
                }
            } else {
                Vg.a(Vg.this, this.a, new IllegalStateException(ad0.d("Referrer check failed with error ", i)));
            }
            try {
                Vg.this.a.endConnection();
            } catch (Throwable unused) {
            }
        }
    }

    @VisibleForTesting
    public Vg(@NonNull InstallReferrerClient installReferrerClient, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this.a = installReferrerClient;
        this.b = interfaceExecutorC0786vn;
    }

    @Override // com.yandex.metrica.impl.ob.Pg
    public void a(@NonNull InterfaceC0254ah interfaceC0254ah) {
        this.a.startConnection(new a(interfaceC0254ah));
    }

    public static void a(Vg vg, InterfaceC0254ah interfaceC0254ah, Throwable th) {
        ((C0761un) vg.b).execute(new Wg(vg, interfaceC0254ah, th));
    }
}
