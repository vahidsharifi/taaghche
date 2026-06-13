package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.al4;
import defpackage.b7;
import defpackage.em4;
import defpackage.gm4;
import defpackage.hm4;
import defpackage.jm4;
import defpackage.km4;
import defpackage.lm4;
import defpackage.mg4;
import defpackage.s6;
import defpackage.xn4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class zzjj extends mg4 {
    public final zzji c;
    public zzdz d;
    public volatile Boolean e;
    public final jm4 f;
    public final xn4 g;
    public final List<Runnable> h;
    public final lm4 i;

    public zzjj(zzfs zzfsVar) {
        super(zzfsVar);
        this.h = new ArrayList();
        this.g = new xn4(zzfsVar.zzav());
        this.c = new zzji(this);
        this.f = new jm4(this, zzfsVar, 0);
        this.i = new lm4(this, zzfsVar);
    }

    public static /* bridge */ /* synthetic */ void l(zzjj zzjjVar, ComponentName componentName) {
        zzjjVar.zzg();
        if (zzjjVar.d != null) {
            zzjjVar.d = null;
            zzjjVar.a.zzay().zzj().zzb("Disconnected from device MeasurementService", componentName);
            zzjjVar.zzg();
            zzjjVar.m();
        }
    }

    @Override // defpackage.mg4
    public final boolean b() {
        return false;
    }

    @VisibleForTesting
    @WorkerThread
    public final void c(zzdz zzdzVar, AbstractSafeParcelable abstractSafeParcelable, zzp zzpVar) {
        int size;
        zzg();
        zza();
        k();
        this.a.zzf();
        int i = 0;
        int i2 = 100;
        while (i < 1001 && i2 == 100) {
            ArrayList arrayList = new ArrayList();
            List<AbstractSafeParcelable> listZzi = this.a.zzi().zzi(100);
            if (listZzi != null) {
                arrayList.addAll(listZzi);
                size = listZzi.size();
            } else {
                size = 0;
            }
            if (abstractSafeParcelable != null && size < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList.get(i3);
                if (abstractSafeParcelable2 instanceof zzat) {
                    try {
                        zzdzVar.zzk((zzat) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e) {
                        this.a.zzay().zzd().zzb("Failed to send event to the service", e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzkq) {
                    try {
                        zzdzVar.zzt((zzkq) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e2) {
                        this.a.zzay().zzd().zzb("Failed to send user property to the service", e2);
                    }
                } else if (abstractSafeParcelable2 instanceof zzab) {
                    try {
                        zzdzVar.zzn((zzab) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e3) {
                        this.a.zzay().zzd().zzb("Failed to send conditional user property to the service", e3);
                    }
                } else {
                    s6.e(this.a, "Discarding data. Unrecognized parcel type.");
                }
            }
            i++;
            i2 = size;
        }
    }

    @WorkerThread
    public final void d(zzab zzabVar) {
        Preconditions.checkNotNull(zzabVar);
        zzg();
        zza();
        this.a.zzaw();
        j(new al4(this, g(true), this.a.zzi().zzn(zzabVar), new zzab(zzabVar), zzabVar));
    }

    @WorkerThread
    public final boolean e() {
        zzg();
        zza();
        return !f() || this.a.zzv().zzm() >= zzdw.zzao.zza(null).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f() {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjj.f():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011c A[PHI: r12
      0x011c: PHI (r12v19 ??) = (r12v21 ??), (r12v22 ??), (r12v23 ??) binds: [B:19:0x00ca, B:21:0x00d0, B:30:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r12v13, types: [com.google.android.gms.measurement.internal.zzku, dj4] */
    /* JADX WARN: Type inference failed for: r12v14, types: [dj4] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x010d -> B:31:0x011c). Please report as a decompilation issue!!! */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.zzp g(boolean r36) {
        /*
            Method dump skipped, instruction units count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzjj.g(boolean):com.google.android.gms.measurement.internal.zzp");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<java.lang.Runnable>] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList, java.util.List<java.lang.Runnable>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.lang.Runnable>] */
    @WorkerThread
    public final void h() {
        zzg();
        this.a.zzay().zzj().zzb("Processing queued up service tasks", Integer.valueOf(this.h.size()));
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e) {
                this.a.zzay().zzd().zzb("Task exception while flushing queue", e);
            }
        }
        this.h.clear();
        this.i.a();
    }

    @WorkerThread
    public final void i() {
        zzg();
        xn4 xn4Var = this.g;
        xn4Var.b = xn4Var.a.elapsedRealtime();
        jm4 jm4Var = this.f;
        this.a.zzf();
        jm4Var.c(zzdw.zzI.zza(null).longValue());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<java.lang.Runnable>] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<java.lang.Runnable>] */
    @WorkerThread
    public final void j(Runnable runnable) {
        zzg();
        if (zzL()) {
            runnable.run();
            return;
        }
        int size = this.h.size();
        this.a.zzf();
        if (size >= 1000) {
            s6.e(this.a, "Discarding data. Max runnable queue size reached");
            return;
        }
        this.h.add(runnable);
        this.i.c(60000L);
        m();
    }

    public final void k() {
        this.a.zzaw();
    }

    @WorkerThread
    public final void m() {
        zzg();
        zza();
        if (zzL()) {
            return;
        }
        if (f()) {
            this.c.zzc();
            return;
        }
        if (this.a.zzf().e()) {
            return;
        }
        this.a.zzaw();
        List<ResolveInfo> listQueryIntentServices = this.a.zzau().getPackageManager().queryIntentServices(new Intent().setClassName(this.a.zzau(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
            s6.e(this.a, "Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextZzau = this.a.zzau();
        this.a.zzaw();
        intent.setComponent(new ComponentName(contextZzau, "com.google.android.gms.measurement.AppMeasurementService"));
        this.c.zzb(intent);
    }

    @WorkerThread
    public final void zzB(com.google.android.gms.internal.measurement.zzcf zzcfVar, zzat zzatVar, String str) {
        zzg();
        zza();
        if (this.a.zzv().zzo(12451000) == 0) {
            j(new km4(this, zzatVar, str, zzcfVar));
        } else {
            b7.c(this.a, "Not bundling data. Service unavailable or out of date");
            this.a.zzv().zzR(zzcfVar, new byte[0]);
        }
    }

    @WorkerThread
    public final void zzH(Bundle bundle) {
        zzg();
        zza();
        j(new hm4(this, g(false), bundle));
    }

    @WorkerThread
    public final boolean zzL() {
        zzg();
        zza();
        return this.d != null;
    }

    @WorkerThread
    public final void zzs() {
        zzg();
        zza();
        this.c.zzd();
        try {
            ConnectionTracker.getInstance().unbindService(this.a.zzau(), this.c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.d = null;
    }

    @WorkerThread
    public final void zzt(com.google.android.gms.internal.measurement.zzcf zzcfVar) {
        zzg();
        zza();
        j(new gm4(this, g(false), zzcfVar));
    }

    @WorkerThread
    public final void zzu(AtomicReference<String> atomicReference) {
        zzg();
        zza();
        j(new em4(this, atomicReference, g(false)));
    }
}
