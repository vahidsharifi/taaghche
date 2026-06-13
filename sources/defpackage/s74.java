package defpackage;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class s74 extends Thread {
    public final WeakReference<AdvertisingIdClient> a;
    public final long b;
    public final CountDownLatch c = new CountDownLatch(1);
    public boolean d = false;

    public s74(AdvertisingIdClient advertisingIdClient, long j) {
        this.a = new WeakReference<>(advertisingIdClient);
        this.b = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AdvertisingIdClient advertisingIdClient;
        try {
            if (this.c.await(this.b, TimeUnit.MILLISECONDS) || (advertisingIdClient = this.a.get()) == null) {
                return;
            }
            advertisingIdClient.zza();
            this.d = true;
        } catch (InterruptedException unused) {
            AdvertisingIdClient advertisingIdClient2 = this.a.get();
            if (advertisingIdClient2 != null) {
                advertisingIdClient2.zza();
                this.d = true;
            }
        }
    }
}
