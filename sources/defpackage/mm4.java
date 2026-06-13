package defpackage;

import com.google.android.gms.internal.measurement.a;
import com.google.android.gms.internal.measurement.b;
import com.google.android.gms.internal.measurement.zzin;
import com.google.android.gms.internal.measurement.zziy;
import com.google.android.gms.internal.measurement.zzkh;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public class mm4 extends zziy {
    public final byte[] b;

    public mm4(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public byte a(int i) {
        return this.b[i];
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final int b(int i, int i2) {
        byte[] bArr = this.b;
        Charset charset = zzkh.a;
        for (int i3 = 0; i3 < i2; i3++) {
            i = (i * 31) + bArr[i3];
        }
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final String c(Charset charset) {
        return new String(this.b, 0, zzd(), charset);
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final void d(zzin zzinVar) {
        ((a) zzinVar).c(this.b, zzd());
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zziy) || zzd() != ((zziy) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof mm4)) {
            return obj.equals(this);
        }
        mm4 mm4Var = (mm4) obj;
        int i = this.a;
        int i2 = mm4Var.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int iZzd = zzd();
        if (iZzd > mm4Var.zzd()) {
            int iZzd2 = zzd();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(iZzd);
            sb.append(iZzd2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iZzd > mm4Var.zzd()) {
            throw new IllegalArgumentException(b.c(59, "Ran off end of other: 0, ", iZzd, ", ", mm4Var.zzd()));
        }
        byte[] bArr = this.b;
        byte[] bArr2 = mm4Var.b;
        mm4Var.h();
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

    public void h() {
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public byte zza(int i) {
        return this.b[i];
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public int zzd() {
        return this.b.length;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final zziy zzf(int i, int i2) {
        int iG = zziy.g(0, i2, zzd());
        return iG == 0 ? zziy.zzb : new im4(this.b, iG);
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final boolean zzi() {
        return b.d(this.b, 0, zzd());
    }
}
