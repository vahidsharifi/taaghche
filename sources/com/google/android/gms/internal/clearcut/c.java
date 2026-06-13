package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzcg;
import defpackage.a94;
import defpackage.e94;
import defpackage.k84;
import defpackage.ke4;
import defpackage.nh4;
import defpackage.v84;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends v84<zzcg.a> {
    @Override // defpackage.v84
    public final e94<zzcg.a> a(Object obj) {
        return ((zzcg.zzd) obj).zzjv;
    }

    /* JADX WARN: Incorrect return type in method signature: (Ljava/util/Map$Entry<**>;)I */
    @Override // defpackage.v84
    public final void b(Map.Entry entry) {
        ((zzcg.a) entry.getKey()).getClass();
    }

    @Override // defpackage.v84
    public final void c(nh4 nh4Var, Map.Entry<?, ?> entry) {
        switch (a94.a[((zzcg.a) entry.getKey()).a.ordinal()]) {
            case 1:
                ((k84) nh4Var).a(66321687, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                ((k84) nh4Var).b(66321687, ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                ((k84) nh4Var).o(66321687, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((k84) nh4Var).c(66321687, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                ((k84) nh4Var).j(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                ((k84) nh4Var).k(66321687, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                ((k84) nh4Var).n(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                ((k84) nh4Var).i(66321687, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                ((k84) nh4Var).l(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                ((k84) nh4Var).q(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                ((k84) nh4Var).p(66321687, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                ((k84) nh4Var).m(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                ((k84) nh4Var).g(66321687, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                ((k84) nh4Var).j(66321687, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                ((k84) nh4Var).d(66321687, (zzbb) entry.getValue());
                break;
            case 16:
                ((k84) nh4Var).a.zza(66321687, (String) entry.getValue());
                break;
            case 17:
                ((k84) nh4Var).h(66321687, entry.getValue(), ke4.c.a(entry.getValue().getClass()));
                break;
            case 18:
                ((k84) nh4Var).f(66321687, entry.getValue(), ke4.c.a(entry.getValue().getClass()));
                break;
        }
    }

    @Override // defpackage.v84
    public final e94<zzcg.a> d(Object obj) {
        zzcg.zzd zzdVar = (zzcg.zzd) obj;
        e94<zzcg.a> e94Var = zzdVar.zzjv;
        if (!e94Var.b) {
            return e94Var;
        }
        e94<zzcg.a> e94Var2 = (e94) e94Var.clone();
        zzdVar.zzjv = e94Var2;
        return e94Var2;
    }

    @Override // defpackage.v84
    public final void e(Object obj) {
        ((zzcg.zzd) obj).zzjv.m();
    }

    @Override // defpackage.v84
    public final boolean f(zzdo zzdoVar) {
        return zzdoVar instanceof zzcg.zzd;
    }
}
