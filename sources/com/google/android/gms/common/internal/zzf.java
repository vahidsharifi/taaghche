package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import defpackage.o34;

/* JADX INFO: loaded from: classes.dex */
public final class zzf extends o34 {
    public final /* synthetic */ BaseGmsClient e;

    @Nullable
    public final IBinder zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public zzf(BaseGmsClient baseGmsClient, @Nullable int i, @Nullable IBinder iBinder, Bundle bundle) {
        super(baseGmsClient, i, bundle);
        this.e = baseGmsClient;
        this.zze = iBinder;
    }

    @Override // defpackage.o34
    public final void c(ConnectionResult connectionResult) {
        BaseGmsClient.BaseOnConnectionFailedListener baseOnConnectionFailedListener = this.e.A;
        if (baseOnConnectionFailedListener != null) {
            baseOnConnectionFailedListener.onConnectionFailed(connectionResult);
        }
        this.e.g(connectionResult);
    }

    @Override // defpackage.o34
    public final boolean d() {
        try {
            IBinder iBinder = this.zze;
            Preconditions.checkNotNull(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.e.e().equals(interfaceDescriptor)) {
                new StringBuilder(String.valueOf(this.e.e()).length() + 34 + String.valueOf(interfaceDescriptor).length());
                return false;
            }
            IInterface iInterfaceCreateServiceInterface = this.e.createServiceInterface(this.zze);
            if (iInterfaceCreateServiceInterface == null) {
                return false;
            }
            if (!BaseGmsClient.j(this.e, 2, 4, iInterfaceCreateServiceInterface) && !BaseGmsClient.j(this.e, 3, 4, iInterfaceCreateServiceInterface)) {
                return false;
            }
            BaseGmsClient baseGmsClient = this.e;
            baseGmsClient.E = null;
            Bundle connectionHint = baseGmsClient.getConnectionHint();
            BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks = this.e.z;
            if (baseConnectionCallbacks != null) {
                baseConnectionCallbacks.onConnected(connectionHint);
            }
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }
}
