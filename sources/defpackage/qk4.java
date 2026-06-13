package defpackage;

import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzjj;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class qk4 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ zzhv e;

    public qk4(zzhv zzhvVar, AtomicReference atomicReference, String str, String str2, boolean z) {
        this.e = zzhvVar;
        this.a = atomicReference;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjj zzjjVarZzt = this.e.a.zzt();
        AtomicReference atomicReference = this.a;
        String str = this.b;
        String str2 = this.c;
        boolean z = this.d;
        zzjjVarZzt.zzg();
        zzjjVarZzt.zza();
        zzjjVarZzt.j(new bn4(zzjjVarZzt, atomicReference, str, str2, zzjjVarZzt.g(false), z));
    }
}
