package defpackage;

import com.google.android.gms.internal.measurement.zziy;

/* JADX INFO: loaded from: classes2.dex */
public final class im4 extends mm4 {
    public final int c;

    public im4(byte[] bArr, int i) {
        super(bArr);
        zziy.g(0, i, bArr.length);
        this.c = i;
    }

    @Override // defpackage.mm4, com.google.android.gms.internal.measurement.zziy
    public final byte a(int i) {
        return this.b[i];
    }

    @Override // defpackage.mm4
    public final void h() {
    }

    @Override // defpackage.mm4, com.google.android.gms.internal.measurement.zziy
    public final byte zza(int i) {
        int i2 = this.c;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(v1.b(22, "Index < 0: ", i));
        }
        throw new ArrayIndexOutOfBoundsException(b.c(40, "Index > length: ", i, ", ", i2));
    }

    @Override // defpackage.mm4, com.google.android.gms.internal.measurement.zziy
    public final int zzd() {
        return this.c;
    }
}
