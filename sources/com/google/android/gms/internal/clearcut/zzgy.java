package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgy extends zzfu<zzgy> implements Cloneable {
    public String[] c;
    public String[] d;
    public int[] e;
    public long[] f;
    public long[] g;

    public zzgy() {
        String[] strArr = zzgb.zzsc;
        this.c = strArr;
        this.d = strArr;
        this.e = zzgb.zzrx;
        long[] jArr = zzgb.zzry;
        this.f = jArr;
        this.g = jArr;
        this.b = null;
        this.a = -1;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final int b() {
        int length;
        long[] jArr;
        int[] iArr;
        super.b();
        String[] strArr = this.c;
        int i = 0;
        if (strArr == null || strArr.length <= 0) {
            length = 0;
        } else {
            int i2 = 0;
            int iZzh = 0;
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.c;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    i3++;
                    iZzh += zzfs.zzh(str);
                }
                i2++;
            }
            length = (i3 * 1) + iZzh + 0;
        }
        String[] strArr3 = this.d;
        if (strArr3 != null && strArr3.length > 0) {
            int i4 = 0;
            int iZzh2 = 0;
            int i5 = 0;
            while (true) {
                String[] strArr4 = this.d;
                if (i4 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i4];
                if (str2 != null) {
                    i5++;
                    iZzh2 += zzfs.zzh(str2);
                }
                i4++;
            }
            length = length + iZzh2 + (i5 * 1);
        }
        int[] iArr2 = this.e;
        if (iArr2 != null && iArr2.length > 0) {
            int i6 = 0;
            int iZzs = 0;
            while (true) {
                iArr = this.e;
                if (i6 >= iArr.length) {
                    break;
                }
                iZzs += zzfs.zzs(iArr[i6]);
                i6++;
            }
            length = length + iZzs + (iArr.length * 1);
        }
        long[] jArr2 = this.f;
        if (jArr2 != null && jArr2.length > 0) {
            int i7 = 0;
            int iZzo = 0;
            while (true) {
                jArr = this.f;
                if (i7 >= jArr.length) {
                    break;
                }
                iZzo += zzfs.zzo(jArr[i7]);
                i7++;
            }
            length = length + iZzo + (jArr.length * 1);
        }
        long[] jArr3 = this.g;
        if (jArr3 == null || jArr3.length <= 0) {
            return length;
        }
        int iZzo2 = 0;
        while (true) {
            long[] jArr4 = this.g;
            if (i >= jArr4.length) {
                return length + iZzo2 + (jArr4.length * 1);
            }
            iZzo2 += zzfs.zzo(jArr4[i]);
            i++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final Object clone() {
        try {
            zzgy zzgyVar = (zzgy) super.clone();
            String[] strArr = this.c;
            if (strArr != null && strArr.length > 0) {
                zzgyVar.c = (String[]) strArr.clone();
            }
            String[] strArr2 = this.d;
            if (strArr2 != null && strArr2.length > 0) {
                zzgyVar.d = (String[]) strArr2.clone();
            }
            int[] iArr = this.e;
            if (iArr != null && iArr.length > 0) {
                zzgyVar.e = (int[]) iArr.clone();
            }
            long[] jArr = this.f;
            if (jArr != null && jArr.length > 0) {
                zzgyVar.f = (long[]) jArr.clone();
            }
            long[] jArr2 = this.g;
            if (jArr2 != null && jArr2.length > 0) {
                zzgyVar.g = (long[]) jArr2.clone();
            }
            return zzgyVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgy)) {
            return false;
        }
        zzgy zzgyVar = (zzgy) obj;
        if (!zzfy.equals(this.c, zzgyVar.c) || !zzfy.equals(this.d, zzgyVar.d) || !zzfy.equals(this.e, zzgyVar.e) || !zzfy.equals(this.f, zzgyVar.f) || !zzfy.equals(this.g, zzgyVar.g)) {
            return false;
        }
        zzfw zzfwVar = this.b;
        if (zzfwVar != null && !zzfwVar.isEmpty()) {
            return this.b.equals(zzgyVar.b);
        }
        zzfw zzfwVar2 = zzgyVar.b;
        return zzfwVar2 == null || zzfwVar2.isEmpty();
    }

    public final int hashCode() {
        int iHashCode = (zzfy.hashCode(this.g) + ((zzfy.hashCode(this.f) + ((zzfy.hashCode(this.e) + ((((553293455 + zzfy.hashCode(this.c)) * 31) + zzfy.hashCode(this.d)) * 31)) * 31)) * 31)) * 31;
        zzfw zzfwVar = this.b;
        return iHashCode + ((zzfwVar == null || zzfwVar.isEmpty()) ? 0 : this.b.hashCode());
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    public final void zza(zzfs zzfsVar) throws zzft {
        String[] strArr = this.c;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.c;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    zzfsVar.zza(1, str);
                }
                i2++;
            }
        }
        String[] strArr3 = this.d;
        if (strArr3 != null && strArr3.length > 0) {
            int i3 = 0;
            while (true) {
                String[] strArr4 = this.d;
                if (i3 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i3];
                if (str2 != null) {
                    zzfsVar.zza(2, str2);
                }
                i3++;
            }
        }
        int[] iArr = this.e;
        if (iArr != null && iArr.length > 0) {
            int i4 = 0;
            while (true) {
                int[] iArr2 = this.e;
                if (i4 >= iArr2.length) {
                    break;
                }
                zzfsVar.zzc(3, iArr2[i4]);
                i4++;
            }
        }
        long[] jArr = this.f;
        if (jArr != null && jArr.length > 0) {
            int i5 = 0;
            while (true) {
                long[] jArr2 = this.f;
                if (i5 >= jArr2.length) {
                    break;
                }
                zzfsVar.zzi(4, jArr2[i5]);
                i5++;
            }
        }
        long[] jArr3 = this.g;
        if (jArr3 != null && jArr3.length > 0) {
            while (true) {
                long[] jArr4 = this.g;
                if (i >= jArr4.length) {
                    break;
                }
                zzfsVar.zzi(5, jArr4[i]);
                i++;
            }
        }
        super.zza(zzfsVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu
    /* JADX INFO: renamed from: zzeo */
    public final /* synthetic */ zzfu clone() {
        return (zzgy) clone();
    }

    @Override // com.google.android.gms.internal.clearcut.zzfu, com.google.android.gms.internal.clearcut.zzfz
    /* JADX INFO: renamed from: zzep */
    public final /* synthetic */ zzfz clone() {
        return (zzgy) clone();
    }
}
