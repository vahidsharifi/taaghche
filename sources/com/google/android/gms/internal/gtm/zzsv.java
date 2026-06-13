package com.google.android.gms.internal.gtm;

import androidx.exifinterface.media.ExifInterface;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class zzsv implements Comparator<zztd> {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zztd zztdVar, zztd zztdVar2) {
        zztd zztdVar3 = zztdVar;
        zztd zztdVar4 = zztdVar2;
        zzst zzstVar = new zzst(zztdVar3);
        zzst zzstVar2 = new zzst(zztdVar4);
        while (zzstVar.hasNext() && zzstVar2.hasNext()) {
            int iZza = zzsu.zza(zzstVar.zza() & ExifInterface.MARKER, zzstVar2.zza() & ExifInterface.MARKER);
            if (iZza != 0) {
                return iZza;
            }
        }
        return zzsu.zza(zztdVar3.zzd(), zztdVar4.zzd());
    }
}
