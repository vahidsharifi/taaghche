package defpackage;

import com.google.android.gms.internal.places.zzw;

/* JADX INFO: loaded from: classes2.dex */
public final class zt4 extends y44 {
    public final int d;
    public final int e;

    public zt4(byte[] bArr, int i, int i2) {
        super(bArr);
        zzw.g(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.y44, com.google.android.gms.internal.places.zzw
    public final void d(byte[] bArr, int i) {
        System.arraycopy(this.c, this.d, bArr, 0, i);
    }

    @Override // defpackage.y44, com.google.android.gms.internal.places.zzw
    public final byte h(int i) {
        return this.c[this.d + i];
    }

    @Override // defpackage.y44
    public final int i() {
        return this.d;
    }

    @Override // defpackage.y44, com.google.android.gms.internal.places.zzw
    public final int size() {
        return this.e;
    }

    @Override // defpackage.y44, com.google.android.gms.internal.places.zzw
    public final byte zzi(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.c[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(v1.b(22, "Index < 0: ", i));
        }
        throw new ArrayIndexOutOfBoundsException(b.c(40, "Index > length: ", i, ", ", i2));
    }
}
