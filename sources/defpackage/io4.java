package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzkn;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class io4 implements Callable<String> {
    public final /* synthetic */ zzp a;
    public final /* synthetic */ zzkn b;

    public io4(zzkn zzknVar, zzp zzpVar) {
        this.b = zzknVar;
        this.a = zzpVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ String call() {
        if (this.b.F((String) Preconditions.checkNotNull(this.a.zza)).zzk() && zzag.zzb(this.a.zzv).zzk()) {
            return this.b.E(this.a).N();
        }
        this.b.zzay().zzj().zza("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
