package com.google.android.gms.internal.measurement;

import defpackage.sq4;
import defpackage.yl4;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends zzjg {
    public final byte[] d;
    public final int e;
    public int f;

    public a(byte[] bArr, int i) {
        super(null);
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i)));
        }
        this.d = bArr;
        this.f = 0;
        this.e = i;
    }

    public final void c(byte[] bArr, int i) {
        try {
            System.arraycopy(bArr, 0, this.d, this.f, i);
            this.f += i;
        } catch (IndexOutOfBoundsException e) {
            throw new zzje(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i)), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final int zza() {
        return this.e - this.f;
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzb(byte b) throws zzje {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new zzje(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzd(int i, boolean z) throws zzje {
        zzq(i << 3);
        zzb(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zze(int i, zziy zziyVar) throws zzje {
        zzq((i << 3) | 2);
        zzq(zziyVar.zzd());
        zziyVar.d(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzf(int i, int i2) throws zzje {
        zzq((i << 3) | 5);
        zzg(i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzg(int i) throws zzje {
        try {
            byte[] bArr = this.d;
            int i2 = this.f;
            int i3 = i2 + 1;
            this.f = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i3 + 1;
            this.f = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i4 + 1;
            this.f = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f = i5 + 1;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new zzje(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzh(int i, long j) throws zzje {
        zzq((i << 3) | 1);
        zzi(j);
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzi(long j) throws zzje {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            int i2 = i + 1;
            this.f = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i2 + 1;
            this.f = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i3 + 1;
            this.f = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i4 + 1;
            this.f = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i5 + 1;
            this.f = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i6 + 1;
            this.f = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i7 + 1;
            this.f = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f = i8 + 1;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new zzje(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzj(int i, int i2) throws zzje {
        zzq(i << 3);
        zzk(i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzk(int i) throws zzje {
        if (i >= 0) {
            zzq(i);
        } else {
            zzs(i);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzl(byte[] bArr, int i, int i2) {
        c(bArr, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzm(int i, String str) throws zzje {
        zzq((i << 3) | 2);
        int i2 = this.f;
        try {
            int iZzA = zzjg.zzA(str.length() * 3);
            int iZzA2 = zzjg.zzA(str.length());
            if (iZzA2 == iZzA) {
                int i3 = i2 + iZzA2;
                this.f = i3;
                int iB = b.b(str, this.d, i3, this.e - i3);
                this.f = i2;
                zzq((iB - i2) - iZzA2);
                this.f = iB;
            } else {
                zzq(b.c(str));
                byte[] bArr = this.d;
                int i4 = this.f;
                this.f = b.b(str, bArr, i4, this.e - i4);
            }
        } catch (zzmw e) {
            this.f = i2;
            zzjg.b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
            byte[] bytes = str.getBytes(zzkh.a);
            try {
                int length = bytes.length;
                zzq(length);
                zzl(bytes, 0, length);
            } catch (zzje e2) {
                throw e2;
            } catch (IndexOutOfBoundsException e3) {
                throw new zzje(e3);
            }
        } catch (IndexOutOfBoundsException e4) {
            throw new zzje(e4);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzo(int i, int i2) throws zzje {
        zzq((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzp(int i, int i2) throws zzje {
        zzq(i << 3);
        zzq(i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzq(int i) throws zzje {
        if (zzjg.c) {
            int i2 = yl4.a;
        }
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr = this.d;
                int i3 = this.f;
                this.f = i3 + 1;
                bArr[i3] = (byte) ((i & 127) | 128);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new zzje(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        byte[] bArr2 = this.d;
        int i4 = this.f;
        this.f = i4 + 1;
        bArr2[i4] = (byte) i;
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzr(int i, long j) throws zzje {
        zzq(i << 3);
        zzs(j);
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final void zzs(long j) throws zzje {
        if (zzjg.c && this.e - this.f >= 10) {
            while ((j & (-128)) != 0) {
                byte[] bArr = this.d;
                int i = this.f;
                this.f = i + 1;
                sq4.c.d(bArr, sq4.f + ((long) i), (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            byte[] bArr2 = this.d;
            int i2 = this.f;
            this.f = i2 + 1;
            sq4.c.d(bArr2, sq4.f + ((long) i2), (byte) j);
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
                throw new zzje(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        byte[] bArr4 = this.d;
        int i4 = this.f;
        this.f = i4 + 1;
        bArr4[i4] = (byte) j;
    }
}
