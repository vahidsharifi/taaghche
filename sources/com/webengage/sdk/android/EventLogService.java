package com.webengage.sdk.android;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.google.firebase.messaging.Constants;
import com.webengage.sdk.android.actions.database.r;

/* JADX INFO: loaded from: classes2.dex */
public class EventLogService extends t0 {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g0.values().length];
            a = iArr;
            try {
                iArr[g0.e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // com.webengage.sdk.android.t0
    public void a(Intent intent) {
        g0 g0Var;
        if (intent != null) {
            try {
                Bundle extras = intent.getExtras();
                if (extras != null && (g0Var = (g0) extras.get(Constants.FirelogAnalytics.PARAM_TOPIC)) != null && a.a[g0Var.ordinal()] == 1) {
                    e0.a(getApplicationContext()).a(g0Var, extras.get("data"));
                }
            } catch (Exception e) {
                try {
                    e0.a(getApplicationContext()).a(g0.g, e);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.webengage.sdk.android.t0, android.app.Service
    public /* bridge */ /* synthetic */ IBinder onBind(Intent intent) {
        return super.onBind(intent);
    }

    @Override // com.webengage.sdk.android.t0, android.app.Service
    public /* bridge */ /* synthetic */ void onCreate() {
        super.onCreate();
    }

    @Override // com.webengage.sdk.android.t0, android.app.Service
    public void onDestroy() {
        r.c(true);
        super.onDestroy();
    }

    @Override // com.webengage.sdk.android.t0, android.app.Service
    public /* bridge */ /* synthetic */ void onRebind(Intent intent) {
        super.onRebind(intent);
    }

    @Override // com.webengage.sdk.android.t0, android.app.Service
    public /* bridge */ /* synthetic */ int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.webengage.sdk.android.t0, android.app.Service
    public /* bridge */ /* synthetic */ boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
