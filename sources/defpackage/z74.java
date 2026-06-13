package defpackage;

import com.google.android.gms.internal.clearcut.zzbb;

/* JADX INFO: loaded from: classes2.dex */
public final class z74 extends e84 {
    public final int d;
    public final int e;

    public z74(byte[] bArr, int i, int i2) {
        super(bArr);
        zzbb.d(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.e84
    public final int g() {
        return this.d;
    }

    @Override // defpackage.e84, com.google.android.gms.internal.clearcut.zzbb
    public final int size() {
        return this.e;
    }

    @Override // defpackage.e84, com.google.android.gms.internal.clearcut.zzbb
    public final byte zzj(int i) {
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
