package com.google.android.gms.internal.gtm;

import androidx.exifinterface.media.ExifInterface;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzsn extends zzsp {
    private final byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private int zze;

    public zzsn(ByteBuffer byteBuffer, boolean z) {
        super(null);
        this.zza = byteBuffer.array();
        this.zzb = byteBuffer.position() + byteBuffer.arrayOffset();
        this.zzc = byteBuffer.limit() + byteBuffer.arrayOffset();
    }

    private final byte zzU() throws zzvk {
        int i = this.zzb;
        if (i == this.zzc) {
            throw zzvk.zzj();
        }
        byte[] bArr = this.zza;
        this.zzb = i + 1;
        return bArr[i];
    }

    private final int zzV() throws zzvk {
        zzad(4);
        return zzW();
    }

    private final int zzW() {
        int i = this.zzb;
        byte[] bArr = this.zza;
        this.zzb = i + 4;
        return ((bArr[i + 3] & ExifInterface.MARKER) << 24) | (bArr[i] & ExifInterface.MARKER) | ((bArr[i + 1] & ExifInterface.MARKER) << 8) | ((bArr[i + 2] & ExifInterface.MARKER) << 16);
    }

    private final int zzX() throws zzvk {
        int i;
        int i2 = this.zzb;
        int i3 = this.zzc;
        if (i3 == i2) {
            throw zzvk.zzj();
        }
        byte[] bArr = this.zza;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            this.zzb = i4;
            return b;
        }
        if (i3 - i4 < 9) {
            return (int) zzaa();
        }
        int i5 = i4 + 1;
        int i6 = b ^ (bArr[i4] << 7);
        if (i6 < 0) {
            i = i6 ^ (-128);
        } else {
            int i7 = i5 + 1;
            int i8 = i6 ^ (bArr[i5] << 14);
            if (i8 >= 0) {
                i = i8 ^ 16256;
            } else {
                i5 = i7 + 1;
                int i9 = i8 ^ (bArr[i7] << 21);
                if (i9 < 0) {
                    i = i9 ^ (-2080896);
                } else {
                    i7 = i5 + 1;
                    byte b2 = bArr[i5];
                    i = (i9 ^ (b2 << 28)) ^ 266354560;
                    if (b2 < 0) {
                        i5 = i7 + 1;
                        if (bArr[i7] < 0) {
                            i7 = i5 + 1;
                            if (bArr[i5] < 0) {
                                i5 = i7 + 1;
                                if (bArr[i7] < 0) {
                                    i7 = i5 + 1;
                                    if (bArr[i5] < 0) {
                                        i5 = i7 + 1;
                                        if (bArr[i7] < 0) {
                                            throw zzvk.zze();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            i5 = i7;
        }
        this.zzb = i5;
        return i;
    }

    private final long zzY() throws zzvk {
        zzad(8);
        return zzZ();
    }

    private final long zzZ() {
        int i = this.zzb;
        byte[] bArr = this.zza;
        this.zzb = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    private final long zzaa() throws zzvk {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bZzU = zzU();
            j |= ((long) (bZzU & 127)) << i;
            if ((bZzU & 128) == 0) {
                return j;
            }
        }
        throw zzvk.zze();
    }

    private final <T> T zzab(zzwx<T> zzwxVar, zzuj zzujVar) {
        int i = this.zze;
        this.zze = ((this.zzd >>> 3) << 3) | 4;
        try {
            T tZze = zzwxVar.zze();
            zzwxVar.zzh(tZze, this, zzujVar);
            zzwxVar.zzf(tZze);
            if (this.zzd == this.zze) {
                return tZze;
            }
            throw zzvk.zzg();
        } finally {
            this.zze = i;
        }
    }

    private final <T> T zzac(zzwx<T> zzwxVar, zzuj zzujVar) throws zzvk {
        int iZzX = zzX();
        zzad(iZzX);
        int i = this.zzc;
        int i2 = this.zzb + iZzX;
        this.zzc = i2;
        try {
            T tZze = zzwxVar.zze();
            zzwxVar.zzh(tZze, this, zzujVar);
            zzwxVar.zzf(tZze);
            if (this.zzb == i2) {
                return tZze;
            }
            throw zzvk.zzg();
        } finally {
            this.zzc = i;
        }
    }

    private final void zzad(int i) throws zzvk {
        if (i < 0 || i > this.zzc - this.zzb) {
            throw zzvk.zzj();
        }
    }

    private final void zzae(int i) throws zzvk {
        if (this.zzb != i) {
            throw zzvk.zzj();
        }
    }

    private final void zzaf(int i) throws zzvj {
        if ((this.zzd & 7) != i) {
            throw zzvk.zza();
        }
    }

    private final void zzag(int i) throws zzvk {
        zzad(i);
        this.zzb += i;
    }

    private final void zzah(int i) throws zzvk {
        zzad(i);
        if ((i & 3) != 0) {
            throw zzvk.zzg();
        }
    }

    private final void zzai(int i) throws zzvk {
        zzad(i);
        if ((i & 7) != 0) {
            throw zzvk.zzg();
        }
    }

    private final boolean zzaj() {
        return this.zzb == this.zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzA(List<Double> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzug)) {
            int i3 = this.zzd & 7;
            if (i3 == 1) {
                do {
                    list.add(Double.valueOf(zza()));
                    if (zzaj()) {
                        return;
                    } else {
                        i = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i;
                return;
            }
            if (i3 != 2) {
                throw zzvk.zza();
            }
            int iZzX = zzX();
            zzai(iZzX);
            int i4 = this.zzb + iZzX;
            while (this.zzb < i4) {
                list.add(Double.valueOf(Double.longBitsToDouble(zzZ())));
            }
            return;
        }
        zzug zzugVar = (zzug) list;
        int i5 = this.zzd & 7;
        if (i5 == 1) {
            do {
                zzugVar.zze(zza());
                if (zzaj()) {
                    return;
                } else {
                    i2 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i2;
            return;
        }
        if (i5 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = zzX();
        zzai(iZzX2);
        int i6 = this.zzb + iZzX2;
        while (this.zzb < i6) {
            zzugVar.zze(Double.longBitsToDouble(zzZ()));
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzB(List<Integer> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzva)) {
            int i3 = this.zzd & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw zzvk.zza();
                }
                int iZzX = this.zzb + zzX();
                while (this.zzb < iZzX) {
                    list.add(Integer.valueOf(zzX()));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zze()));
                if (zzaj()) {
                    return;
                } else {
                    i = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i;
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i4 = this.zzd & 7;
        if (i4 != 0) {
            if (i4 != 2) {
                throw zzvk.zza();
            }
            int iZzX2 = this.zzb + zzX();
            while (this.zzb < iZzX2) {
                zzvaVar.zzh(zzX());
            }
            return;
        }
        do {
            zzvaVar.zzh(zze());
            if (zzaj()) {
                return;
            } else {
                i2 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzC(List<Integer> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzva)) {
            int i3 = this.zzd & 7;
            if (i3 == 2) {
                int iZzX = zzX();
                zzah(iZzX);
                int i4 = this.zzb + iZzX;
                while (this.zzb < i4) {
                    list.add(Integer.valueOf(zzW()));
                }
                return;
            }
            if (i3 != 5) {
                throw zzvk.zza();
            }
            do {
                list.add(Integer.valueOf(zzf()));
                if (zzaj()) {
                    return;
                } else {
                    i = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i;
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i5 = this.zzd & 7;
        if (i5 == 2) {
            int iZzX2 = zzX();
            zzah(iZzX2);
            int i6 = this.zzb + iZzX2;
            while (this.zzb < i6) {
                zzvaVar.zzh(zzW());
            }
            return;
        }
        if (i5 != 5) {
            throw zzvk.zza();
        }
        do {
            zzvaVar.zzh(zzf());
            if (zzaj()) {
                return;
            } else {
                i2 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzD(List<Long> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzvz)) {
            int i3 = this.zzd & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(zzk()));
                    if (zzaj()) {
                        return;
                    } else {
                        i = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i;
                return;
            }
            if (i3 != 2) {
                throw zzvk.zza();
            }
            int iZzX = zzX();
            zzai(iZzX);
            int i4 = this.zzb + iZzX;
            while (this.zzb < i4) {
                list.add(Long.valueOf(zzZ()));
            }
            return;
        }
        zzvz zzvzVar = (zzvz) list;
        int i5 = this.zzd & 7;
        if (i5 == 1) {
            do {
                zzvzVar.zzf(zzk());
                if (zzaj()) {
                    return;
                } else {
                    i2 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i2;
            return;
        }
        if (i5 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = zzX();
        zzai(iZzX2);
        int i6 = this.zzb + iZzX2;
        while (this.zzb < i6) {
            zzvzVar.zzf(zzZ());
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzE(List<Float> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzuq)) {
            int i3 = this.zzd & 7;
            if (i3 == 2) {
                int iZzX = zzX();
                zzah(iZzX);
                int i4 = this.zzb + iZzX;
                while (this.zzb < i4) {
                    list.add(Float.valueOf(Float.intBitsToFloat(zzW())));
                }
                return;
            }
            if (i3 != 5) {
                throw zzvk.zza();
            }
            do {
                list.add(Float.valueOf(zzb()));
                if (zzaj()) {
                    return;
                } else {
                    i = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i;
            return;
        }
        zzuq zzuqVar = (zzuq) list;
        int i5 = this.zzd & 7;
        if (i5 == 2) {
            int iZzX2 = zzX();
            zzah(iZzX2);
            int i6 = this.zzb + iZzX2;
            while (this.zzb < i6) {
                zzuqVar.zze(Float.intBitsToFloat(zzW()));
            }
            return;
        }
        if (i5 != 5) {
            throw zzvk.zza();
        }
        do {
            zzuqVar.zze(zzb());
            if (zzaj()) {
                return;
            } else {
                i2 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> void zzF(List<T> list, zzwx<T> zzwxVar, zzuj zzujVar) throws zzvj {
        int i;
        int i2 = this.zzd;
        if ((i2 & 7) != 3) {
            throw zzvk.zza();
        }
        do {
            list.add(zzab(zzwxVar, zzujVar));
            if (zzaj()) {
                return;
            } else {
                i = this.zzb;
            }
        } while (zzX() == i2);
        this.zzb = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzG(List<Integer> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzva)) {
            int i3 = this.zzd & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(zzg()));
                    if (zzaj()) {
                        return;
                    } else {
                        i = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i;
                return;
            }
            if (i3 != 2) {
                throw zzvk.zza();
            }
            int iZzX = this.zzb + zzX();
            while (this.zzb < iZzX) {
                list.add(Integer.valueOf(zzX()));
            }
            zzae(iZzX);
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i4 = this.zzd & 7;
        if (i4 == 0) {
            do {
                zzvaVar.zzh(zzg());
                if (zzaj()) {
                    return;
                } else {
                    i2 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i2;
            return;
        }
        if (i4 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = this.zzb + zzX();
        while (this.zzb < iZzX2) {
            zzvaVar.zzh(zzX());
        }
        zzae(iZzX2);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzH(List<Long> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzvz)) {
            int i3 = this.zzd & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(zzl()));
                    if (zzaj()) {
                        return;
                    } else {
                        i = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i;
                return;
            }
            if (i3 != 2) {
                throw zzvk.zza();
            }
            int iZzX = this.zzb + zzX();
            while (this.zzb < iZzX) {
                list.add(Long.valueOf(zzp()));
            }
            zzae(iZzX);
            return;
        }
        zzvz zzvzVar = (zzvz) list;
        int i4 = this.zzd & 7;
        if (i4 == 0) {
            do {
                zzvzVar.zzf(zzl());
                if (zzaj()) {
                    return;
                } else {
                    i2 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i2;
            return;
        }
        if (i4 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = this.zzb + zzX();
        while (this.zzb < iZzX2) {
            zzvzVar.zzf(zzp());
        }
        zzae(iZzX2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> void zzI(List<T> list, zzwx<T> zzwxVar, zzuj zzujVar) throws zzvj {
        int i;
        int i2 = this.zzd;
        if ((i2 & 7) != 2) {
            throw zzvk.zza();
        }
        do {
            list.add(zzac(zzwxVar, zzujVar));
            if (zzaj()) {
                return;
            } else {
                i = this.zzb;
            }
        } while (zzX() == i2);
        this.zzb = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzJ(List<Integer> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzva)) {
            int i3 = this.zzd & 7;
            if (i3 == 2) {
                int iZzX = zzX();
                zzah(iZzX);
                int i4 = this.zzb + iZzX;
                while (this.zzb < i4) {
                    list.add(Integer.valueOf(zzW()));
                }
                return;
            }
            if (i3 != 5) {
                throw zzvk.zza();
            }
            do {
                list.add(Integer.valueOf(zzh()));
                if (zzaj()) {
                    return;
                } else {
                    i = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i;
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i5 = this.zzd & 7;
        if (i5 == 2) {
            int iZzX2 = zzX();
            zzah(iZzX2);
            int i6 = this.zzb + iZzX2;
            while (this.zzb < i6) {
                zzvaVar.zzh(zzW());
            }
            return;
        }
        if (i5 != 5) {
            throw zzvk.zza();
        }
        do {
            zzvaVar.zzh(zzh());
            if (zzaj()) {
                return;
            } else {
                i2 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzK(List<Long> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzvz)) {
            int i3 = this.zzd & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(zzm()));
                    if (zzaj()) {
                        return;
                    } else {
                        i = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i;
                return;
            }
            if (i3 != 2) {
                throw zzvk.zza();
            }
            int iZzX = zzX();
            zzai(iZzX);
            int i4 = this.zzb + iZzX;
            while (this.zzb < i4) {
                list.add(Long.valueOf(zzZ()));
            }
            return;
        }
        zzvz zzvzVar = (zzvz) list;
        int i5 = this.zzd & 7;
        if (i5 == 1) {
            do {
                zzvzVar.zzf(zzm());
                if (zzaj()) {
                    return;
                } else {
                    i2 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i2;
            return;
        }
        if (i5 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = zzX();
        zzai(iZzX2);
        int i6 = this.zzb + iZzX2;
        while (this.zzb < i6) {
            zzvzVar.zzf(zzZ());
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzL(List<Integer> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzva)) {
            int i3 = this.zzd & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw zzvk.zza();
                }
                int iZzX = this.zzb + zzX();
                while (this.zzb < iZzX) {
                    list.add(Integer.valueOf(zztj.zzs(zzX())));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zzi()));
                if (zzaj()) {
                    return;
                } else {
                    i = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i;
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i4 = this.zzd & 7;
        if (i4 != 0) {
            if (i4 != 2) {
                throw zzvk.zza();
            }
            int iZzX2 = this.zzb + zzX();
            while (this.zzb < iZzX2) {
                zzvaVar.zzh(zztj.zzs(zzX()));
            }
            return;
        }
        do {
            zzvaVar.zzh(zzi());
            if (zzaj()) {
                return;
            } else {
                i2 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzM(List<Long> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzvz)) {
            int i3 = this.zzd & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw zzvk.zza();
                }
                int iZzX = this.zzb + zzX();
                while (this.zzb < iZzX) {
                    list.add(Long.valueOf(zztj.zzt(zzp())));
                }
                return;
            }
            do {
                list.add(Long.valueOf(zzn()));
                if (zzaj()) {
                    return;
                } else {
                    i = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i;
            return;
        }
        zzvz zzvzVar = (zzvz) list;
        int i4 = this.zzd & 7;
        if (i4 != 0) {
            if (i4 != 2) {
                throw zzvk.zza();
            }
            int iZzX2 = this.zzb + zzX();
            while (this.zzb < iZzX2) {
                zzvzVar.zzf(zztj.zzt(zzp()));
            }
            return;
        }
        do {
            zzvzVar.zzf(zzn());
            if (zzaj()) {
                return;
            } else {
                i2 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzN(List<String> list) throws zzvj {
        zzO(list, false);
    }

    public final void zzO(List<String> list, boolean z) throws zzvj {
        int i;
        int i2;
        if ((this.zzd & 7) != 2) {
            throw zzvk.zza();
        }
        if (!(list instanceof zzvs) || z) {
            do {
                list.add(zzw(z));
                if (zzaj()) {
                    return;
                } else {
                    i = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i;
            return;
        }
        zzvs zzvsVar = (zzvs) list;
        do {
            zzvsVar.zzi(zzq());
            if (zzaj()) {
                return;
            } else {
                i2 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzP(List<String> list) throws zzvj {
        zzO(list, true);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzQ(List<Integer> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzva)) {
            int i3 = this.zzd & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw zzvk.zza();
                }
                int iZzX = this.zzb + zzX();
                while (this.zzb < iZzX) {
                    list.add(Integer.valueOf(zzX()));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zzj()));
                if (zzaj()) {
                    return;
                } else {
                    i = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i;
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i4 = this.zzd & 7;
        if (i4 != 0) {
            if (i4 != 2) {
                throw zzvk.zza();
            }
            int iZzX2 = this.zzb + zzX();
            while (this.zzb < iZzX2) {
                zzvaVar.zzh(zzX());
            }
            return;
        }
        do {
            zzvaVar.zzh(zzj());
            if (zzaj()) {
                return;
            } else {
                i2 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzR(List<Long> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzvz)) {
            int i3 = this.zzd & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(zzo()));
                    if (zzaj()) {
                        return;
                    } else {
                        i = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i;
                return;
            }
            if (i3 != 2) {
                throw zzvk.zza();
            }
            int iZzX = this.zzb + zzX();
            while (this.zzb < iZzX) {
                list.add(Long.valueOf(zzp()));
            }
            zzae(iZzX);
            return;
        }
        zzvz zzvzVar = (zzvz) list;
        int i4 = this.zzd & 7;
        if (i4 == 0) {
            do {
                zzvzVar.zzf(zzo());
                if (zzaj()) {
                    return;
                } else {
                    i2 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i2;
            return;
        }
        if (i4 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = this.zzb + zzX();
        while (this.zzb < iZzX2) {
            zzvzVar.zzf(zzp());
        }
        zzae(iZzX2);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final boolean zzS() throws zzvj {
        zzaf(0);
        return zzX() != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    @Override // com.google.android.gms.internal.gtm.zzww
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzT() throws com.google.android.gms.internal.gtm.zzvk {
        /*
            r7 = this;
            boolean r0 = r7.zzaj()
            r1 = 0
            if (r0 != 0) goto L85
            int r0 = r7.zzd
            int r2 = r7.zze
            if (r0 != r2) goto Lf
            goto L85
        Lf:
            r3 = r0 & 7
            r4 = 1
            if (r3 == 0) goto L59
            if (r3 == r4) goto L53
            r1 = 2
            if (r3 == r1) goto L4b
            r1 = 4
            r5 = 3
            if (r3 == r5) goto L29
            r0 = 5
            if (r3 != r0) goto L24
            r7.zzag(r1)
            return r4
        L24:
            com.google.android.gms.internal.gtm.zzvj r0 = com.google.android.gms.internal.gtm.zzvk.zza()
            throw r0
        L29:
            int r0 = r0 >>> r5
            int r0 = r0 << r5
            r0 = r0 | r1
            r7.zze = r0
        L2e:
            int r0 = r7.zzc()
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L3d
            boolean r0 = r7.zzT()
            if (r0 != 0) goto L2e
        L3d:
            int r0 = r7.zzd
            int r1 = r7.zze
            if (r0 != r1) goto L46
            r7.zze = r2
            return r4
        L46:
            com.google.android.gms.internal.gtm.zzvk r0 = com.google.android.gms.internal.gtm.zzvk.zzg()
            throw r0
        L4b:
            int r0 = r7.zzX()
            r7.zzag(r0)
            return r4
        L53:
            r0 = 8
            r7.zzag(r0)
            return r4
        L59:
            int r0 = r7.zzc
            int r2 = r7.zzb
            int r0 = r0 - r2
            r3 = 10
            if (r0 < r3) goto L74
            byte[] r0 = r7.zza
            r5 = 0
        L65:
            if (r5 >= r3) goto L74
            int r6 = r2 + 1
            r2 = r0[r2]
            if (r2 < 0) goto L70
            r7.zzb = r6
            goto L7f
        L70:
            int r5 = r5 + 1
            r2 = r6
            goto L65
        L74:
            if (r1 >= r3) goto L80
            byte r0 = r7.zzU()
            if (r0 >= 0) goto L7f
            int r1 = r1 + 1
            goto L74
        L7f:
            return r4
        L80:
            com.google.android.gms.internal.gtm.zzvk r0 = com.google.android.gms.internal.gtm.zzvk.zze()
            throw r0
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzsn.zzT():boolean");
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final double zza() throws zzvj {
        zzaf(1);
        return Double.longBitsToDouble(zzY());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final float zzb() throws zzvj {
        zzaf(5);
        return Float.intBitsToFloat(zzV());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzc() throws zzvk {
        if (zzaj()) {
            return Integer.MAX_VALUE;
        }
        int iZzX = zzX();
        this.zzd = iZzX;
        if (iZzX == this.zze) {
            return Integer.MAX_VALUE;
        }
        return iZzX >>> 3;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zze() throws zzvj {
        zzaf(0);
        return zzX();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzf() throws zzvj {
        zzaf(5);
        return zzV();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzg() throws zzvj {
        zzaf(0);
        return zzX();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzh() throws zzvj {
        zzaf(5);
        return zzV();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzi() throws zzvj {
        zzaf(0);
        return zztj.zzs(zzX());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzj() throws zzvj {
        zzaf(0);
        return zzX();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzk() throws zzvj {
        zzaf(1);
        return zzY();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzl() throws zzvj {
        zzaf(0);
        return zzp();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzm() throws zzvj {
        zzaf(1);
        return zzY();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzn() throws zzvj {
        zzaf(0);
        return zztj.zzt(zzp());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzo() throws zzvj {
        zzaf(0);
        return zzp();
    }

    public final long zzp() throws zzvk {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        int i2 = this.zzb;
        int i3 = this.zzc;
        if (i3 == i2) {
            throw zzvk.zzj();
        }
        byte[] bArr = this.zza;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            this.zzb = i4;
            return b;
        }
        if (i3 - i4 < 9) {
            return zzaa();
        }
        int i5 = i4 + 1;
        int i6 = b ^ (bArr[i4] << 7);
        if (i6 >= 0) {
            int i7 = i5 + 1;
            int i8 = i6 ^ (bArr[i5] << 14);
            if (i8 >= 0) {
                j = i8 ^ 16256;
            } else {
                i5 = i7 + 1;
                int i9 = i8 ^ (bArr[i7] << 21);
                if (i9 < 0) {
                    i = i9 ^ (-2080896);
                } else {
                    i7 = i5 + 1;
                    long j5 = (((long) bArr[i5]) << 28) ^ ((long) i9);
                    if (j5 < 0) {
                        int i10 = i7 + 1;
                        long j6 = j5 ^ (((long) bArr[i7]) << 35);
                        if (j6 < 0) {
                            j3 = -34093383808L;
                        } else {
                            i7 = i10 + 1;
                            j5 = j6 ^ (((long) bArr[i10]) << 42);
                            if (j5 >= 0) {
                                j4 = 4363953127296L;
                            } else {
                                i10 = i7 + 1;
                                j6 = j5 ^ (((long) bArr[i7]) << 49);
                                if (j6 < 0) {
                                    j3 = -558586000294016L;
                                } else {
                                    i7 = i10 + 1;
                                    j = (j6 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                    if (j < 0) {
                                        i10 = i7 + 1;
                                        if (bArr[i7] < 0) {
                                            throw zzvk.zze();
                                        }
                                        j2 = j;
                                        i5 = i10;
                                        this.zzb = i5;
                                        return j2;
                                    }
                                }
                            }
                        }
                        j2 = j3 ^ j6;
                        i5 = i10;
                        this.zzb = i5;
                        return j2;
                    }
                    j4 = 266354560;
                    j = j5 ^ j4;
                }
            }
            i5 = i7;
            j2 = j;
            this.zzb = i5;
            return j2;
        }
        i = i6 ^ (-128);
        j2 = i;
        this.zzb = i5;
        return j2;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final zztd zzq() throws zzvk {
        zzaf(2);
        int iZzX = zzX();
        if (iZzX == 0) {
            return zztd.zzb;
        }
        zzad(iZzX);
        zztd zztdVarZzq = zztd.zzq(this.zza, this.zzb, iZzX);
        this.zzb += iZzX;
        return zztdVarZzq;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzr(Class<T> cls, zzuj zzujVar) throws zzvj {
        zzaf(3);
        return (T) zzab(zzwt.zza().zzb(cls), zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzs(zzwx<T> zzwxVar, zzuj zzujVar) throws zzvj {
        zzaf(3);
        return (T) zzab(zzwxVar, zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzt(Class<T> cls, zzuj zzujVar) throws zzvj {
        zzaf(2);
        return (T) zzac(zzwt.zza().zzb(cls), zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzu(zzwx<T> zzwxVar, zzuj zzujVar) throws zzvj {
        zzaf(2);
        return (T) zzac(zzwxVar, zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final String zzv() {
        return zzw(false);
    }

    public final String zzw(boolean z) throws zzvk {
        zzaf(2);
        int iZzX = zzX();
        if (iZzX == 0) {
            return "";
        }
        zzad(iZzX);
        if (z) {
            byte[] bArr = this.zza;
            int i = this.zzb;
            if (!zzyd.zzf(bArr, i, i + iZzX)) {
                throw zzvk.zzd();
            }
        }
        String str = new String(this.zza, this.zzb, iZzX, zzvi.zza);
        this.zzb += iZzX;
        return str;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final String zzx() {
        return zzw(true);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzy(List<Boolean> list) throws zzvk {
        int i;
        int i2;
        if (!(list instanceof zzsr)) {
            int i3 = this.zzd & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw zzvk.zza();
                }
                int iZzX = this.zzb + zzX();
                while (this.zzb < iZzX) {
                    list.add(Boolean.valueOf(zzX() != 0));
                }
                zzae(iZzX);
                return;
            }
            do {
                list.add(Boolean.valueOf(zzS()));
                if (zzaj()) {
                    return;
                } else {
                    i = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i;
            return;
        }
        zzsr zzsrVar = (zzsr) list;
        int i4 = this.zzd & 7;
        if (i4 != 0) {
            if (i4 != 2) {
                throw zzvk.zza();
            }
            int iZzX2 = this.zzb + zzX();
            while (this.zzb < iZzX2) {
                zzsrVar.zze(zzX() != 0);
            }
            zzae(iZzX2);
            return;
        }
        do {
            zzsrVar.zze(zzS());
            if (zzaj()) {
                return;
            } else {
                i2 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzz(List<zztd> list) throws zzvj {
        int i;
        if ((this.zzd & 7) != 2) {
            throw zzvk.zza();
        }
        do {
            list.add(zzq());
            if (zzaj()) {
                return;
            } else {
                i = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i;
    }
}
