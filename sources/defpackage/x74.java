package defpackage;

import com.google.android.gms.internal.measurement.zzap;
import com.google.android.gms.internal.measurement.zzg;

/* JADX INFO: loaded from: classes2.dex */
public final class x74 implements a84 {
    public final zzg a;
    public final String b;

    public x74(zzg zzgVar, String str) {
        this.a = zzgVar;
        this.b = str;
    }

    @Override // defpackage.a84
    public final zzg a(zzap zzapVar) {
        zzg zzgVarZza = this.a.zza();
        zzgVarZza.zze(this.b, zzapVar);
        return zzgVarZza;
    }
}
