package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzci;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.android.gms.measurement.internal.zzgs;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class cq4 implements zzgs {
    public Object a;
    public Object b;

    public cq4(int i) {
        if (i != 2) {
            this.a = new ConcurrentHashMap(16, 0.75f, 10);
            this.b = new ReferenceQueue();
        } else {
            this.a = new HashMap();
            this.b = new HashMap();
        }
    }

    public /* synthetic */ cq4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzci zzciVar) {
        this.b = appMeasurementDynamiteService;
        this.a = zzciVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final void interceptEvent(String str, String str2, Bundle bundle, long j) {
        try {
            ((zzci) this.a).zze(str, str2, bundle, j);
        } catch (RemoteException e) {
            zzfs zzfsVar = ((AppMeasurementDynamiteService) this.b).a;
            if (zzfsVar != null) {
                zzfsVar.zzay().zzk().zzb("Event interceptor threw exception", e);
            }
        }
    }
}
