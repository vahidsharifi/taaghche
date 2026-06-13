package defpackage;

import android.content.ServiceConnection;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.measurement.internal.zzez;
import com.google.android.gms.measurement.internal.zzfa;
import com.google.android.gms.measurement.internal.zzfs;

/* JADX INFO: loaded from: classes2.dex */
public final class eg4 implements Runnable {
    public final /* synthetic */ zzbr a;
    public final /* synthetic */ zzez b;

    public eg4(zzez zzezVar, zzbr zzbrVar, ServiceConnection serviceConnection) {
        this.b = zzezVar;
        this.a = zzbrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzez zzezVar = this.b;
        zzfa zzfaVar = zzezVar.b;
        String str = zzezVar.a;
        zzbr zzbrVar = this.a;
        zzfaVar.a.zzaz().zzg();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        try {
            if (zzbrVar.zzd(bundle) == null) {
                zzfaVar.a.zzay().zzd().zza("Install Referrer Service returned a null response");
            }
        } catch (Exception e) {
            zzfaVar.a.zzay().zzd().zzb("Exception occurred while retrieving the Install Referrer", e.getMessage());
        }
        zzfaVar.a.zzaz().zzg();
        zzfs.c();
        throw null;
    }
}
