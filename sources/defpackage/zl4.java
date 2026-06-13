package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzkq;
import com.google.android.gms.measurement.internal.zzp;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zl4 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zzp c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ zzcf e;
    public final /* synthetic */ zzjj f;

    public zl4(zzjj zzjjVar, String str, String str2, zzp zzpVar, boolean z, zzcf zzcfVar) {
        this.f = zzjjVar;
        this.a = str;
        this.b = str2;
        this.c = zzpVar;
        this.d = z;
        this.e = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e;
        Bundle bundle2 = new Bundle();
        try {
            try {
                zzjj zzjjVar = this.f;
                zzdz zzdzVar = zzjjVar.d;
                if (zzdzVar == null) {
                    zzjjVar.a.zzay().zzd().zzc("Failed to get user properties; not connected to service", this.a, this.b);
                    this.f.a.zzv().zzQ(this.e, bundle2);
                    return;
                }
                Preconditions.checkNotNull(this.c);
                List<zzkq> listZzh = zzdzVar.zzh(this.a, this.b, this.d, this.c);
                bundle = new Bundle();
                if (listZzh != null) {
                    for (zzkq zzkqVar : listZzh) {
                        String str = zzkqVar.zze;
                        if (str != null) {
                            bundle.putString(zzkqVar.zzb, str);
                        } else {
                            Long l = zzkqVar.zzd;
                            if (l != null) {
                                bundle.putLong(zzkqVar.zzb, l.longValue());
                            } else {
                                Double d = zzkqVar.zzg;
                                if (d != null) {
                                    bundle.putDouble(zzkqVar.zzb, d.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    this.f.i();
                    this.f.a.zzv().zzQ(this.e, bundle);
                    return;
                } catch (RemoteException e2) {
                    e = e2;
                    this.f.a.zzay().zzd().zzc("Failed to get user properties; remote exception", this.a, e);
                    this.f.a.zzv().zzQ(this.e, bundle);
                    return;
                }
            } catch (Throwable th) {
                th = th;
                bundle2 = bundle;
            }
        } catch (RemoteException e3) {
            bundle = bundle2;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
        }
        this.f.a.zzv().zzQ(this.e, bundle2);
        throw th;
    }
}
