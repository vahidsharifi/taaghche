package com.google.android.gms.internal.clearcut;

import defpackage.k84;
import defpackage.nh4;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzey {
    public static final zzey f = new zzey(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;

    public zzey() {
        this(0, new int[8], new Object[8], true);
    }

    public zzey(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static void b(int i, Object obj, nh4 nh4Var) {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            ((k84) nh4Var).o(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            ((k84) nh4Var).k(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            ((k84) nh4Var).d(i2, (zzbb) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 != 5) {
                int i4 = zzco.b;
                throw new RuntimeException(new zzcp("Protocol message tag had invalid wire type."));
            }
            ((k84) nh4Var).n(i2, ((Integer) obj).intValue());
            return;
        }
        ((k84) nh4Var).getClass();
        k84 k84Var = (k84) nh4Var;
        k84Var.a.zzb(i2, 3);
        ((zzey) obj).zzb(nh4Var);
        k84Var.a.zzb(i2, 4);
    }

    public static zzey zzea() {
        return f;
    }

    public final void a(int i, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.b = Arrays.copyOf(iArr, i3);
            this.c = Arrays.copyOf(this.c, i3);
        }
        int[] iArr2 = this.b;
        int i4 = this.a;
        iArr2[i4] = i;
        this.c[i4] = obj;
        this.a = i4 + 1;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzey)) {
            return false;
        }
        zzey zzeyVar = (zzey) obj;
        int i = this.a;
        if (i == zzeyVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = zzeyVar.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    z = true;
                    break;
                }
                if (iArr[i2] != iArr2[i2]) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                Object[] objArr = this.c;
                Object[] objArr2 = zzeyVar.c;
                int i3 = this.a;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        z2 = true;
                        break;
                    }
                    if (!objArr[i4].equals(objArr2[i4])) {
                        z2 = false;
                        break;
                    }
                    i4++;
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final int zzas() {
        int iZze;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iZzas = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 == 0) {
                iZze = zzbn.zze(i4, ((Long) this.c[i2]).longValue());
            } else if (i5 == 1) {
                iZze = zzbn.zzg(i4, ((Long) this.c[i2]).longValue());
            } else if (i5 == 2) {
                iZze = zzbn.zzc(i4, (zzbb) this.c[i2]);
            } else if (i5 == 3) {
                iZzas = ((zzey) this.c[i2]).zzas() + (zzbn.zzr(i4) << 1) + iZzas;
            } else {
                if (i5 != 5) {
                    int i6 = zzco.b;
                    throw new IllegalStateException(new zzcp("Protocol message tag had invalid wire type."));
                }
                iZze = zzbn.zzj(i4, ((Integer) this.c[i2]).intValue());
            }
            iZzas = iZze + iZzas;
        }
        this.d = iZzas;
        return iZzas;
    }

    public final void zzb(nh4 nh4Var) {
        if (this.a == 0) {
            return;
        }
        ((k84) nh4Var).getClass();
        for (int i = 0; i < this.a; i++) {
            b(this.b[i], this.c[i], nh4Var);
        }
    }

    public final int zzec() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iZzd = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            iZzd += zzbn.zzd(this.b[i2] >>> 3, (zzbb) this.c[i2]);
        }
        this.d = iZzd;
        return iZzd;
    }

    public final void zzv() {
        this.e = false;
    }
}
