package defpackage;

import com.google.android.gms.internal.measurement.zzlg;

/* JADX INFO: loaded from: classes2.dex */
public final class rp4 implements hp4 {
    public final zzlg a;
    public final String b;
    public final Object[] c;
    public final int d;

    public rp4(zzlg zzlgVar, String str, Object[] objArr) {
        this.a = zzlgVar;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i3);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    @Override // defpackage.hp4
    public final zzlg zza() {
        return this.a;
    }

    @Override // defpackage.hp4
    public final boolean zzb() {
        return (this.d & 2) == 2;
    }

    @Override // defpackage.hp4
    public final int zzc() {
        return (this.d & 1) == 1 ? 1 : 2;
    }
}
