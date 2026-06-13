package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.MainThread;
import defpackage.b7;
import defpackage.eg4;
import defpackage.jt0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzez implements ServiceConnection {
    public final String a;
    public final /* synthetic */ zzfa b;

    public zzez(zzfa zzfaVar, String str) {
        this.b = zzfaVar;
        this.a = str;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            b7.c(this.b.a, "Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.zzbr zzbrVarZzb = com.google.android.gms.internal.measurement.zzbq.zzb(iBinder);
            if (zzbrVarZzb == null) {
                this.b.a.zzay().zzk().zza("Install Referrer Service implementation was not found");
            } else {
                this.b.a.zzay().zzj().zza("Install Referrer Service connected");
                this.b.a.zzaz().zzp(new eg4(this, zzbrVarZzb, this));
            }
        } catch (RuntimeException e) {
            this.b.a.zzay().zzk().zzb("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        jt0.b(this.b.a, "Install Referrer Service disconnected");
    }
}
