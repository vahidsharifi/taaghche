package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class zze implements ServiceConnection {
    public final int a;
    public final /* synthetic */ BaseGmsClient b;

    public zze(BaseGmsClient baseGmsClient, int i) {
        this.b = baseGmsClient;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        BaseGmsClient baseGmsClient = this.b;
        if (iBinder == null) {
            BaseGmsClient.i(baseGmsClient);
            return;
        }
        synchronized (baseGmsClient.n) {
            BaseGmsClient baseGmsClient2 = this.b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            baseGmsClient2.o = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGmsServiceBroker)) ? new f(iBinder) : (IGmsServiceBroker) iInterfaceQueryLocalInterface;
        }
        BaseGmsClient baseGmsClient3 = this.b;
        int i = this.a;
        g gVar = baseGmsClient3.l;
        gVar.sendMessage(gVar.obtainMessage(7, i, -1, new zzg(baseGmsClient3, 0, null)));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        BaseGmsClient baseGmsClient;
        synchronized (this.b.n) {
            baseGmsClient = this.b;
            baseGmsClient.o = null;
        }
        g gVar = baseGmsClient.l;
        gVar.sendMessage(gVar.obtainMessage(6, this.a, 1));
    }
}
