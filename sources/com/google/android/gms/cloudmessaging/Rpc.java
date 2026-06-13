package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Messenger;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import defpackage.cu4;
import defpackage.ia3;
import defpackage.ut4;
import defpackage.xs4;
import java.io.IOException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class Rpc {
    public static int h;
    public static PendingIntent i;
    public final Context b;
    public final zzr c;
    public final ScheduledThreadPoolExecutor d;
    public Messenger f;
    public zza g;
    public final SimpleArrayMap<String, TaskCompletionSource<Bundle>> a = new SimpleArrayMap<>();
    public Messenger e = new Messenger(new ut4(this, Looper.getMainLooper()));

    public Rpc(@NonNull Context context) {
        this.b = context;
        this.c = new zzr(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.d = scheduledThreadPoolExecutor;
    }

    public final void a(String str, @Nullable Bundle bundle) {
        synchronized (this.a) {
            TaskCompletionSource<Bundle> taskCompletionSourceRemove = this.a.remove(str);
            if (taskCompletionSourceRemove != null) {
                taskCompletionSourceRemove.setResult(bundle);
                return;
            }
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                "Missing callback for ".concat(strValueOf);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd  */
    @androidx.annotation.AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.tasks.Task<android.os.Bundle> b(android.os.Bundle r8) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cloudmessaging.Rpc.b(android.os.Bundle):com.google.android.gms.tasks.Task");
    }

    @NonNull
    public Task<Bundle> send(@NonNull Bundle bundle) {
        if (this.c.zzb() >= 12000000) {
            return zze.zza(this.b).zzb(1, bundle).continueWith(cu4.a, ia3.d);
        }
        return !(this.c.zza() != 0) ? Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE")) : b(bundle).continueWithTask(cu4.a, new xs4(this, bundle));
    }
}
