package com.google.android.gms.tagmanager;

import android.os.Build;
import androidx.core.os.EnvironmentCompat;
import defpackage.th;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzbj extends zzbu {
    private static final String zza = com.google.android.gms.internal.gtm.zza.DEVICE_NAME.toString();

    public zzbj() {
        super(zza, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzbu
    public final com.google.android.gms.internal.gtm.zzak zza(Map<String, com.google.android.gms.internal.gtm.zzak> map) {
        String str = Build.MANUFACTURER;
        String strG = Build.MODEL;
        if (!strG.startsWith(str) && !str.equals(EnvironmentCompat.MEDIA_UNKNOWN)) {
            strG = th.g(new StringBuilder(str.length() + 1 + strG.length()), str, " ", strG);
        }
        return zzfv.zzc(strG);
    }

    @Override // com.google.android.gms.tagmanager.zzbu
    public final boolean zzb() {
        return true;
    }
}
