package defpackage;

import com.google.android.gms.internal.measurement.zzai;
import com.google.android.gms.internal.measurement.zzap;
import com.google.android.gms.internal.measurement.zzg;
import com.google.android.gms.internal.measurement.zzh;
import com.google.android.gms.internal.measurement.zzt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class is4 extends zzai {
    public final boolean c;
    public final boolean d;
    public final /* synthetic */ zzt e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is4(zzt zztVar, boolean z, boolean z2) {
        super("log");
        this.e = zztVar;
        this.c = z;
        this.d = z2;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg zzgVar, List<zzap> list) {
        zzh.zzi("log", 1, list);
        if (list.size() == 1) {
            this.e.c.zza(3, zzgVar.zzb(list.get(0)).zzi(), Collections.emptyList(), this.c, this.d);
            return zzap.zzf;
        }
        int iZzb = zzh.zzb(zzgVar.zzb(list.get(0)).zzh().doubleValue());
        int i = iZzb != 2 ? iZzb != 3 ? iZzb != 5 ? iZzb != 6 ? 3 : 2 : 5 : 1 : 4;
        String strZzi = zzgVar.zzb(list.get(1)).zzi();
        if (list.size() == 2) {
            this.e.c.zza(i, strZzi, Collections.emptyList(), this.c, this.d);
            return zzap.zzf;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 2; i2 < Math.min(list.size(), 5); i2++) {
            arrayList.add(zzgVar.zzb(list.get(i2)).zzi());
        }
        this.e.c.zza(i, strZzi, arrayList, this.c, this.d);
        return zzap.zzf;
    }
}
