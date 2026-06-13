package defpackage;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.zzat;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.android.gms.measurement.internal.zzjj;

/* JADX INFO: loaded from: classes2.dex */
public final class km4 implements Runnable {
    public final /* synthetic */ zzat a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zzcf c;
    public final /* synthetic */ zzjj d;

    public km4(zzjj zzjjVar, zzat zzatVar, String str, zzcf zzcfVar) {
        this.d = zzjjVar;
        this.a = zzatVar;
        this.b = str;
        this.c = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfs zzfsVar;
        byte[] bArrZzu = null;
        try {
            try {
                zzjj zzjjVar = this.d;
                zzdz zzdzVar = zzjjVar.d;
                if (zzdzVar == null) {
                    zzjjVar.a.zzay().zzd().zza("Discarding data. Failed to send event to service to bundle");
                    zzfsVar = this.d.a;
                } else {
                    bArrZzu = zzdzVar.zzu(this.a, this.b);
                    this.d.i();
                    zzfsVar = this.d.a;
                }
            } catch (RemoteException e) {
                this.d.a.zzay().zzd().zzb("Failed to send event to the service to bundle", e);
                zzfsVar = this.d.a;
            }
            zzfsVar.zzv().zzR(this.c, bArrZzu);
        } catch (Throwable th) {
            this.d.a.zzv().zzR(this.c, bArrZzu);
            throw th;
        }
    }
}
