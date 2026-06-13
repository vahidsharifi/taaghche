package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzbe;
import com.google.android.gms.internal.gtm.zzbi;
import com.google.android.gms.internal.gtm.zzbv;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public class zza extends zzk<zza> {
    public final zzbv d;
    public boolean e;

    @VisibleForTesting
    public zza(zzbv zzbvVar) {
        super(zzbvVar.zzd(), zzbvVar.zzr());
        this.d = zzbvVar;
    }

    @Override // com.google.android.gms.analytics.zzk
    public final void a(zzh zzhVar) {
        zzbe zzbeVar = (zzbe) zzhVar.zzb(zzbe.class);
        if (TextUtils.isEmpty(zzbeVar.zze())) {
            zzbeVar.zzj(this.d.zzi().zzb());
        }
        if (this.e && TextUtils.isEmpty(zzbeVar.zzd())) {
            zzbi zzbiVarZze = this.d.zze();
            zzbeVar.zzi(zzbiVarZze.zza());
            zzbeVar.zzh(zzbiVarZze.zzb());
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList, java.util.List<com.google.android.gms.analytics.zzi>] */
    public final zzh zza() {
        zzh zzhVar = new zzh(this.b);
        zzhVar.zzg(this.d.zzh().zza());
        zzhVar.zzg(this.d.zzk().zza());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((zzi) it.next()).zza();
        }
        return zzhVar;
    }

    public final void zzc(String str) {
        Preconditions.checkNotEmpty(str);
        Uri uriA = zzb.a(str);
        ListIterator<zzt> listIterator = this.b.zzf().listIterator();
        while (listIterator.hasNext()) {
            if (uriA.equals(listIterator.next().zzb())) {
                listIterator.remove();
            }
        }
        this.b.zzf().add(new zzb(this.d, str));
    }

    public final void zzd(boolean z) {
        this.e = z;
    }
}
