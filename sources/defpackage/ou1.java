package defpackage;

import androidx.core.location.GnssStatusCompat;
import androidx.core.location.LocationManagerCompat;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ou1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ou1(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                LocationManagerCompat.i iVar = (LocationManagerCompat.i) this.b;
                Executor executor = (Executor) this.c;
                GnssStatusCompat gnssStatusCompat = (GnssStatusCompat) this.d;
                if (iVar.c == executor) {
                    iVar.b.onSatelliteStatusChanged(gnssStatusCompat);
                    break;
                }
                break;
            default:
                ((DrmSessionEventListener.EventDispatcher) this.b).lambda$drmSessionManagerError$2((DrmSessionEventListener) this.c, (Exception) this.d);
                break;
        }
    }
}
