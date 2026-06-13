package com.google.android.gms.internal.places;

/* JADX INFO: loaded from: classes2.dex */
public class zzbp {
    public volatile zzck a;
    public volatile zzw b;

    static {
        zzap.zzao();
    }

    public final zzck a(zzck zzckVar) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    try {
                        this.a = zzckVar;
                        this.b = zzw.zzeg;
                    } catch (zzbk unused) {
                        this.a = zzckVar;
                        this.b = zzw.zzeg;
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
        if (!(obj instanceof zzbp)) {
            return false;
        }
        zzbp zzbpVar = (zzbp) obj;
        zzck zzckVar = this.a;
        zzck zzckVar2 = zzbpVar.a;
        return (zzckVar == null && zzckVar2 == null) ? zzv().equals(zzbpVar.zzv()) : (zzckVar == null || zzckVar2 == null) ? zzckVar != null ? zzckVar.equals(zzbpVar.a(zzckVar.zzbg())) : a(zzckVar2.zzbg()).equals(zzckVar2) : zzckVar.equals(zzckVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zzbh() {
        if (this.b != null) {
            return this.b.size();
        }
        if (this.a != null) {
            return this.a.zzbh();
        }
        return 0;
    }

    public final zzck zzj(zzck zzckVar) {
        zzck zzckVar2 = this.a;
        this.b = null;
        this.a = zzckVar;
        return zzckVar2;
    }

    public final zzw zzv() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            if (this.b != null) {
                return this.b;
            }
            if (this.a == null) {
                this.b = zzw.zzeg;
            } else {
                this.b = this.a.zzv();
            }
            return this.b;
        }
    }
}
