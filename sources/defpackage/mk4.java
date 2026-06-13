package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzab;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzdv;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzkn;
import com.google.android.gms.measurement.internal.zzkq;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class mk4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public mk4(zzkn zzknVar, Runnable runnable) {
        this.a = 1;
        this.b = zzknVar;
        this.c = runnable;
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.ArrayList, java.util.List<java.lang.Runnable>] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zzhv zzhvVar = (zzhv) this.c;
                Bundle bundle = (Bundle) this.b;
                zzhvVar.zzg();
                zzhvVar.zza();
                Preconditions.checkNotNull(bundle);
                Preconditions.checkNotEmpty(bundle.getString("name"));
                if (!zzhvVar.a.zzJ()) {
                    jt0.b(zzhvVar.a, "Conditional property not cleared since app measurement is disabled");
                    return;
                }
                zzaf zzafVarZzf = zzhvVar.a.zzf();
                zzdv<Boolean> zzdvVar = zzdw.zzap;
                try {
                    zzhvVar.a.zzt().d(new zzab(bundle.getString("app_id"), zzhvVar.a.zzf().zzs(null, zzdvVar) ? "" : bundle.getString("origin"), zzafVarZzf.zzs(null, zzdvVar) ? new zzkq(bundle.getString("name"), 0L, null, "") : new zzkq(bundle.getString("name"), 0L, null, null), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), bundle.getBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), null, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), null, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), zzhvVar.a.zzv().U(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), zzhvVar.a.zzf().zzs(null, zzdvVar) ? "" : bundle.getString("origin"), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), true)));
                    return;
                } catch (IllegalArgumentException unused) {
                    return;
                }
            case 1:
                ((zzkn) this.b).a();
                zzkn zzknVar = (zzkn) this.b;
                Runnable runnable = (Runnable) this.c;
                zzknVar.zzaz().zzg();
                if (zzknVar.p == null) {
                    zzknVar.p = new ArrayList();
                }
                zzknVar.p.add(runnable);
                ((zzkn) this.b).o();
                return;
            default:
                synchronized (((dp4) this.c).b) {
                    OnFailureListener onFailureListener = ((dp4) this.c).c;
                    if (onFailureListener != null) {
                        onFailureListener.onFailure((Exception) Preconditions.checkNotNull(((Task) this.b).getException()));
                    }
                    break;
                }
                return;
        }
    }

    public /* synthetic */ mk4(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }
}
