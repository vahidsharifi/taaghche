package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfb {
    public final zza a;

    public interface zza {
        void doStartService(Context context, Intent intent);
    }

    public zzfb(zza zzaVar) {
        Preconditions.checkNotNull(zzaVar);
        this.a = zzaVar;
    }

    @MainThread
    public final void zza(Context context, Intent intent) {
        zzfs zzfsVarZzp = zzfs.zzp(context, null, null);
        zzei zzeiVarZzay = zzfsVarZzp.zzay();
        if (intent == null) {
            zzeiVarZzay.zzk().zza("Receiver called with null intent");
            return;
        }
        zzfsVarZzp.zzaw();
        String action = intent.getAction();
        zzeiVarZzay.zzj().zzb("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                zzeiVarZzay.zzk().zza("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            zzeiVarZzay.zzj().zza("Starting wakeful intent.");
            this.a.doStartService(context, className);
        }
    }
}
