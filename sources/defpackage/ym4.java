package defpackage;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzp;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ym4 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ zzp d;
    public final /* synthetic */ zzjj e;

    public ym4(zzjj zzjjVar, AtomicReference atomicReference, String str, String str2, zzp zzpVar) {
        this.e = zzjjVar;
        this.a = atomicReference;
        this.b = str;
        this.c = str2;
        this.d = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        zzjj zzjjVar;
        zzdz zzdzVar;
        synchronized (this.a) {
            try {
                try {
                    zzjjVar = this.e;
                    zzdzVar = zzjjVar.d;
                } catch (RemoteException e) {
                    this.e.a.zzay().zzd().zzd("(legacy) Failed to get conditional properties; remote exception", null, this.b, e);
                    this.a.set(Collections.emptyList());
                    atomicReference = this.a;
                }
                if (zzdzVar == null) {
                    zzjjVar.a.zzay().zzd().zzd("(legacy) Failed to get conditional properties; not connected to service", null, this.b, this.c);
                    this.a.set(Collections.emptyList());
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    Preconditions.checkNotNull(this.d);
                    this.a.set(zzdzVar.zzf(this.b, this.c, this.d));
                } else {
                    this.a.set(zzdzVar.zzg(null, this.b, this.c));
                }
                this.e.i();
                atomicReference = this.a;
                atomicReference.notify();
            } finally {
                this.a.notify();
            }
        }
    }
}
