package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzku;
import com.google.android.gms.measurement.internal.zzp;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class an4 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zzp c;
    public final /* synthetic */ zzcf d;
    public final /* synthetic */ zzjj e;

    public an4(zzjj zzjjVar, String str, String str2, zzp zzpVar, zzcf zzcfVar) {
        this.e = zzjjVar;
        this.a = str;
        this.b = str2;
        this.c = zzpVar;
        this.d = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfs zzfsVar;
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            try {
                zzjj zzjjVar = this.e;
                zzdz zzdzVar = zzjjVar.d;
                if (zzdzVar == null) {
                    zzjjVar.a.zzay().zzd().zzc("Failed to get conditional properties; not connected to service", this.a, this.b);
                    zzfsVar = this.e.a;
                } else {
                    Preconditions.checkNotNull(this.c);
                    arrayList = zzku.zzG(zzdzVar.zzf(this.a, this.b, this.c));
                    this.e.i();
                    zzfsVar = this.e.a;
                }
            } catch (RemoteException e) {
                this.e.a.zzay().zzd().zzd("Failed to get conditional properties; remote exception", this.a, this.b, e);
                zzfsVar = this.e.a;
            }
            zzfsVar.zzv().zzP(this.d, arrayList);
        } catch (Throwable th) {
            this.e.a.zzv().zzP(this.d, arrayList);
            throw th;
        }
    }
}
