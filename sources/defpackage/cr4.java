package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.zzn;
import com.google.android.gms.common.internal.zzs;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class cr4 implements ServiceConnection, zzs {
    public final Map<ServiceConnection, ServiceConnection> a = new HashMap();
    public int b = 2;
    public boolean c;

    @Nullable
    public IBinder d;
    public final zzn e;
    public ComponentName f;
    public final /* synthetic */ gs4 g;

    public cr4(gs4 gs4Var, zzn zznVar) {
        this.g = gs4Var;
        this.e = zznVar;
    }

    public final void a(String str, @Nullable Executor executor) {
        this.b = 3;
        gs4 gs4Var = this.g;
        ConnectionTracker connectionTracker = gs4Var.i;
        Context context = gs4Var.f;
        boolean zZza = connectionTracker.zza(context, str, this.e.zzc(context), this, this.e.zza(), executor);
        this.c = zZza;
        if (zZza) {
            this.g.g.sendMessageDelayed(this.g.g.obtainMessage(1, this.e), this.g.k);
        } else {
            this.b = 2;
            try {
                gs4 gs4Var2 = this.g;
                gs4Var2.i.unbindService(gs4Var2.f, this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashMap, java.util.Map<android.content.ServiceConnection, android.content.ServiceConnection>] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.e) {
            this.g.g.removeMessages(1, this.e);
            this.d = iBinder;
            this.f = componentName;
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.b = 1;
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.HashMap, java.util.Map<android.content.ServiceConnection, android.content.ServiceConnection>] */
    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.e) {
            this.g.g.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.b = 2;
        }
    }
}
