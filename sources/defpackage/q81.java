package defpackage;

import android.net.wifi.WifiManager;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes3.dex */
public final class q81 {
    public WifiManager.WifiLock a = null;
    public PowerManager.WakeLock b = null;

    static {
        f72.b("HardwareResourcesLock");
    }
}
