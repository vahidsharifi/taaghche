package defpackage;

import android.location.Location;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class yz1 {
    public static boolean a(Location location) {
        return Build.VERSION.SDK_INT >= 18 && location != null && location.isFromMockProvider();
    }
}
