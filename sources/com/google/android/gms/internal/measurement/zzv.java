package com.google.android.gms.internal.measurement;

import com.google.firebase.messaging.Constants;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzv extends zzai {
    public final zzz c;

    public zzv(zzz zzzVar) {
        super("internal.registerCallback");
        this.c = zzzVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg zzgVar, List<zzap> list) {
        zzh.zzh(this.a, 3, list);
        String strZzi = zzgVar.zzb(list.get(0)).zzi();
        zzap zzapVarZzb = zzgVar.zzb(list.get(1));
        if (!(zzapVarZzb instanceof zzao)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        zzap zzapVarZzb2 = zzgVar.zzb(list.get(2));
        if (!(zzapVarZzb2 instanceof zzam)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        zzam zzamVar = (zzam) zzapVarZzb2;
        if (!zzamVar.zzt("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.c.zza(strZzi, zzamVar.zzt(Constants.FirelogAnalytics.PARAM_PRIORITY) ? zzh.zzb(zzamVar.zzf(Constants.FirelogAnalytics.PARAM_PRIORITY).zzh().doubleValue()) : 1000, (zzao) zzapVarZzb, zzamVar.zzf("type").zzi());
        return zzap.zzf;
    }
}
