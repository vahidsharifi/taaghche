package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhb extends zzfu<zzhb> implements Cloneable {
    public static volatile zzhb[] e;
    public String c = "";
    public String d = "";

    public zzhb() {
        this.b = null;
        this.a = -1;
    }

    public static zzhb[] zzge() {
        if (e == null) {
            synchronized (zzfy.zzrr) {
                if (e == null) {
                    e = new zzhb[0];
                }
            }
        }
        return e;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final int b() {
        super.b();
        String str = this.c;
        int iZzb = 0;
        if (str != null && !str.equals("")) {
            iZzb = 0 + zzfs.zzb(1, this.c);
        }
        String str2 = this.d;
        return (str2 == null || str2.equals("")) ? iZzb : iZzb + zzfs.zzb(2, this.d);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final Object clone() {
        try {
            return (zzhb) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhb)) {
            return false;
        }
        zzhb zzhbVar = (zzhb) obj;
        String str = this.c;
        if (str == null) {
            if (zzhbVar.c != null) {
                return false;
            }
        } else if (!str.equals(zzhbVar.c)) {
            return false;
        }
        String str2 = this.d;
        if (str2 == null) {
            if (zzhbVar.d != null) {
                return false;
            }
        } else if (!str2.equals(zzhbVar.d)) {
            return false;
        }
        zzfw zzfwVar = this.b;
        if (zzfwVar != null && !zzfwVar.isEmpty()) {
            return this.b.equals(zzhbVar.b);
        }
        zzfw zzfwVar2 = zzhbVar.b;
        return zzfwVar2 == null || zzfwVar2.isEmpty();
    }

    public final int hashCode() {
        String str = this.c;
        int iHashCode = 0;
        int iHashCode2 = (553293703 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        zzfw zzfwVar = this.b;
        if (zzfwVar != null && !zzfwVar.isEmpty()) {
            iHashCode = this.b.hashCode();
        }
        return iHashCode3 + iHashCode;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final void zza(zzfs zzfsVar) throws zzft {
        String str = this.c;
        if (str != null && !str.equals("")) {
            zzfsVar.zza(1, this.c);
        }
        String str2 = this.d;
        if (str2 != null && !str2.equals("")) {
            zzfsVar.zza(2, this.d);
        }
        super.zza(zzfsVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu
    /* JADX INFO: renamed from: zzeo */
    public final /* synthetic */ zzfu clone() {
        return (zzhb) clone();
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    /* JADX INFO: renamed from: zzep */
    public final /* synthetic */ zzfz clone() {
        return (zzhb) clone();
    }
}
