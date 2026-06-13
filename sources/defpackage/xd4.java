package defpackage;

import com.google.android.gms.internal.auth.zzeb;

/* JADX INFO: loaded from: classes2.dex */
public final class xd4 extends be4 {
    public final int c;

    public xd4(byte[] bArr, int i) {
        super(bArr);
        zzeb.d(0, i, bArr.length);
        this.c = i;
    }

    @Override // defpackage.be4, com.google.android.gms.internal.auth.zzeb
    public final byte a(int i) {
        return this.b[i];
    }

    @Override // defpackage.be4
    public final void g() {
    }

    @Override // defpackage.be4, com.google.android.gms.internal.auth.zzeb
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

    @Override // defpackage.be4, com.google.android.gms.internal.auth.zzeb
    public final int zzd() {
        return this.c;
    }
}
