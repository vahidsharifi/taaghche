package com.yandex.metrica.impl.ob;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0464j0 {

    @Nullable
    private final BroadcastReceiver a;
    private boolean b = false;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j0$a */
    public static class a {
        @NonNull
        public C0464j0 a(@Nullable BroadcastReceiver broadcastReceiver) {
            return new C0464j0(broadcastReceiver);
        }
    }

    public C0464j0(@Nullable BroadcastReceiver broadcastReceiver) {
        this.a = broadcastReceiver;
    }

    @Nullable
    public synchronized Intent a(@NonNull Context context, @NonNull IntentFilter intentFilter) {
        Intent intentRegisterReceiver;
        try {
            intentRegisterReceiver = context.registerReceiver(this.a, intentFilter);
            try {
                this.b = true;
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            intentRegisterReceiver = null;
        }
        return intentRegisterReceiver;
    }

    public synchronized void a(@NonNull Context context) {
        if (this.b) {
            try {
                context.unregisterReceiver(this.a);
                this.b = false;
            } catch (Throwable unused) {
            }
        }
    }
}
