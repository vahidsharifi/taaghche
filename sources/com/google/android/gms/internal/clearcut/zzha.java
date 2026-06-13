package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzge;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzha extends zzfu<zzha> implements Cloneable {
    public byte[] f;
    public zzge.zzd g;
    public String h;
    public String i;
    public zzgy j;
    public String k;
    public zzgz l;
    public String m;
    public int[] n;
    public zzge.zzs o;
    public byte[] zzbjp;
    public long zzbju;
    public byte[] zzbjw;
    public boolean zzbkc;
    public long zzbjf = 0;
    public long zzbjg = 0;
    public String c = "";
    public int zzbji = 0;
    public String d = "";
    public zzhb[] e = zzhb.zzge();

    public zzha() {
        byte[] bArr = zzgb.zzse;
        this.f = bArr;
        this.g = null;
        this.zzbjp = bArr;
        this.h = "";
        this.i = "";
        this.j = null;
        this.k = "";
        this.zzbju = 180000L;
        this.l = null;
        this.zzbjw = bArr;
        this.m = "";
        this.n = zzgb.zzrx;
        this.o = null;
        this.zzbkc = false;
        this.b = null;
        this.a = -1;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final int b() {
        int[] iArr;
        super.b();
        long j = this.zzbjf;
        int i = 0;
        int iZzd = j != 0 ? zzfs.zzd(1, j) + 0 : 0;
        String str = this.c;
        if (str != null && !str.equals("")) {
            iZzd += zzfs.zzb(2, this.c);
        }
        zzhb[] zzhbVarArr = this.e;
        if (zzhbVarArr != null && zzhbVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzhb[] zzhbVarArr2 = this.e;
                if (i2 >= zzhbVarArr2.length) {
                    break;
                }
                zzhb zzhbVar = zzhbVarArr2[i2];
                if (zzhbVar != null) {
                    iZzd += zzfs.zzb(3, zzhbVar);
                }
                i2++;
            }
        }
        byte[] bArr = this.f;
        byte[] bArr2 = zzgb.zzse;
        if (!Arrays.equals(bArr, bArr2)) {
            iZzd += zzfs.zzb(4, this.f);
        }
        if (!Arrays.equals(this.zzbjp, bArr2)) {
            iZzd += zzfs.zzb(6, this.zzbjp);
        }
        zzgy zzgyVar = this.j;
        if (zzgyVar != null) {
            iZzd += zzfs.zzb(7, zzgyVar);
        }
        String str2 = this.h;
        if (str2 != null && !str2.equals("")) {
            iZzd += zzfs.zzb(8, this.h);
        }
        zzge.zzd zzdVar = this.g;
        if (zzdVar != null) {
            iZzd += zzbn.zzc(9, zzdVar);
        }
        int i3 = this.zzbji;
        if (i3 != 0) {
            iZzd += zzfs.zzs(i3) + zzfs.zzr(11);
        }
        String str3 = this.i;
        if (str3 != null && !str3.equals("")) {
            iZzd += zzfs.zzb(13, this.i);
        }
        String str4 = this.k;
        if (str4 != null && !str4.equals("")) {
            iZzd += zzfs.zzb(14, this.k);
        }
        long j2 = this.zzbju;
        if (j2 != 180000) {
            iZzd += zzfs.zzo(zzfs.zzj(j2)) + zzfs.zzr(15);
        }
        zzgz zzgzVar = this.l;
        if (zzgzVar != null) {
            iZzd += zzfs.zzb(16, zzgzVar);
        }
        long j3 = this.zzbjg;
        if (j3 != 0) {
            iZzd += zzfs.zzd(17, j3);
        }
        if (!Arrays.equals(this.zzbjw, bArr2)) {
            iZzd += zzfs.zzb(18, this.zzbjw);
        }
        int[] iArr2 = this.n;
        if (iArr2 != null && iArr2.length > 0) {
            int iZzs = 0;
            while (true) {
                iArr = this.n;
                if (i >= iArr.length) {
                    break;
                }
                iZzs += zzfs.zzs(iArr[i]);
                i++;
            }
            iZzd = iZzd + iZzs + (iArr.length * 2);
        }
        zzge.zzs zzsVar = this.o;
        if (zzsVar != null) {
            iZzd += zzbn.zzc(23, zzsVar);
        }
        String str5 = this.m;
        if (str5 != null && !str5.equals("")) {
            iZzd += zzfs.zzb(24, this.m);
        }
        if (this.zzbkc) {
            iZzd += zzfs.zzr(25) + 1;
        }
        String str6 = this.d;
        return (str6 == null || str6.equals("")) ? iZzd : iZzd + zzfs.zzb(26, this.d);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final Object clone() {
        try {
            zzha zzhaVar = (zzha) super.clone();
            zzhb[] zzhbVarArr = this.e;
            if (zzhbVarArr != null && zzhbVarArr.length > 0) {
                zzhaVar.e = new zzhb[zzhbVarArr.length];
                int i = 0;
                while (true) {
                    zzhb[] zzhbVarArr2 = this.e;
                    if (i >= zzhbVarArr2.length) {
                        break;
                    }
                    if (zzhbVarArr2[i] != null) {
                        zzhaVar.e[i] = (zzhb) zzhbVarArr2[i].clone();
                    }
                    i++;
                }
            }
            zzge.zzd zzdVar = this.g;
            if (zzdVar != null) {
                zzhaVar.g = zzdVar;
            }
            zzgy zzgyVar = this.j;
            if (zzgyVar != null) {
                zzhaVar.j = (zzgy) zzgyVar.clone();
            }
            zzgz zzgzVar = this.l;
            if (zzgzVar != null) {
                zzhaVar.l = (zzgz) zzgzVar.clone();
            }
            int[] iArr = this.n;
            if (iArr != null && iArr.length > 0) {
                zzhaVar.n = (int[]) iArr.clone();
            }
            zzge.zzs zzsVar = this.o;
            if (zzsVar != null) {
                zzhaVar.o = zzsVar;
            }
            return zzhaVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzha)) {
            return false;
        }
        zzha zzhaVar = (zzha) obj;
        if (this.zzbjf != zzhaVar.zzbjf || this.zzbjg != zzhaVar.zzbjg) {
            return false;
        }
        String str = this.c;
        if (str == null) {
            if (zzhaVar.c != null) {
                return false;
            }
        } else if (!str.equals(zzhaVar.c)) {
            return false;
        }
        if (this.zzbji != zzhaVar.zzbji) {
            return false;
        }
        String str2 = this.d;
        if (str2 == null) {
            if (zzhaVar.d != null) {
                return false;
            }
        } else if (!str2.equals(zzhaVar.d)) {
            return false;
        }
        if (!zzfy.equals(this.e, zzhaVar.e) || !Arrays.equals(this.f, zzhaVar.f)) {
            return false;
        }
        zzge.zzd zzdVar = this.g;
        if (zzdVar == null) {
            if (zzhaVar.g != null) {
                return false;
            }
        } else if (!zzdVar.equals(zzhaVar.g)) {
            return false;
        }
        if (!Arrays.equals(this.zzbjp, zzhaVar.zzbjp)) {
            return false;
        }
        String str3 = this.h;
        if (str3 == null) {
            if (zzhaVar.h != null) {
                return false;
            }
        } else if (!str3.equals(zzhaVar.h)) {
            return false;
        }
        String str4 = this.i;
        if (str4 == null) {
            if (zzhaVar.i != null) {
                return false;
            }
        } else if (!str4.equals(zzhaVar.i)) {
            return false;
        }
        zzgy zzgyVar = this.j;
        if (zzgyVar == null) {
            if (zzhaVar.j != null) {
                return false;
            }
        } else if (!zzgyVar.equals(zzhaVar.j)) {
            return false;
        }
        String str5 = this.k;
        if (str5 == null) {
            if (zzhaVar.k != null) {
                return false;
            }
        } else if (!str5.equals(zzhaVar.k)) {
            return false;
        }
        if (this.zzbju != zzhaVar.zzbju) {
            return false;
        }
        zzgz zzgzVar = this.l;
        if (zzgzVar == null) {
            if (zzhaVar.l != null) {
                return false;
            }
        } else if (!zzgzVar.equals(zzhaVar.l)) {
            return false;
        }
        if (!Arrays.equals(this.zzbjw, zzhaVar.zzbjw)) {
            return false;
        }
        String str6 = this.m;
        if (str6 == null) {
            if (zzhaVar.m != null) {
                return false;
            }
        } else if (!str6.equals(zzhaVar.m)) {
            return false;
        }
        if (!zzfy.equals(this.n, zzhaVar.n)) {
            return false;
        }
        zzge.zzs zzsVar = this.o;
        if (zzsVar == null) {
            if (zzhaVar.o != null) {
                return false;
            }
        } else if (!zzsVar.equals(zzhaVar.o)) {
            return false;
        }
        if (this.zzbkc != zzhaVar.zzbkc) {
            return false;
        }
        zzfw zzfwVar = this.b;
        if (zzfwVar != null && !zzfwVar.isEmpty()) {
            return this.b.equals(zzhaVar.b);
        }
        zzfw zzfwVar2 = zzhaVar.b;
        return zzfwVar2 == null || zzfwVar2.isEmpty();
    }

    public final int hashCode() {
        long j = this.zzbjf;
        long j2 = this.zzbjg;
        int i = (((553293672 + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31 * 31;
        String str = this.c;
        int iHashCode = 0;
        int iHashCode2 = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.zzbji) * 31;
        String str2 = this.d;
        int iHashCode3 = Arrays.hashCode(this.f) + ((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31 * 31) + 1237) * 31) + zzfy.hashCode(this.e)) * 31);
        zzge.zzd zzdVar = this.g;
        int iHashCode4 = (Arrays.hashCode(this.zzbjp) + (((iHashCode3 * 31) + (zzdVar == null ? 0 : zzdVar.hashCode())) * 31)) * 31;
        String str3 = this.h;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode6 = iHashCode5 + (str4 == null ? 0 : str4.hashCode());
        zzgy zzgyVar = this.j;
        int iHashCode7 = ((iHashCode6 * 31) + (zzgyVar == null ? 0 : zzgyVar.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        long j3 = this.zzbju;
        zzgz zzgzVar = this.l;
        int iHashCode9 = (Arrays.hashCode(this.zzbjw) + ((((iHashCode8 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (zzgzVar == null ? 0 : zzgzVar.hashCode())) * 31)) * 31;
        String str6 = this.m;
        int iHashCode10 = (zzfy.hashCode(this.n) + ((iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31 * 31)) * 31;
        zzge.zzs zzsVar = this.o;
        int iHashCode11 = ((((iHashCode10 * 31) + (zzsVar == null ? 0 : zzsVar.hashCode())) * 31) + (this.zzbkc ? 1231 : 1237)) * 31;
        zzfw zzfwVar = this.b;
        if (zzfwVar != null && !zzfwVar.isEmpty()) {
            iHashCode = this.b.hashCode();
        }
        return iHashCode11 + iHashCode;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final void zza(zzfs zzfsVar) throws zzft {
        long j = this.zzbjf;
        if (j != 0) {
            zzfsVar.zzi(1, j);
        }
        String str = this.c;
        if (str != null && !str.equals("")) {
            zzfsVar.zza(2, this.c);
        }
        zzhb[] zzhbVarArr = this.e;
        int i = 0;
        if (zzhbVarArr != null && zzhbVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzhb[] zzhbVarArr2 = this.e;
                if (i2 >= zzhbVarArr2.length) {
                    break;
                }
                zzhb zzhbVar = zzhbVarArr2[i2];
                if (zzhbVar != null) {
                    zzfsVar.zza(3, zzhbVar);
                }
                i2++;
            }
        }
        byte[] bArr = this.f;
        byte[] bArr2 = zzgb.zzse;
        if (!Arrays.equals(bArr, bArr2)) {
            zzfsVar.zza(4, this.f);
        }
        if (!Arrays.equals(this.zzbjp, bArr2)) {
            zzfsVar.zza(6, this.zzbjp);
        }
        zzgy zzgyVar = this.j;
        if (zzgyVar != null) {
            zzfsVar.zza(7, zzgyVar);
        }
        String str2 = this.h;
        if (str2 != null && !str2.equals("")) {
            zzfsVar.zza(8, this.h);
        }
        zzge.zzd zzdVar = this.g;
        if (zzdVar != null) {
            zzfsVar.zze(9, zzdVar);
        }
        int i3 = this.zzbji;
        if (i3 != 0) {
            zzfsVar.zzc(11, i3);
        }
        String str3 = this.i;
        if (str3 != null && !str3.equals("")) {
            zzfsVar.zza(13, this.i);
        }
        String str4 = this.k;
        if (str4 != null && !str4.equals("")) {
            zzfsVar.zza(14, this.k);
        }
        long j2 = this.zzbju;
        if (j2 != 180000) {
            zzfsVar.zzb(15, 0);
            zzfsVar.zzn(zzfs.zzj(j2));
        }
        zzgz zzgzVar = this.l;
        if (zzgzVar != null) {
            zzfsVar.zza(16, zzgzVar);
        }
        long j3 = this.zzbjg;
        if (j3 != 0) {
            zzfsVar.zzi(17, j3);
        }
        if (!Arrays.equals(this.zzbjw, bArr2)) {
            zzfsVar.zza(18, this.zzbjw);
        }
        int[] iArr = this.n;
        if (iArr != null && iArr.length > 0) {
            while (true) {
                int[] iArr2 = this.n;
                if (i >= iArr2.length) {
                    break;
                }
                zzfsVar.zzc(20, iArr2[i]);
                i++;
            }
        }
        zzge.zzs zzsVar = this.o;
        if (zzsVar != null) {
            zzfsVar.zze(23, zzsVar);
        }
        String str5 = this.m;
        if (str5 != null && !str5.equals("")) {
            zzfsVar.zza(24, this.m);
        }
        boolean z = this.zzbkc;
        if (z) {
            zzfsVar.zzb(25, z);
        }
        String str6 = this.d;
        if (str6 != null && !str6.equals("")) {
            zzfsVar.zza(26, this.d);
        }
        super.zza(zzfsVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu
    /* JADX INFO: renamed from: zzeo */
    public final /* synthetic */ zzfu clone() {
        return (zzha) clone();
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    /* JADX INFO: renamed from: zzep */
    public final /* synthetic */ zzfz clone() {
        return (zzha) clone();
    }
}
