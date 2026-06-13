package defpackage;

import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.zzbc;

/* JADX INFO: loaded from: classes2.dex */
public final class x64 extends zzbc {
    public final ListenerHolder<LocationListener> a;

    public x64(ListenerHolder<LocationListener> listenerHolder) {
        this.a = listenerHolder;
    }

    @Override // com.google.android.gms.location.zzbd
    public final synchronized void zzd(Location location) {
        this.a.notifyListener(new u64(location));
    }
}
