package com.google.android.gms.internal.places;

import defpackage.ic;
import defpackage.pr4;
import defpackage.sb4;
import defpackage.w54;
import defpackage.zd4;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzaj extends zzt {
    public static final Logger b = Logger.getLogger(zzaj.class.getName());
    public static final boolean c = zd4.f;
    public w54 a;

    public static class a extends zzaj {
        public final byte[] d;
        public final int e;
        public int f;

        public a(byte[] bArr, int i) {
            super(null);
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i2 = i + 0;
            if ((i | 0 | (bArr.length - i2)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i)));
            }
            this.d = bArr;
            this.f = 0;
            this.e = i2;
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void b(int i, zzck zzckVar, sb4 sb4Var) throws zzc {
            zzc(i, 2);
            zzm zzmVar = (zzm) zzckVar;
            int iB = zzmVar.b();
            if (iB == -1) {
                iB = sb4Var.d(zzmVar);
                zzmVar.a(iB);
            }
            zzo(iB);
            sb4Var.i(zzckVar, this.a);
        }

        public final void e(byte[] bArr, int i, int i2) throws zzc {
            try {
                System.arraycopy(bArr, i, this.d, this.f, i2);
                this.f += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final int zzak() {
            return this.e - this.f;
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzb(int i, long j) throws zzc {
            zzc(i, 0);
            zzc(j);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzc(int i, int i2) throws zzc {
            zzo((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzd(int i, int i2) throws zzc {
            zzc(i, 0);
            zzn(i2);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zze(int i, int i2) throws zzc {
            zzc(i, 0);
            zzo(i2);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzg(int i, int i2) throws zzc {
            zzc(i, 5);
            zzq(i2);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzj(String str) throws zzc {
            int i = this.f;
            try {
                int iZzt = zzaj.zzt(str.length() * 3);
                int iZzt2 = zzaj.zzt(str.length());
                if (iZzt2 != iZzt) {
                    zzo(e.a(str));
                    byte[] bArr = this.d;
                    int i2 = this.f;
                    this.f = e.a.i(str, bArr, i2, this.e - i2);
                    return;
                }
                int i3 = i + iZzt2;
                this.f = i3;
                int i4 = e.a.i(str, this.d, i3, this.e - i3);
                this.f = i;
                zzo((i4 - i) - iZzt2);
                this.f = i4;
            } catch (zzee e) {
                this.f = i;
                zzaj.b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                byte[] bytes = str.getBytes(zzbd.a);
                try {
                    zzo(bytes.length);
                    zzb(bytes, 0, bytes.length);
                } catch (zzc e2) {
                    throw e2;
                } catch (IndexOutOfBoundsException e3) {
                    throw new zzc(e3);
                }
            } catch (IndexOutOfBoundsException e4) {
                throw new zzc(e4);
            }
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzn(int i) throws zzc {
            if (i >= 0) {
                zzo(i);
            } else {
                zzc(i);
            }
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzo(int i) throws zzc {
            if (zzaj.c && !pr4.a()) {
                int i2 = this.e;
                int i3 = this.f;
                if (i2 - i3 >= 5) {
                    if ((i & (-128)) == 0) {
                        byte[] bArr = this.d;
                        this.f = i3 + 1;
                        zd4.i(bArr, i3, (byte) i);
                        return;
                    }
                    byte[] bArr2 = this.d;
                    this.f = i3 + 1;
                    zd4.i(bArr2, i3, (byte) (i | 128));
                    int i4 = i >>> 7;
                    if ((i4 & (-128)) == 0) {
                        byte[] bArr3 = this.d;
                        int i5 = this.f;
                        this.f = i5 + 1;
                        zd4.i(bArr3, i5, (byte) i4);
                        return;
                    }
                    byte[] bArr4 = this.d;
                    int i6 = this.f;
                    this.f = i6 + 1;
                    zd4.i(bArr4, i6, (byte) (i4 | 128));
                    int i7 = i4 >>> 7;
                    if ((i7 & (-128)) == 0) {
                        byte[] bArr5 = this.d;
                        int i8 = this.f;
                        this.f = i8 + 1;
                        zd4.i(bArr5, i8, (byte) i7);
                        return;
                    }
                    byte[] bArr6 = this.d;
                    int i9 = this.f;
                    this.f = i9 + 1;
                    zd4.i(bArr6, i9, (byte) (i7 | 128));
                    int i10 = i7 >>> 7;
                    if ((i10 & (-128)) == 0) {
                        byte[] bArr7 = this.d;
                        int i11 = this.f;
                        this.f = i11 + 1;
                        zd4.i(bArr7, i11, (byte) i10);
                        return;
                    }
                    byte[] bArr8 = this.d;
                    int i12 = this.f;
                    this.f = i12 + 1;
                    zd4.i(bArr8, i12, (byte) (i10 | 128));
                    byte[] bArr9 = this.d;
                    int i13 = this.f;
                    this.f = i13 + 1;
                    zd4.i(bArr9, i13, (byte) (i10 >>> 7));
                    return;
                }
            }
            while ((i & (-128)) != 0) {
                try {
                    byte[] bArr10 = this.d;
                    int i14 = this.f;
                    this.f = i14 + 1;
                    bArr10[i14] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
            byte[] bArr11 = this.d;
            int i15 = this.f;
            this.f = i15 + 1;
            bArr11[i15] = (byte) i;
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzq(int i) throws zzc {
            try {
                byte[] bArr = this.d;
                int i2 = this.f;
                int i3 = i2 + 1;
                this.f = i3;
                bArr[i2] = (byte) i;
                int i4 = i3 + 1;
                this.f = i4;
                bArr[i3] = (byte) (i >> 8);
                int i5 = i4 + 1;
                this.f = i5;
                bArr[i4] = (byte) (i >> 16);
                this.f = i5 + 1;
                bArr[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzc(int i, boolean z) throws zzc {
            zzc(i, 0);
            zzd(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzb(int i, String str) throws zzc {
            zzc(i, 2);
            zzj(str);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzd(int i, long j) throws zzc {
            zzc(i, 1);
            zze(j);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zze(long j) throws zzc {
            try {
                byte[] bArr = this.d;
                int i = this.f;
                int i2 = i + 1;
                this.f = i2;
                bArr[i] = (byte) j;
                int i3 = i2 + 1;
                this.f = i3;
                bArr[i2] = (byte) (j >> 8);
                int i4 = i3 + 1;
                this.f = i4;
                bArr[i3] = (byte) (j >> 16);
                int i5 = i4 + 1;
                this.f = i5;
                bArr[i4] = (byte) (j >> 24);
                int i6 = i5 + 1;
                this.f = i6;
                bArr[i5] = (byte) (j >> 32);
                int i7 = i6 + 1;
                this.f = i7;
                bArr[i6] = (byte) (j >> 40);
                int i8 = i7 + 1;
                this.f = i8;
                bArr[i7] = (byte) (j >> 48);
                this.f = i8 + 1;
                bArr[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzc(int i, zzw zzwVar) throws zzc {
            zzc(1, 3);
            zze(2, i);
            zzb(3, zzwVar);
            zzc(1, 4);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzb(int i, zzw zzwVar) throws zzc {
            zzc(i, 2);
            zzb(zzwVar);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzd(byte b) throws zzc {
            try {
                byte[] bArr = this.d;
                int i = this.f;
                this.f = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzb(zzw zzwVar) throws zzc {
            zzo(zzwVar.size());
            zzwVar.c(this);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzc(zzck zzckVar) throws zzc {
            zzo(zzckVar.zzbh());
            zzckVar.zzc(this);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzb(int i, zzck zzckVar) throws zzc {
            zzc(1, 3);
            zze(2, i);
            zzc(3, 2);
            zzc(zzckVar);
            zzc(1, 4);
        }

        @Override // com.google.android.gms.internal.places.zzaj
        public final void zzc(long j) throws zzc {
            if (zzaj.c && this.e - this.f >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.d;
                    int i = this.f;
                    this.f = i + 1;
                    zd4.i(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.d;
                int i2 = this.f;
                this.f = i2 + 1;
                zd4.i(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.d;
                    int i3 = this.f;
                    this.f = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
            byte[] bArr4 = this.d;
            int i4 = this.f;
            this.f = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        @Override // com.google.android.gms.internal.places.zzt
        public final void zzb(byte[] bArr, int i, int i2) throws zzc {
            e(bArr, i, i2);
        }
    }

    public static class zzc extends IOException {
        public zzc() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public zzc(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public zzc(String str, Throwable th) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
        }
    }

    public zzaj() {
    }

    public static int a(zzck zzckVar, sb4 sb4Var) {
        zzm zzmVar = (zzm) zzckVar;
        int iB = zzmVar.b();
        if (iB == -1) {
            iB = sb4Var.d(zzmVar);
            zzmVar.a(iB);
        }
        return zzt(iB) + iB;
    }

    @Deprecated
    public static int c(int i, zzck zzckVar, sb4 sb4Var) {
        int iZzr = zzr(i) << 1;
        zzm zzmVar = (zzm) zzckVar;
        int iB = zzmVar.b();
        if (iB == -1) {
            iB = sb4Var.d(zzmVar);
            zzmVar.a(iB);
        }
        return iZzr + iB;
    }

    public static long d(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int zzc(double d) {
        return 8;
    }

    public static zzaj zzc(byte[] bArr) {
        return new a(bArr, bArr.length);
    }

    public static int zzd(boolean z) {
        return 1;
    }

    public static int zze(float f) {
        return 4;
    }

    public static int zze(int i, long j) {
        return zzg(j) + zzr(i);
    }

    public static int zzg(int i, long j) {
        return zzg(d(j)) + zzr(i);
    }

    public static int zzg(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            i = 6;
            j >>>= 28;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int zzh(int i, int i2) {
        return zzs(i2) + zzr(i);
    }

    public static int zzi(int i, int i2) {
        return zzt(i2) + zzr(i);
    }

    public static int zzi(long j) {
        return 8;
    }

    public static int zzj(int i, int i2) {
        return zzt((i2 >> 31) ^ (i2 << 1)) + zzr(i);
    }

    public static int zzj(long j) {
        return 8;
    }

    public static int zzk(int i, int i2) {
        return zzr(i) + 4;
    }

    public static int zzl(int i, int i2) {
        return zzr(i) + 4;
    }

    public static int zzm(int i, int i2) {
        return zzs(i2) + zzr(i);
    }

    public static int zzr(int i) {
        return zzt(i << 3);
    }

    public static int zzs(int i) {
        if (i >= 0) {
            return zzt(i);
        }
        return 10;
    }

    public static int zzt(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzu(int i) {
        return zzt((i >> 31) ^ (i << 1));
    }

    public static int zzv(int i) {
        return 4;
    }

    public static int zzw(int i) {
        return 4;
    }

    public static int zzx(int i) {
        return zzs(i);
    }

    @Deprecated
    public static int zzz(int i) {
        return zzt(i);
    }

    public abstract void b(int i, zzck zzckVar, sb4 sb4Var);

    public abstract int zzak();

    public final void zzb(int i, float f) {
        zzg(i, Float.floatToRawIntBits(f));
    }

    public abstract void zzb(int i, long j);

    public abstract void zzb(int i, zzck zzckVar);

    public abstract void zzb(int i, zzw zzwVar);

    public abstract void zzb(int i, String str);

    public abstract void zzb(zzw zzwVar);

    public abstract void zzc(int i, int i2);

    public abstract void zzc(int i, zzw zzwVar);

    public abstract void zzc(int i, boolean z);

    public abstract void zzc(long j);

    public abstract void zzc(zzck zzckVar);

    public abstract void zzd(byte b2);

    public abstract void zzd(int i, int i2);

    public abstract void zzd(int i, long j);

    public final void zzd(long j) {
        zzc(d(j));
    }

    public abstract void zze(int i, int i2);

    public abstract void zze(long j);

    public final void zzf(int i, int i2) {
        zze(i, (i2 >> 31) ^ (i2 << 1));
    }

    public abstract void zzg(int i, int i2);

    public abstract void zzj(String str);

    public abstract void zzn(int i);

    public abstract void zzo(int i);

    public final void zzp(int i) {
        zzo((i >> 31) ^ (i << 1));
    }

    public abstract void zzq(int i);

    public zzaj(ic icVar) {
    }

    public static int zzf(int i, long j) {
        return zzg(j) + zzr(i);
    }

    public static int zzh(int i, long j) {
        return zzr(i) + 8;
    }

    public static int zzi(int i, long j) {
        return zzr(i) + 8;
    }

    public static int zzk(String str) {
        int length;
        try {
            length = e.a(str);
        } catch (zzee unused) {
            length = str.getBytes(zzbd.a).length;
        }
        return zzt(length) + length;
    }

    public final void zzb(int i, double d) {
        zzd(i, Double.doubleToRawLongBits(d));
    }

    public final void zzd(float f) {
        zzq(Float.floatToRawIntBits(f));
    }

    public static int zzd(int i, boolean z) {
        return zzr(i) + 1;
    }

    public static int zze(int i, zzw zzwVar) {
        return zzd(3, zzwVar) + zzi(2, i) + (zzr(1) << 1);
    }

    public static int zzf(long j) {
        return zzg(j);
    }

    public static int zzh(long j) {
        return zzg(d(j));
    }

    public final void zzb(double d) {
        zze(Double.doubleToRawLongBits(d));
    }

    public final void zzc(int i, long j) {
        zzb(i, d(j));
    }

    public static int zzb(int i, zzbp zzbpVar) {
        int iZzr = zzr(i);
        int iZzbh = zzbpVar.zzbh();
        return zzt(iZzbh) + iZzbh + iZzr;
    }

    public static int zzd(int i, zzw zzwVar) {
        int iZzr = zzr(i);
        int size = zzwVar.size();
        return zzt(size) + size + iZzr;
    }

    public final void zzc(boolean z) {
        zzd(z ? (byte) 1 : (byte) 0);
    }

    public static int zzc(int i, float f) {
        return zzr(i) + 4;
    }

    public static int zzc(int i, double d) {
        return zzr(i) + 8;
    }

    @Deprecated
    public static int zze(zzck zzckVar) {
        return zzckVar.zzbh();
    }

    public static int zzb(zzbp zzbpVar) {
        int iZzbh = zzbpVar.zzbh();
        return zzt(iZzbh) + iZzbh;
    }

    public static int zzc(int i, String str) {
        return zzk(str) + zzr(i);
    }

    public static int zzd(byte[] bArr) {
        int length = bArr.length;
        return zzt(length) + length;
    }

    public static int zzc(int i, zzck zzckVar) {
        return zzd(zzckVar) + zzr(3) + zzi(2, i) + (zzr(1) << 1);
    }

    public static int zzd(zzck zzckVar) {
        int iZzbh = zzckVar.zzbh();
        return zzt(iZzbh) + iZzbh;
    }

    public static int zzc(int i, zzbp zzbpVar) {
        return zzb(3, zzbpVar) + zzi(2, i) + (zzr(1) << 1);
    }

    public static int zzc(zzw zzwVar) {
        int size = zzwVar.size();
        return zzt(size) + size;
    }
}
