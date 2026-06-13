package com.yandex.metrica;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.yandex.metrica.IMetricaService;
import com.yandex.metrica.impl.ob.B1;
import com.yandex.metrica.impl.ob.C0869z1;
import com.yandex.metrica.impl.ob.Dm;
import com.yandex.metrica.impl.ob.E2;
import com.yandex.metrica.impl.ob.P0;

/* JADX INFO: loaded from: classes2.dex */
public class MetricaService extends Service {
    public static C0869z1 c;
    public final a a = new a();
    public final b b = new b();

    public class a implements e {
        public a() {
        }
    }

    public static class c extends Binder {
    }

    public static class d extends Binder {
    }

    public interface e {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        String action = intent.getAction();
        IBinder dVar = "com.yandex.metrica.ACTION_BIND_TO_LOCAL_SERVER".equals(action) ? new d() : "com.yandex.metrica.ACTION_C_BG_L".equals(action) ? new c() : this.b;
        c.a(intent);
        return dVar;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c.onConfigurationChanged(configuration);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        P0.a(getApplicationContext());
        Dm.a(getApplicationContext());
        C0869z1 c0869z1 = c;
        if (c0869z1 == null) {
            c = new C0869z1(new B1(getApplicationContext(), this.a));
        } else {
            c0869z1.a(this.a);
        }
        c.a();
        P0.i().a(new E2(c));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        c.b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        super.onRebind(intent);
        c.c(intent);
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        c.a(intent, i);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        c.a(intent, i, i2);
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        c.b(intent);
        String action = intent.getAction();
        if ("com.yandex.metrica.ACTION_BIND_TO_LOCAL_SERVER".equals(action)) {
            return false;
        }
        if ("com.yandex.metrica.ACTION_C_BG_L".equals(action)) {
            return true;
        }
        return !(intent.getData() == null);
    }

    public class b extends IMetricaService.a {
        @Override // com.yandex.metrica.IMetricaService
        public final void a(int i, Bundle bundle) {
            MetricaService.c.a(i, bundle);
        }

        @Override // com.yandex.metrica.IMetricaService
        public final void b(@NonNull Bundle bundle) {
            MetricaService.c.b(bundle);
        }

        @Override // com.yandex.metrica.IMetricaService
        public final void reportData(Bundle bundle) {
            MetricaService.c.reportData(bundle);
        }

        @Override // com.yandex.metrica.IMetricaService
        public final void a(@NonNull Bundle bundle) {
            MetricaService.c.a(bundle);
        }
    }
}
