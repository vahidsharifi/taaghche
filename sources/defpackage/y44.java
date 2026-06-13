package defpackage;

import com.google.android.gms.internal.places.e;
import com.google.android.gms.internal.places.zzbd;
import com.google.android.gms.internal.places.zzt;
import com.google.android.gms.internal.places.zzw;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public class y44 extends zzw {
    public final byte[] c;

    public y44(byte[] bArr) {
        bArr.getClass();
        this.c = bArr;
    }

    @Override // com.google.android.gms.internal.places.zzw
    public final int a(int i, int i2) {
        byte[] bArr = this.c;
        int i3 = i();
        Charset charset = zzbd.a;
        for (int i4 = i3; i4 < i3 + i2; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    @Override // com.google.android.gms.internal.places.zzw
    public final String b(Charset charset) {
        return new String(this.c, i(), size(), charset);
    }

    @Override // com.google.android.gms.internal.places.zzw
    public final void c(zzt zztVar) {
        zztVar.zzb(this.c, i(), size());
    }

    @Override // com.google.android.gms.internal.places.zzw
    public void d(byte[] bArr, int i) {
        System.arraycopy(this.c, 0, bArr, 0, i);
    }

    @Override // com.google.android.gms.internal.places.zzw
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzw) || size() != ((zzw) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof y44)) {
            return obj.equals(this);
        }
        y44 y44Var = (y44) obj;
        int i = this.a;
        int i2 = y44Var.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > y44Var.size()) {
            int size2 = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(size);
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (size > y44Var.size()) {
            throw new IllegalArgumentException(b.c(59, "Ran off end of other: 0, ", size, ", ", y44Var.size()));
        }
        byte[] bArr = this.c;
        byte[] bArr2 = y44Var.c;
        int i3 = i() + size;
        int i4 = i();
        int i5 = y44Var.i();
        while (i4 < i3) {
            if (bArr[i4] != bArr2[i5]) {
                return false;
            }
            i4++;
            i5++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.places.zzw
    public byte h(int i) {
        return this.c[i];
    }

    public int i() {
        return 0;
    }

    @Override // com.google.android.gms.internal.places.zzw
    public int size() {
        return this.c.length;
    }

    @Override // com.google.android.gms.internal.places.zzw
    public final boolean zzae() {
        int i = i();
        return e.b(this.c, i, size() + i);
    }

    @Override // com.google.android.gms.internal.places.zzw
    public final zzw zzb(int i, int i2) {
        int iG = zzw.g(0, i2, size());
        return iG == 0 ? zzw.zzeg : new zt4(this.c, i(), iG);
    }

    @Override // com.google.android.gms.internal.places.zzw
    public byte zzi(int i) {
        return this.c[i];
    }
}
