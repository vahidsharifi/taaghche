package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzdr extends zzdy {
    public zzdr(String str) {
        super(str);
    }

    public abstract boolean zzc(zzfu zzfuVar, zzfu zzfuVar2, Map<String, com.google.android.gms.internal.gtm.zzak> map);

    @Override // com.google.android.gms.tagmanager.zzdy
    public final boolean zzd(com.google.android.gms.internal.gtm.zzak zzakVar, com.google.android.gms.internal.gtm.zzak zzakVar2, Map<String, com.google.android.gms.internal.gtm.zzak> map) {
        zzfu zzfuVarZze = zzfv.zze(zzfv.zzl(zzakVar));
        zzfu zzfuVarZze2 = zzfv.zze(zzfv.zzl(zzakVar2));
        if (zzfuVarZze == zzfv.zzd() || zzfuVarZze2 == zzfv.zzd()) {
            return false;
        }
        return zzc(zzfuVarZze, zzfuVarZze2, map);
    }
}
