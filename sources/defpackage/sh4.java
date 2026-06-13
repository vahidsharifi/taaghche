package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzab;
import com.google.android.gms.measurement.internal.zzat;
import com.google.android.gms.measurement.internal.zzgk;
import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzkn;
import com.google.android.gms.measurement.internal.zzkq;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: loaded from: classes2.dex */
public final class sh4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sh4(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((zzgk) this.c).a.a();
                if (((zzab) this.b).zzc.zza() != null) {
                    zzkn zzknVar = ((zzgk) this.c).a;
                    zzab zzabVar = (zzab) this.b;
                    zzknVar.getClass();
                    zzp zzpVarT = zzknVar.t((String) Preconditions.checkNotNull(zzabVar.zza));
                    if (zzpVarT != null) {
                        zzknVar.l(zzabVar, zzpVarT);
                    }
                } else {
                    zzkn zzknVar2 = ((zzgk) this.c).a;
                    zzab zzabVar2 = (zzab) this.b;
                    zzknVar2.getClass();
                    zzp zzpVarT2 = zzknVar2.t((String) Preconditions.checkNotNull(zzabVar2.zza));
                    if (zzpVarT2 != null) {
                        zzknVar2.i(zzabVar2, zzpVarT2);
                    }
                }
                break;
            default:
                zzhv zzhvVar = (zzhv) this.c;
                Bundle bundle = (Bundle) this.b;
                zzhvVar.zzg();
                zzhvVar.zza();
                Preconditions.checkNotNull(bundle);
                String string = bundle.getString("name");
                String string2 = bundle.getString("origin");
                Preconditions.checkNotEmpty(string);
                Preconditions.checkNotEmpty(string2);
                Preconditions.checkNotNull(bundle.get("value"));
                if (!zzhvVar.a.zzJ()) {
                    jt0.b(zzhvVar.a, "Conditional property not set since app measurement is disabled");
                } else {
                    zzkq zzkqVar = new zzkq(string, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP), bundle.get("value"), string2);
                    try {
                        zzat zzatVarU = zzhvVar.a.zzv().U(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS), string2, 0L, true);
                        zzhvVar.a.zzt().d(new zzab(bundle.getString("app_id"), string2, zzkqVar, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), false, bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), zzhvVar.a.zzv().U(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS), string2, 0L, true), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), zzatVarU, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), zzhvVar.a.zzv().U(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), string2, 0L, true)));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
        }
    }
}
