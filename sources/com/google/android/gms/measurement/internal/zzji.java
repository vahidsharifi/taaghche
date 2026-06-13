package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.cn4;
import defpackage.dn4;
import defpackage.en4;
import defpackage.fn4;
import defpackage.mh4;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class zzji implements ServiceConnection, BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    public volatile boolean a;
    public volatile zzee b;
    public final /* synthetic */ zzjj c;

    public zzji(zzjj zzjjVar) {
        this.c = zzjjVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    @MainThread
    public final void onConnected(Bundle bundle) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                Preconditions.checkNotNull(this.b);
                this.c.a.zzaz().zzp(new mh4(this, this.b.getService(), 1));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.b = null;
                this.a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    @MainThread
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        int i;
        Preconditions.checkMainThread("MeasurementServiceConnection.onConnectionFailed");
        zzei zzeiVarZzl = this.c.a.zzl();
        if (zzeiVarZzl != null) {
            zzeiVarZzl.zzk().zzb("Service connection failed", connectionResult);
        }
        synchronized (this) {
            i = 0;
            this.a = false;
            this.b = null;
        }
        this.c.a.zzaz().zzp(new fn4(this, i));
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    @MainThread
    public final void onConnectionSuspended(int i) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onConnectionSuspended");
        this.c.a.zzay().zzc().zza("Service connection suspended");
        this.c.a.zzaz().zzp(new en4(this));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.a = false;
                this.c.a.zzay().zzd().zza("Service connected with null binder");
                return;
            }
            zzdz zzdxVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    zzdxVar = iInterfaceQueryLocalInterface instanceof zzdz ? (zzdz) iInterfaceQueryLocalInterface : new zzdx(iBinder);
                    this.c.a.zzay().zzj().zza("Bound to IMeasurementService interface");
                } else {
                    this.c.a.zzay().zzd().zzb("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.c.a.zzay().zzd().zza("Service connect failed to get IMeasurementService");
            }
            if (zzdxVar == null) {
                this.a = false;
                try {
                    ConnectionTracker.getInstance().unbindService(this.c.a.zzau(), this.c.c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.c.a.zzaz().zzp(new cn4(this, zzdxVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onServiceDisconnected");
        this.c.a.zzay().zzc().zza("Service disconnected");
        this.c.a.zzaz().zzp(new dn4(this, componentName, 0));
    }

    @WorkerThread
    public final void zzb(Intent intent) {
        this.c.zzg();
        Context contextZzau = this.c.a.zzau();
        ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
        synchronized (this) {
            if (this.a) {
                this.c.a.zzay().zzj().zza("Connection attempt already in progress");
                return;
            }
            this.c.a.zzay().zzj().zza("Using local app measurement service");
            this.a = true;
            connectionTracker.bindService(contextZzau, intent, this.c.c, TsExtractor.TS_STREAM_TYPE_AC3);
        }
    }

    @WorkerThread
    public final void zzc() {
        this.c.zzg();
        Context contextZzau = this.c.a.zzau();
        synchronized (this) {
            if (this.a) {
                this.c.a.zzay().zzj().zza("Connection attempt already in progress");
                return;
            }
            if (this.b != null && (this.b.isConnecting() || this.b.isConnected())) {
                this.c.a.zzay().zzj().zza("Already awaiting connection attempt");
                return;
            }
            this.b = new zzee(contextZzau, Looper.getMainLooper(), this, this);
            this.c.a.zzay().zzj().zza("Connecting to remote service");
            this.a = true;
            Preconditions.checkNotNull(this.b);
            this.b.checkAvailabilityAndConnect();
        }
    }

    @WorkerThread
    public final void zzd() {
        if (this.b != null && (this.b.isConnected() || this.b.isConnecting())) {
            this.b.disconnect();
        }
        this.b = null;
    }
}
