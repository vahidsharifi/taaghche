package defpackage;

import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzjj;

/* JADX INFO: loaded from: classes2.dex */
public final class wm4 implements Runnable {
    public final /* synthetic */ zzcf a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ AppMeasurementDynamiteService e;

    public wm4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, String str, String str2, boolean z) {
        this.e = appMeasurementDynamiteService;
        this.a = zzcfVar;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjj zzjjVarZzt = this.e.a.zzt();
        zzcf zzcfVar = this.a;
        String str = this.b;
        String str2 = this.c;
        boolean z = this.d;
        zzjjVarZzt.zzg();
        zzjjVarZzt.zza();
        zzjjVarZzt.j(new zl4(zzjjVarZzt, str, str2, zzjjVarZzt.g(false), z, zzcfVar));
    }
}
