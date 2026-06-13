package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.internal.cloudmessaging.zzf;
import com.google.android.gms.tasks.Task;
import defpackage.ig4;
import defpackage.js4;
import defpackage.tq4;
import defpackage.ur4;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class zze {

    @Nullable
    public static zze e;
    public final Context a;
    public final ScheduledExecutorService b;
    public ig4 c = new ig4(this);
    public int d = 1;

    @VisibleForTesting
    public zze(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
        this.a = context.getApplicationContext();
    }

    public static synchronized zze zza(Context context) {
        if (e == null) {
            e = new zze(context, com.google.android.gms.internal.cloudmessaging.zza.zza().zza(1, new NamedThreadFactory("MessengerIpcClient"), zzf.zzb));
        }
        return e;
    }

    public final synchronized <T> Task<T> a(ur4<T> ur4Var) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(String.valueOf(ur4Var).length() + 9);
        }
        if (!this.c.b(ur4Var)) {
            ig4 ig4Var = new ig4(this);
            this.c = ig4Var;
            ig4Var.b(ur4Var);
        }
        return ur4Var.b.getTask();
    }

    public final Task<Bundle> zzb(int i, Bundle bundle) {
        int i2;
        synchronized (this) {
            i2 = this.d;
            this.d = i2 + 1;
        }
        return a(new js4(i2, bundle));
    }

    public final Task<Void> zza(int i, Bundle bundle) {
        int i2;
        synchronized (this) {
            i2 = this.d;
            this.d = i2 + 1;
        }
        return a(new tq4(i2, bundle));
    }
}
