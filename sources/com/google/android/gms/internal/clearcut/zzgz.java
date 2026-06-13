package com.google.android.gms.internal.clearcut;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgz extends zzfu<zzgz> implements Cloneable {
    public byte[] c = zzgb.zzse;
    public String d = "";
    public byte[][] e = zzgb.zzsd;

    public zzgz() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final int b() {
        super.b();
        int i = 0;
        int iZzb = !Arrays.equals(this.c, zzgb.zzse) ? zzfs.zzb(1, this.c) + 0 : 0;
        byte[][] bArr = this.e;
        if (bArr != null && bArr.length > 0) {
            int iZzh = 0;
            int i2 = 0;
            while (true) {
                byte[][] bArr2 = this.e;
                if (i >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    i2++;
                    iZzh = zzfs.zzh(bArr3) + iZzh;
                }
                i++;
            }
            iZzb = iZzb + iZzh + (i2 * 1);
        }
        String str = this.d;
        return (str == null || str.equals("")) ? iZzb : iZzb + zzfs.zzb(4, this.d);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final Object clone() {
        try {
            zzgz zzgzVar = (zzgz) super.clone();
            byte[][] bArr = this.e;
            if (bArr != null && bArr.length > 0) {
                zzgzVar.e = (byte[][]) bArr.clone();
            }
            return zzgzVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgz)) {
            return false;
        }
        zzgz zzgzVar = (zzgz) obj;
        if (!Arrays.equals(this.c, zzgzVar.c)) {
            return false;
        }
        String str = this.d;
        if (str == null) {
            if (zzgzVar.d != null) {
                return false;
            }
        } else if (!str.equals(zzgzVar.d)) {
            return false;
        }
        if (!zzfy.zza(this.e, zzgzVar.e)) {
            return false;
        }
        zzfw zzfwVar = this.b;
        if (zzfwVar != null && !zzfwVar.isEmpty()) {
            return this.b.equals(zzgzVar.b);
        }
        zzfw zzfwVar2 = zzgzVar.b;
        return zzfwVar2 == null || zzfwVar2.isEmpty();
    }

    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.c) + 553293486) * 31;
        String str = this.d;
        int iHashCode2 = 0;
        int iZza = (((zzfy.zza(this.e) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31) + 1237) * 31;
        zzfw zzfwVar = this.b;
        if (zzfwVar != null && !zzfwVar.isEmpty()) {
            iHashCode2 = this.b.hashCode();
        }
        return iZza + iHashCode2;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final void zza(zzfs zzfsVar) throws zzft {
        if (!Arrays.equals(this.c, zzgb.zzse)) {
            zzfsVar.zza(1, this.c);
        }
        byte[][] bArr = this.e;
        if (bArr != null && bArr.length > 0) {
            int i = 0;
            while (true) {
                byte[][] bArr2 = this.e;
                if (i >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    zzfsVar.zza(2, bArr3);
                }
                i++;
            }
        }
        String str = this.d;
        if (str != null && !str.equals("")) {
            zzfsVar.zza(4, this.d);
        }
        super.zza(zzfsVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu
    /* JADX INFO: renamed from: zzeo */
    public final /* synthetic */ zzfu clone() {
        return (zzgz) clone();
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    /* JADX INFO: renamed from: zzep */
    public final /* synthetic */ zzfz clone() {
        return (zzgz) clone();
    }
}
