package com.google.android.gms.internal.measurement;

import androidx.core.app.NotificationCompat;
import defpackage.is4;
import defpackage.or4;
import defpackage.zr4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzt extends zzai {
    public final zzr c;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public zzt(zzr zzrVar) {
        super("internal.logger");
        this.c = zzrVar;
        this.b.put("log", new is4(this, false, true));
        this.b.put(NotificationCompat.GROUP_KEY_SILENT, new or4());
        ((zzai) this.b.get(NotificationCompat.GROUP_KEY_SILENT)).zzr("log", new is4(this, true, true));
        this.b.put("unmonitored", new zr4());
        ((zzai) this.b.get("unmonitored")).zzr("log", new is4(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg zzgVar, List<zzap> list) {
        return zzap.zzf;
    }
}
