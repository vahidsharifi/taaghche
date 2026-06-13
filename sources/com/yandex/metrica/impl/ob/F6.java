package com.yandex.metrica.impl.ob;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.yandex.metrica.ConfigurationService;

/* JADX INFO: loaded from: classes2.dex */
public class F6 implements H6, E6 {

    @NonNull
    private final Context a;

    @Nullable
    private final AlarmManager b;

    @NonNull
    private Rm c;

    public F6(@NonNull Context context) {
        this(context, (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM), new Qm());
    }

    public static PendingIntent a(F6 f6, Context context) {
        f6.getClass();
        try {
            return PendingIntent.getService(context, 7695435, new Intent(context, (Class<?>) ConfigurationService.class).setAction("com.yandex.metrica.configuration.ACTION_SCHEDULED_START"), U2.a(23) ? 201326592 : 134217728);
        } catch (Throwable unused) {
            return null;
        }
    }

    @VisibleForTesting
    public F6(@NonNull Context context, @Nullable AlarmManager alarmManager, @NonNull Rm rm) {
        this.a = context;
        this.b = alarmManager;
        this.c = rm;
    }

    @Override // com.yandex.metrica.impl.ob.H6
    public void a(long j, boolean z) {
        AlarmManager alarmManager = this.b;
        if (alarmManager != null) {
            try {
                PendingIntent pendingIntentA = a(this, this.a);
                if (pendingIntentA != null) {
                    alarmManager.set(3, this.c.c() + j, pendingIntentA);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.H6
    public void a() {
        AlarmManager alarmManager = this.b;
        if (alarmManager != null) {
            try {
                PendingIntent pendingIntentA = a(this, this.a);
                if (pendingIntentA != null) {
                    alarmManager.cancel(pendingIntentA);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.E6
    public void a(@NonNull Bundle bundle) {
        try {
            this.a.startService(new Intent().setComponent(new ComponentName(this.a.getPackageName(), ConfigurationService.class.getName())).setAction("com.yandex.metrica.configuration.ACTION_INIT").putExtras(bundle));
        } catch (Throwable unused) {
        }
    }
}
