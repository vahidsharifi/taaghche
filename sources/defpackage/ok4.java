package defpackage;

import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzjj;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ok4 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ zzhv d;

    public ok4(zzhv zzhvVar, AtomicReference atomicReference, String str, String str2) {
        this.d = zzhvVar;
        this.a = atomicReference;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjj zzjjVarZzt = this.d.a.zzt();
        AtomicReference atomicReference = this.a;
        String str = this.b;
        String str2 = this.c;
        zzjjVarZzt.zzg();
        zzjjVarZzt.zza();
        zzjjVarZzt.j(new ym4(zzjjVarZzt, atomicReference, str, str2, zzjjVarZzt.g(false)));
    }
}
