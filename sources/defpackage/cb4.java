package defpackage;

import com.google.android.gms.internal.places.zzbc;
import com.google.android.gms.internal.places.zzck;

/* JADX INFO: loaded from: classes2.dex */
public final class cb4 implements da4 {
    public final zzck a;
    public final String b = "\u0001\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0003\u0000\u0001\u001a\u0002\u0016\u0003\u001c";
    public final Object[] c;
    public final int d;

    public cb4(zzck zzckVar, Object[] objArr) {
        this.a = zzckVar;
        this.c = objArr;
        char cCharAt = "\u0001\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0003\u0000\u0001\u001a\u0002\u0016\u0003\u001c".charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = "\u0001\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0003\u0000\u0001\u001a\u0002\u0016\u0003\u001c".charAt(i2);
            if (cCharAt2 < 55296) {
                this.d = (cCharAt2 << i3) | i;
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    @Override // defpackage.da4
    public final boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // defpackage.da4
    public final zzck b() {
        return this.a;
    }

    @Override // defpackage.da4
    public final int c() {
        return (this.d & 1) == 1 ? zzbc.zze.zzit : zzbc.zze.zziu;
    }
}
