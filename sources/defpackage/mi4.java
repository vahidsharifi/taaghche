package defpackage;

import com.google.android.gms.internal.auth.zzfq;

/* JADX INFO: loaded from: classes2.dex */
public final class mi4 implements hh4 {
    public final zzfq a;
    public final Object[] b;
    public final int c;

    public mi4(zzfq zzfqVar, Object[] objArr) {
        this.a = zzfqVar;
        this.b = objArr;
        char cCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0);
        if (cCharAt < 55296) {
            this.c = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i2);
            if (cCharAt2 < 55296) {
                this.c = (cCharAt2 << i3) | i;
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    @Override // defpackage.hh4
    public final zzfq zza() {
        return this.a;
    }

    @Override // defpackage.hh4
    public final boolean zzb() {
        return (this.c & 2) == 2;
    }

    @Override // defpackage.hh4
    public final int zzc() {
        return (this.c & 1) == 1 ? 1 : 2;
    }
}
