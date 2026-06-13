package defpackage;

import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzaa;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzpl;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzar;
import com.google.android.gms.measurement.internal.zzat;
import com.google.android.gms.measurement.internal.zzdv;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzfj;
import com.google.android.gms.measurement.internal.zzgk;
import com.google.android.gms.measurement.internal.zzgp;
import com.google.android.gms.measurement.internal.zzkp;
import com.google.android.gms.measurement.internal.zzp;
import com.google.firebase.messaging.Constants;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class pi4 implements Runnable {
    public final /* synthetic */ zzat a;
    public final /* synthetic */ zzp b;
    public final /* synthetic */ zzgk c;

    public pi4(zzgk zzgkVar, zzat zzatVar, zzp zzpVar) {
        this.c = zzgkVar;
        this.a = zzatVar;
        this.b = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzar zzarVar;
        zzgk zzgkVar = this.c;
        zzat zzatVar = this.a;
        zzgkVar.getClass();
        if (Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzatVar.zza) && (zzarVar = zzatVar.zzb) != null && zzarVar.zza() != 0) {
            String strC0 = zzatVar.zzb.c0("_cis");
            if ("referrer broadcast".equals(strC0) || "referrer API".equals(strC0)) {
                zzgkVar.a.zzay().zzi().zzb("Event has been filtered ", zzatVar.toString());
                zzatVar = new zzat("_cmpx", zzatVar.zzb, zzatVar.zzc, zzatVar.zzd);
            }
        }
        zzpl.zzc();
        zzaf zzafVarZzg = this.c.a.zzg();
        zzdv<Boolean> zzdvVar = zzdw.zzav;
        zzc zzcVar = null;
        if (!zzafVarZzg.zzs(null, zzdvVar)) {
            this.c.s0(zzatVar, this.b);
            return;
        }
        zzgk zzgkVar2 = this.c;
        zzp zzpVar = this.b;
        if (!zzgkVar2.a.zzo().zzl(zzpVar.zza)) {
            zzgkVar2.s0(zzatVar, zzpVar);
            return;
        }
        zzgkVar2.a.zzay().zzj().zzb("EES config found for", zzpVar.zza);
        zzfj zzfjVarZzo = zzgkVar2.a.zzo();
        String str = zzpVar.zza;
        zzpl.zzc();
        if (zzfjVarZzo.a.zzf().zzs(null, zzdvVar) && !TextUtils.isEmpty(str)) {
            zzcVar = zzfjVarZzo.i.get(str);
        }
        if (zzcVar == null) {
            zzgkVar2.a.zzay().zzj().zzb("EES not loaded for", zzpVar.zza);
            zzgkVar2.s0(zzatVar, zzpVar);
            return;
        }
        try {
            Map<String, Object> mapZ = zzkp.z(zzatVar.zzb.zzc(), true);
            String strZza = zzgp.zza(zzatVar.zza);
            if (strZza == null) {
                strZza = zzatVar.zza;
            }
            if (zzcVar.zze(new zzaa(strZza, zzatVar.zzd, mapZ))) {
                if (zzcVar.zzg()) {
                    zzgkVar2.a.zzay().zzj().zzb("EES edited event", zzatVar.zza);
                    zzgkVar2.s0(zzkp.r(zzcVar.zza().zzb()), zzpVar);
                } else {
                    zzgkVar2.s0(zzatVar, zzpVar);
                }
                if (zzcVar.zzf()) {
                    for (zzaa zzaaVar : zzcVar.zza().zzc()) {
                        zzgkVar2.a.zzay().zzj().zzb("EES logging created event", zzaaVar.zzd());
                        zzgkVar2.s0(zzkp.r(zzaaVar), zzpVar);
                    }
                    return;
                }
                return;
            }
        } catch (zzd unused) {
            zzgkVar2.a.zzay().zzd().zzc("EES error. appId, eventName", zzpVar.zzb, zzatVar.zza);
        }
        zzgkVar2.a.zzay().zzj().zzb("EES was not applied to event", zzatVar.zza);
        zzgkVar2.s0(zzatVar, zzpVar);
    }
}
