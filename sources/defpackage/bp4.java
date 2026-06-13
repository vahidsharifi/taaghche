package defpackage;

import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzjj;

/* JADX INFO: loaded from: classes2.dex */
public final class bp4 implements Runnable {
    public final /* synthetic */ zzcf a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ AppMeasurementDynamiteService d;

    public bp4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, String str, String str2) {
        this.d = appMeasurementDynamiteService;
        this.a = zzcfVar;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjj zzjjVarZzt = this.d.a.zzt();
        zzcf zzcfVar = this.a;
        String str = this.b;
        String str2 = this.c;
        zzjjVarZzt.zzg();
        zzjjVarZzt.zza();
        zzjjVarZzt.j(new an4(zzjjVarZzt, str, str2, zzjjVarZzt.g(false), zzcfVar));
    }
}
