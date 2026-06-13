package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import defpackage.ck4;
import defpackage.m64;
import defpackage.r64;
import defpackage.x64;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzav {
    public final zzbg<zzam> a;
    public final Context b;
    public boolean c = false;
    public final Map<ListenerHolder.ListenerKey<LocationListener>, x64> d = new HashMap();
    public final Map<ListenerHolder.ListenerKey, r64> e = new HashMap();
    public final Map<ListenerHolder.ListenerKey<LocationCallback>, m64> f = new HashMap();

    public zzav(Context context, zzbg<zzam> zzbgVar) {
        this.b = context;
        this.a = zzbgVar;
    }

    public final Location zza(String str) {
        ((ck4) this.a).a.a();
        return ((ck4) this.a).a().zzn(str);
    }

    @Deprecated
    public final Location zzb() {
        ((ck4) this.a).a.a();
        return ((ck4) this.a).a().zzm();
    }

    public final LocationAvailability zzc() {
        ((ck4) this.a).a.a();
        return ((ck4) this.a).a().zzs(this.b.getPackageName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey<com.google.android.gms.location.LocationListener>, x64>] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey<com.google.android.gms.location.LocationListener>, x64>] */
    public final void zzd(LocationRequest locationRequest, ListenerHolder<LocationListener> listenerHolder, zzai zzaiVar) {
        x64 x64Var;
        x64 x64Var2;
        ((ck4) this.a).a.a();
        ListenerHolder.ListenerKey<LocationListener> listenerKey = listenerHolder.getListenerKey();
        if (listenerKey == null) {
            x64Var2 = null;
        } else {
            synchronized (this.d) {
                x64Var = (x64) this.d.get(listenerKey);
                if (x64Var == null) {
                    x64Var = new x64(listenerHolder);
                }
                this.d.put(listenerKey, x64Var);
            }
            x64Var2 = x64Var;
        }
        if (x64Var2 == null) {
            return;
        }
        ((ck4) this.a).a().zzo(new zzbc(1, zzba.zza(null, locationRequest), x64Var2, null, null, zzaiVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey<com.google.android.gms.location.LocationCallback>, m64>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey<com.google.android.gms.location.LocationCallback>, m64>] */
    public final void zze(zzba zzbaVar, ListenerHolder<LocationCallback> listenerHolder, zzai zzaiVar) {
        m64 m64Var;
        ((ck4) this.a).a.a();
        ListenerHolder.ListenerKey<LocationCallback> listenerKey = listenerHolder.getListenerKey();
        if (listenerKey == null) {
            m64Var = null;
        } else {
            synchronized (this.f) {
                m64 m64Var2 = (m64) this.f.get(listenerKey);
                if (m64Var2 == null) {
                    m64Var2 = new m64(listenerHolder);
                }
                m64Var = m64Var2;
                this.f.put(listenerKey, m64Var);
            }
        }
        m64 m64Var3 = m64Var;
        if (m64Var3 == null) {
            return;
        }
        ((ck4) this.a).a().zzo(new zzbc(1, zzbaVar, null, null, m64Var3, zzaiVar));
    }

    public final void zzf(zzba zzbaVar, PendingIntent pendingIntent, zzai zzaiVar) {
        ((ck4) this.a).a.a();
        ((ck4) this.a).a().zzo(zzbc.zzb(zzbaVar, pendingIntent, zzaiVar));
    }

    public final void zzg(LocationRequest locationRequest, PendingIntent pendingIntent, zzai zzaiVar) {
        ((ck4) this.a).a.a();
        ((ck4) this.a).a().zzo(zzbc.zzb(zzba.zza(null, locationRequest), pendingIntent, zzaiVar));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey<com.google.android.gms.location.LocationListener>, x64>] */
    public final void zzh(ListenerHolder.ListenerKey<LocationListener> listenerKey, zzai zzaiVar) {
        ((ck4) this.a).a.a();
        Preconditions.checkNotNull(listenerKey, "Invalid null listener key");
        synchronized (this.d) {
            x64 x64Var = (x64) this.d.remove(listenerKey);
            if (x64Var != null) {
                synchronized (x64Var) {
                    x64Var.a.clear();
                }
                ((ck4) this.a).a().zzo(zzbc.zza(x64Var, zzaiVar));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey<com.google.android.gms.location.LocationCallback>, m64>] */
    public final void zzi(ListenerHolder.ListenerKey<LocationCallback> listenerKey, zzai zzaiVar) {
        ((ck4) this.a).a.a();
        Preconditions.checkNotNull(listenerKey, "Invalid null listener key");
        synchronized (this.f) {
            m64 m64Var = (m64) this.f.remove(listenerKey);
            if (m64Var != null) {
                synchronized (m64Var) {
                    m64Var.a.clear();
                }
                ((ck4) this.a).a().zzo(zzbc.zzc(m64Var, zzaiVar));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzj(PendingIntent pendingIntent, zzai zzaiVar) {
        ((ck4) this.a).a.a();
        ((ck4) this.a).a().zzo(new zzbc(2, null, null, pendingIntent, null, zzaiVar));
    }

    public final void zzk(boolean z) {
        ((ck4) this.a).a.a();
        ((ck4) this.a).a().zzp(z);
        this.c = z;
    }

    public final void zzl(Location location) {
        ((ck4) this.a).a.a();
        ((ck4) this.a).a().zzq(location);
    }

    public final void zzm(zzai zzaiVar) {
        ((ck4) this.a).a.a();
        ((ck4) this.a).a().zzr(zzaiVar);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey<com.google.android.gms.location.LocationCallback>, m64>] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey<com.google.android.gms.location.LocationCallback>, m64>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey<com.google.android.gms.location.LocationListener>, x64>] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey, r64>] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey<com.google.android.gms.location.LocationListener>, x64>] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey, r64>] */
    public final void zzn() {
        synchronized (this.d) {
            for (x64 x64Var : this.d.values()) {
                if (x64Var != null) {
                    ((ck4) this.a).a().zzo(zzbc.zza(x64Var, null));
                }
            }
            this.d.clear();
        }
        synchronized (this.f) {
            for (m64 m64Var : this.f.values()) {
                if (m64Var != null) {
                    ((ck4) this.a).a().zzo(zzbc.zzc(m64Var, null));
                }
            }
            this.f.clear();
        }
        synchronized (this.e) {
            for (r64 r64Var : this.e.values()) {
                if (r64Var != null) {
                    ((ck4) this.a).a().zzu(new zzl(2, null, r64Var, null));
                }
            }
            this.e.clear();
        }
    }

    public final void zzo() {
        if (this.c) {
            zzk(false);
        }
    }
}
