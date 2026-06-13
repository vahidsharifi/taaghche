package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzci;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.android.gms.measurement.internal.zzgt;

/* JADX INFO: loaded from: classes2.dex */
public final class ir4 implements zzgt {
    public final zzci a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public ir4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzci zzciVar) {
        this.b = appMeasurementDynamiteService;
        this.a = zzciVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        try {
            this.a.zze(str, str2, bundle, j);
        } catch (RemoteException e) {
            zzfs zzfsVar = this.b.a;
            if (zzfsVar != null) {
                zzfsVar.zzay().zzk().zzb("Event listener threw exception", e);
            }
        }
    }
}
