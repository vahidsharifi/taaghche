package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzfl extends zzdy {
    public zzfl(String str) {
        super(str);
    }

    public abstract boolean zzc(String str, String str2, Map<String, com.google.android.gms.internal.gtm.zzak> map);

    @Override // com.google.android.gms.tagmanager.zzdy
    public final boolean zzd(com.google.android.gms.internal.gtm.zzak zzakVar, com.google.android.gms.internal.gtm.zzak zzakVar2, Map<String, com.google.android.gms.internal.gtm.zzak> map) {
        String strZzn = zzfv.zzn(zzfv.zzl(zzakVar));
        String strZzn2 = zzfv.zzn(zzfv.zzl(zzakVar2));
        if (strZzn == zzfv.zzm() || strZzn2 == zzfv.zzm()) {
            return false;
        }
        return zzc(strZzn, strZzn2, map);
    }
}
