package defpackage;

import com.google.android.gms.internal.auth.zzeb;
import com.google.android.gms.internal.auth.zzev;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public class be4 extends zzeb {
    public final byte[] b;

    public be4(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    public byte a(int i) {
        return this.b[i];
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    public final int b(int i, int i2) {
        byte[] bArr = this.b;
        Charset charset = zzev.a;
        for (int i3 = 0; i3 < i2; i3++) {
            i = (i * 31) + bArr[i3];
        }
        return i;
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    public final String c(Charset charset) {
        return new String(this.b, 0, zzd(), charset);
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzeb) || zzd() != ((zzeb) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof be4)) {
            return obj.equals(this);
        }
        be4 be4Var = (be4) obj;
        int i = this.a;
        int i2 = be4Var.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int iZzd = zzd();
        if (iZzd > be4Var.zzd()) {
            int iZzd2 = zzd();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(iZzd);
            sb.append(iZzd2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iZzd > be4Var.zzd()) {
            throw new IllegalArgumentException(b.c(59, "Ran off end of other: 0, ", iZzd, ", ", be4Var.zzd()));
        }
        byte[] bArr = this.b;
        byte[] bArr2 = be4Var.b;
        be4Var.g();
        int i3 = 0;
        int i4 = 0;
        while (i3 < iZzd) {
            if (bArr[i3] != bArr2[i4]) {
                return false;
            }
            i3++;
            i4++;
        }
        return true;
    }

    public void g() {
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    public byte zza(int i) {
        return this.b[i];
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    public int zzd() {
        return this.b.length;
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    public final zzeb zzf(int i, int i2) {
        int iD = zzeb.d(0, i2, zzd());
        return iD == 0 ? zzeb.zzb : new xd4(this.b, iD);
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    public final boolean zzh() {
        return kk4.b(this.b, 0, zzd());
    }
}
