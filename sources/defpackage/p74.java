package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzd;
import com.google.android.gms.measurement.internal.zzic;

/* JADX INFO: loaded from: classes2.dex */
public final class p74 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ zzd c;

    public p74(zzd zzdVar, String str, long j) {
        this.c = zzdVar;
        this.a = str;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzd zzdVar = this.c;
        String str = this.a;
        long j = this.b;
        zzdVar.zzg();
        Preconditions.checkNotEmpty(str);
        Integer num = zzdVar.c.get(str);
        if (num == null) {
            zzdVar.a.zzay().zzd().zzb("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        zzic zzicVarZzj = zzdVar.a.zzs().zzj(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            zzdVar.c.put(str, Integer.valueOf(iIntValue));
            return;
        }
        zzdVar.c.remove(str);
        Long l = zzdVar.b.get(str);
        if (l == null) {
            s6.e(zzdVar.a, "First ad unit exposure time was never set");
        } else {
            long jLongValue = l.longValue();
            zzdVar.b.remove(str);
            zzdVar.b(str, j - jLongValue, zzicVarZzj);
        }
        if (zzdVar.c.isEmpty()) {
            long j2 = zzdVar.d;
            if (j2 == 0) {
                s6.e(zzdVar.a, "First ad exposure time was never set");
            } else {
                zzdVar.a(j - j2, zzicVarZzj);
                zzdVar.d = 0L;
            }
        }
    }
}
