package com.google.android.gms.tagmanager;

import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@VisibleForTesting
public abstract class zzdy extends zzbu {
    private static final String zza = com.google.android.gms.internal.gtm.zzb.ARG0.toString();
    private static final String zzb = com.google.android.gms.internal.gtm.zzb.ARG1.toString();

    public zzdy(String str) {
        super(str, zza, zzb);
    }

    @Override // com.google.android.gms.tagmanager.zzbu
    public final com.google.android.gms.internal.gtm.zzak zza(Map<String, com.google.android.gms.internal.gtm.zzak> map) {
        Iterator<com.google.android.gms.internal.gtm.zzak> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next() == zzfv.zzb()) {
                return zzfv.zzc(Boolean.FALSE);
            }
        }
        com.google.android.gms.internal.gtm.zzak zzakVar = map.get(zza);
        com.google.android.gms.internal.gtm.zzak zzakVar2 = map.get(zzb);
        boolean zZzd = false;
        if (zzakVar != null && zzakVar2 != null) {
            zZzd = zzd(zzakVar, zzakVar2, map);
        }
        return zzfv.zzc(Boolean.valueOf(zZzd));
    }

    @Override // com.google.android.gms.tagmanager.zzbu
    public final boolean zzb() {
        return true;
    }

    public abstract boolean zzd(com.google.android.gms.internal.gtm.zzak zzakVar, com.google.android.gms.internal.gtm.zzak zzakVar2, Map<String, com.google.android.gms.internal.gtm.zzak> map);
}
