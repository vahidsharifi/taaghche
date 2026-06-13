package defpackage;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import java.io.Closeable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class o82 implements Closeable {

    @SuppressLint({"StaticFieldLeak"})
    public static o82 g;
    public final Context a;
    public final ConnectivityManager b;
    public final Set<b> c = new CopyOnWriteArraySet();
    public n82 d;
    public a e;
    public final AtomicBoolean f;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            o82 o82Var = o82.this;
            boolean zG = o82Var.g();
            if (o82Var.f.compareAndSet(!zG, zG)) {
                o82Var.x(zG);
            }
        }
    }

    public interface b {
        void a(boolean z);
    }

    @VisibleForTesting
    public o82(Context context) {
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.f = atomicBoolean;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.b = connectivityManager;
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addCapability(12);
                this.d = new n82(this);
                connectivityManager.registerNetworkCallback(builder.build(), this.d);
            } else {
                a aVar = new a();
                this.e = aVar;
                applicationContext.registerReceiver(aVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                boolean zG = g();
                if (atomicBoolean.compareAndSet(!zG, zG)) {
                    x(zG);
                }
            }
        } catch (RuntimeException unused) {
            this.f.set(true);
        }
    }

    public static void a(o82 o82Var, Network network) {
        o82Var.getClass();
        l2.c(network);
        Network[] allNetworks = o82Var.b.getAllNetworks();
        if ((allNetworks == null || allNetworks.length == 0 || Arrays.equals(allNetworks, new Network[]{network})) && o82Var.f.compareAndSet(true, false)) {
            o82Var.x(false);
        }
    }

    public static synchronized o82 b(Context context) {
        if (g == null) {
            g = new o82(context);
        }
        return g;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f.set(false);
        if (Build.VERSION.SDK_INT >= 21) {
            this.b.unregisterNetworkCallback(this.d);
        } else {
            this.a.unregisterReceiver(this.e);
        }
    }

    public final boolean g() {
        if (Build.VERSION.SDK_INT >= 21) {
            Network[] allNetworks = this.b.getAllNetworks();
            if (allNetworks == null) {
                return false;
            }
            for (Network network : allNetworks) {
                NetworkInfo networkInfo = this.b.getNetworkInfo(network);
                if (networkInfo != null && networkInfo.isConnected()) {
                    return true;
                }
            }
        } else {
            NetworkInfo[] allNetworkInfo = this.b.getAllNetworkInfo();
            if (allNetworkInfo == null) {
                return false;
            }
            for (NetworkInfo networkInfo2 : allNetworkInfo) {
                if (networkInfo2 != null && networkInfo2.isConnected()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Set<o82$b>, java.util.concurrent.CopyOnWriteArraySet] */
    public final void x(boolean z) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(z);
        }
    }
}
