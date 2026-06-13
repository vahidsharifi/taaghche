package defpackage;

import com.google.android.gms.internal.clearcut.f;
import com.google.android.gms.internal.clearcut.zzba;
import com.google.android.gms.internal.clearcut.zzbb;
import com.google.android.gms.internal.clearcut.zzci;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public class e84 extends zzbb {
    public final byte[] c;

    public e84(byte[] bArr) {
        this.c = bArr;
    }

    @Override // com.google.android.gms.internal.clearcut.zzbb
    public final int a(int i, int i2) {
        byte[] bArr = this.c;
        int iG = g();
        Charset charset = zzci.a;
        for (int i3 = iG; i3 < iG + i2; i3++) {
            i = (i * 31) + bArr[i3];
        }
        return i;
    }

    @Override // com.google.android.gms.internal.clearcut.zzbb
    public final String b(Charset charset) {
        return new String(this.c, g(), size(), charset);
    }

    @Override // com.google.android.gms.internal.clearcut.zzbb
    public final void c(zzba zzbaVar) {
        zzbaVar.zza(this.c, g(), size());
    }

    @Override // com.google.android.gms.internal.clearcut.zzbb
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbb) || size() != ((zzbb) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof e84)) {
            return obj.equals(this);
        }
        e84 e84Var = (e84) obj;
        int i = this.a;
        int i2 = e84Var.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > e84Var.size()) {
            int size2 = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(size);
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (size > e84Var.size()) {
            throw new IllegalArgumentException(b.c(59, "Ran off end of other: 0, ", size, ", ", e84Var.size()));
        }
        byte[] bArr = this.c;
        byte[] bArr2 = e84Var.c;
        int iG = g() + size;
        int iG2 = g();
        int iG3 = e84Var.g();
        while (iG2 < iG) {
            if (bArr[iG2] != bArr2[iG3]) {
                return false;
            }
            iG2++;
            iG3++;
        }
        return true;
    }

    public int g() {
        return 0;
    }

    @Override // com.google.android.gms.internal.clearcut.zzbb
    public int size() {
        return this.c.length;
    }

    @Override // com.google.android.gms.internal.clearcut.zzbb
    public final zzbb zza(int i, int i2) {
        int iD = zzbb.d(0, i2, size());
        return iD == 0 ? zzbb.zzfi : new z74(this.c, g(), iD);
    }

    @Override // com.google.android.gms.internal.clearcut.zzbb
    public final boolean zzaa() {
        int iG = g();
        return f.d(this.c, iG, size() + iG);
    }

    @Override // com.google.android.gms.internal.clearcut.zzbb
    public byte zzj(int i) {
        return this.c[i];
    }
}
