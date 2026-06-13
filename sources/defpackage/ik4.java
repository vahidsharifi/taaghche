package defpackage;

import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzjj;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ik4 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zzhv c;

    public ik4(zzhv zzhvVar, AtomicReference atomicReference, boolean z) {
        this.c = zzhvVar;
        this.a = atomicReference;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjj zzjjVarZzt = this.c.a.zzt();
        AtomicReference atomicReference = this.a;
        boolean z = this.b;
        zzjjVarZzt.zzg();
        zzjjVarZzt.zza();
        zzjjVarZzt.j(new cm4(zzjjVarZzt, atomicReference, zzjjVarZzt.g(false), z));
    }
}
