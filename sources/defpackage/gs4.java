package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzn;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.internal.common.zzi;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class gs4 extends GmsClientSupervisor {
    public final HashMap<zzn, cr4> e = new HashMap<>();
    public final Context f;
    public volatile zzi g;
    public final vr4 h;
    public final ConnectionTracker i;
    public final long j;
    public final long k;

    public gs4(Context context, Looper looper) {
        vr4 vr4Var = new vr4(this);
        this.h = vr4Var;
        this.f = context.getApplicationContext();
        this.g = new zzi(looper, vr4Var);
        this.i = ConnectionTracker.getInstance();
        this.j = 5000L;
        this.k = 300000L;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.HashMap, java.util.Map<android.content.ServiceConnection, android.content.ServiceConnection>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.HashMap, java.util.Map<android.content.ServiceConnection, android.content.ServiceConnection>] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.HashMap, java.util.Map<android.content.ServiceConnection, android.content.ServiceConnection>] */
    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final void a(zzn zznVar, ServiceConnection serviceConnection) {
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.e) {
            cr4 cr4Var = this.e.get(zznVar);
            if (cr4Var == null) {
                String string = zznVar.toString();
                StringBuilder sb = new StringBuilder(string.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            if (!cr4Var.a.containsKey(serviceConnection)) {
                String string2 = zznVar.toString();
                StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(string2);
                throw new IllegalStateException(sb2.toString());
            }
            cr4Var.a.remove(serviceConnection);
            if (cr4Var.a.isEmpty()) {
                this.g.sendMessageDelayed(this.g.obtainMessage(0, zznVar), this.j);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.HashMap, java.util.Map<android.content.ServiceConnection, android.content.ServiceConnection>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.HashMap, java.util.Map<android.content.ServiceConnection, android.content.ServiceConnection>] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.HashMap, java.util.Map<android.content.ServiceConnection, android.content.ServiceConnection>] */
    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final boolean b(zzn zznVar, ServiceConnection serviceConnection, String str, @Nullable Executor executor) {
        boolean z;
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.e) {
            cr4 cr4Var = this.e.get(zznVar);
            if (cr4Var == null) {
                cr4Var = new cr4(this, zznVar);
                cr4Var.a.put(serviceConnection, serviceConnection);
                cr4Var.a(str, executor);
                this.e.put(zznVar, cr4Var);
            } else {
                this.g.removeMessages(0, zznVar);
                if (cr4Var.a.containsKey(serviceConnection)) {
                    String string = zznVar.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                cr4Var.a.put(serviceConnection, serviceConnection);
                int i = cr4Var.b;
                if (i == 1) {
                    serviceConnection.onServiceConnected(cr4Var.f, cr4Var.d);
                } else if (i == 2) {
                    cr4Var.a(str, executor);
                }
            }
            z = cr4Var.c;
        }
        return z;
    }
}
