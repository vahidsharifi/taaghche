package defpackage;

import com.google.android.gms.measurement.internal.zzic;
import com.google.android.gms.measurement.internal.zzij;
import com.google.android.gms.measurement.internal.zzjj;

/* JADX INFO: loaded from: classes2.dex */
public final class vl4 implements Runnable {
    public final /* synthetic */ zzic a;
    public final /* synthetic */ long b;
    public final /* synthetic */ zzij c;

    public vl4(zzij zzijVar, zzic zzicVar, long j) {
        this.c = zzijVar;
        this.a = zzicVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.e(this.a, false, this.b);
        zzij zzijVar = this.c;
        zzijVar.e = null;
        zzjj zzjjVarZzt = zzijVar.a.zzt();
        zzjjVarZzt.zzg();
        zzjjVarZzt.zza();
        zzjjVarZzt.j(new xo4(zzjjVarZzt, null, 3));
    }
}
