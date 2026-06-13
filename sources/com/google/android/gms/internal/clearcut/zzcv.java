package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes2.dex */
public class zzcv {
    public volatile zzdo a;
    public volatile zzbb b;

    static {
        zzbt.zzan();
    }

    public final zzdo a(zzdo zzdoVar) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    try {
                        this.a = zzdoVar;
                        this.b = zzbb.zzfi;
                    } catch (zzco unused) {
                        this.a = zzdoVar;
                        this.b = zzbb.zzfi;
                    }
                }
            }
        }
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcv)) {
            return false;
        }
        zzcv zzcvVar = (zzcv) obj;
        zzdo zzdoVar = this.a;
        zzdo zzdoVar2 = zzcvVar.a;
        return (zzdoVar == null && zzdoVar2 == null) ? zzr().equals(zzcvVar.zzr()) : (zzdoVar == null || zzdoVar2 == null) ? zzdoVar != null ? zzdoVar.equals(zzcvVar.a(zzdoVar.zzbe())) : a(zzdoVar2.zzbe()).equals(zzdoVar2) : zzdoVar.equals(zzdoVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zzas() {
        if (this.b != null) {
            return this.b.size();
        }
        if (this.a != null) {
            return this.a.zzas();
        }
        return 0;
    }

    public final zzdo zzi(zzdo zzdoVar) {
        zzdo zzdoVar2 = this.a;
        this.b = null;
        this.a = zzdoVar;
        return zzdoVar2;
    }

    public final zzbb zzr() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            if (this.b != null) {
                return this.b;
            }
            this.b = this.a == null ? zzbb.zzfi : this.a.zzr();
            return this.b;
        }
    }
}
