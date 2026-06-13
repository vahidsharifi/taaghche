package defpackage;

import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzat;

/* JADX INFO: loaded from: classes2.dex */
public final class kl4 implements Runnable {
    public final /* synthetic */ zzcf a;
    public final /* synthetic */ zzat b;
    public final /* synthetic */ String c;
    public final /* synthetic */ AppMeasurementDynamiteService d;

    public kl4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, zzat zzatVar, String str) {
        this.d = appMeasurementDynamiteService;
        this.a = zzcfVar;
        this.b = zzatVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.a.zzt().zzB(this.a, this.b, this.c);
    }
}
