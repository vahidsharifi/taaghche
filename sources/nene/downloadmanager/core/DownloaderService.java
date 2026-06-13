package nene.downloadmanager.core;

import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.PowerManager;
import defpackage.e72;
import defpackage.f72;
import defpackage.q81;
import defpackage.xb2;

/* JADX INFO: loaded from: classes3.dex */
public class DownloaderService extends Service {
    public static final String d = f72.b("DownloaderService");
    public final a a = new a();
    public q81 b = new q81();
    public int c = 0;

    public class a extends Binder {
        public a() {
        }

        public final void a(xb2 xb2Var) {
            if (xb2Var == null) {
                return;
            }
            DownloaderService downloaderService = DownloaderService.this;
            int i = downloaderService.c - 1;
            downloaderService.c = i;
            if (i <= 0) {
                String str = DownloaderService.d;
                downloaderService.stopForeground(false);
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        q81 q81Var = this.b;
        q81Var.getClass();
        try {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) e72.a.getSystemService("power")).newWakeLock(1, "taaghche:NeneWakeLock");
            q81Var.b = wakeLockNewWakeLock;
            wakeLockNewWakeLock.acquire();
            WifiManager.WifiLock wifiLockCreateWifiLock = ((WifiManager) e72.a.getApplicationContext().getSystemService("wifi")).createWifiLock(1, "taaghche:NeneWifiLock");
            q81Var.a = wifiLockCreateWifiLock;
            wifiLockCreateWifiLock.acquire();
        } catch (Exception e) {
            e.printStackTrace();
            f72.d(e);
        }
        return this.a;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        q81 q81Var = this.b;
        q81Var.getClass();
        try {
            if (q81Var.b.isHeld()) {
                q81Var.b.release();
            }
            q81Var.b = null;
            if (q81Var.a.isHeld()) {
                q81Var.a.release();
            }
            q81Var.a = null;
        } catch (Exception e) {
            e.printStackTrace();
            f72.d(e);
        }
        return super.onUnbind(intent);
    }
}
