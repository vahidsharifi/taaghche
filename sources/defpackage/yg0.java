package defpackage;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import androidx.annotation.NonNull;
import defpackage.e80;
import defpackage.ow2;

/* JADX INFO: loaded from: classes.dex */
public final class yg0 implements e80 {
    public final Context a;
    public final e80.a b;
    public boolean c;
    public boolean d;
    public final a e = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(@NonNull Context context, Intent intent) {
            yg0 yg0Var = yg0.this;
            boolean z = yg0Var.c;
            yg0Var.c = yg0Var.b(context);
            if (z != yg0.this.c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    boolean z2 = yg0.this.c;
                }
                yg0 yg0Var2 = yg0.this;
                e80.a aVar = yg0Var2.b;
                boolean z3 = yg0Var2.c;
                ow2.b bVar = (ow2.b) aVar;
                bVar.getClass();
                if (z3) {
                    synchronized (ow2.this) {
                        bVar.a.b();
                    }
                }
            }
        }
    }

    public yg0(@NonNull Context context, @NonNull e80.a aVar) {
        this.a = context.getApplicationContext();
        this.b = aVar;
    }

    @SuppressLint({"MissingPermission"})
    public final boolean b(@NonNull Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        jk2.f(connectivityManager);
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException unused) {
            return true;
        }
    }

    @Override // defpackage.xs1
    public final void onDestroy() {
    }

    @Override // defpackage.xs1
    public final void onStart() {
        if (this.d) {
            return;
        }
        this.c = b(this.a);
        try {
            this.a.registerReceiver(this.e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.d = true;
        } catch (SecurityException unused) {
        }
    }

    @Override // defpackage.xs1
    public final void onStop() {
        if (this.d) {
            this.a.unregisterReceiver(this.e);
            this.d = false;
        }
    }
}
