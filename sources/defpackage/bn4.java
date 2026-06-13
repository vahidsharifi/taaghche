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
public final class bn4 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ zzp d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ zzjj f;

    public bn4(zzjj zzjjVar, AtomicReference atomicReference, String str, String str2, zzp zzpVar, boolean z) {
        this.f = zzjjVar;
        this.a = atomicReference;
        this.b = str;
        this.c = str2;
        this.d = zzpVar;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        zzjj zzjjVar;
        zzdz zzdzVar;
        synchronized (this.a) {
            try {
                try {
                    zzjjVar = this.f;
                    zzdzVar = zzjjVar.d;
                } catch (RemoteException e) {
                    this.f.a.zzay().zzd().zzd("(legacy) Failed to get user properties; remote exception", null, this.b, e);
                    this.a.set(Collections.emptyList());
                    atomicReference = this.a;
                }
                if (zzdzVar == null) {
                    zzjjVar.a.zzay().zzd().zzd("(legacy) Failed to get user properties; not connected to service", null, this.b, this.c);
                    this.a.set(Collections.emptyList());
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    Preconditions.checkNotNull(this.d);
                    this.a.set(zzdzVar.zzh(this.b, this.c, this.e, this.d));
                } else {
                    this.a.set(zzdzVar.zzi(null, this.b, this.c, this.e));
                }
                this.f.i();
                atomicReference = this.a;
                atomicReference.notify();
            } finally {
                this.a.notify();
            }
        }
    }
}
