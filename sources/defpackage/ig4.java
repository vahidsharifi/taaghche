package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.google.android.gms.cloudmessaging.zze;
import com.google.android.gms.cloudmessaging.zzp;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ig4 implements ServiceConnection {
    public kr4 c;
    public final /* synthetic */ zze f;
    public int a = 0;
    public final Messenger b = new Messenger(new com.google.android.gms.internal.cloudmessaging.zze(Looper.getMainLooper(), new Handler.Callback(this) { // from class: fl4
        public final ig4 a;

        {
            this.a = this;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            ig4 ig4Var = this.a;
            ig4Var.getClass();
            int i = message.arg1;
            synchronized (ig4Var) {
                ur4<?> ur4Var = ig4Var.e.get(i);
                if (ur4Var == null) {
                    return true;
                }
                ig4Var.e.remove(i);
                ig4Var.c();
                Bundle data = message.getData();
                if (data.getBoolean("unsupported", false)) {
                    ur4Var.b(new zzp(4, "Not supported by GmsCore"));
                    return true;
                }
                ur4Var.a(data);
                return true;
            }
        }
    }));
    public final Queue<ur4<?>> d = new ArrayDeque();
    public final SparseArray<ur4<?>> e = new SparseArray<>();

    public ig4(zze zzeVar) {
        this.f = zzeVar;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayDeque, java.util.Queue<ur4<?>>] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayDeque, java.util.Queue<ur4<?>>] */
    public final synchronized void a(int i, @Nullable String str) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                "Disconnected: ".concat(strValueOf);
            }
        }
        int i2 = this.a;
        if (i2 == 0) {
            throw new IllegalStateException();
        }
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                this.a = 4;
                return;
            } else {
                if (i2 == 4) {
                    return;
                }
                int i3 = this.a;
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unknown state: ");
                sb.append(i3);
                throw new IllegalStateException(sb.toString());
            }
        }
        this.a = 4;
        ConnectionTracker.getInstance().unbindService(this.f.a, this);
        zzp zzpVar = new zzp(i, str);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((ur4) it.next()).b(zzpVar);
        }
        this.d.clear();
        for (int i4 = 0; i4 < this.e.size(); i4++) {
            this.e.valueAt(i4).b(zzpVar);
        }
        this.e.clear();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayDeque, java.util.Queue<ur4<?>>] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayDeque, java.util.Queue<ur4<?>>] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayDeque, java.util.Queue<ur4<?>>] */
    public final synchronized boolean b(ur4<?> ur4Var) {
        int i = this.a;
        int i2 = 0;
        if (i == 0) {
            this.d.add(ur4Var);
            Preconditions.checkState(this.a == 0);
            this.a = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            if (ConnectionTracker.getInstance().bindService(this.f.a, intent, this, 1)) {
                this.f.b.schedule(new yj4(this, 0), 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
            return true;
        }
        if (i == 1) {
            this.d.add(ur4Var);
            return true;
        }
        if (i == 2) {
            this.d.add(ur4Var);
            this.f.b.execute(new qm4(this, i2));
            return true;
        }
        if (i != 3 && i != 4) {
            int i3 = this.a;
            StringBuilder sb = new StringBuilder(26);
            sb.append("Unknown state: ");
            sb.append(i3);
            throw new IllegalStateException(sb.toString());
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayDeque, java.util.Queue<ur4<?>>] */
    public final synchronized void c() {
        if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
            this.a = 3;
            ConnectionTracker.getInstance().unbindService(this.f.a, this);
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f.b.execute(new zn4(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f.b.execute(new Runnable(this) { // from class: zp4
            public final ig4 a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(2, "Service disconnected");
            }
        });
    }
}
