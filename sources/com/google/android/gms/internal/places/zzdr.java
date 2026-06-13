package com.google.android.gms.internal.places;

import defpackage.lf4;
import defpackage.w54;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdr {
    public static final zzdr f = new zzdr(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;

    public zzdr() {
        this(0, new int[8], new Object[8], true);
    }

    public static void b(int i, Object obj, lf4 lf4Var) {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            ((w54) lf4Var).o(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            ((w54) lf4Var).k(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            ((w54) lf4Var).d(i2, (zzw) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 != 5) {
                int i4 = zzbk.b;
                throw new RuntimeException(new zzbj("Protocol message tag had invalid wire type."));
            }
            ((w54) lf4Var).n(i2, ((Integer) obj).intValue());
            return;
        }
        ((w54) lf4Var).getClass();
        w54 w54Var = (w54) lf4Var;
        w54Var.a.zzc(i2, 3);
        ((zzdr) obj).zzc(lf4Var);
        w54Var.a.zzc(i2, 4);
    }

    public static zzdr zzdh() {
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
        if (obj == null || !(obj instanceof zzdr)) {
            return false;
        }
        zzdr zzdrVar = (zzdr) obj;
        int i = this.a;
        if (i == zzdrVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = zzdrVar.b;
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
                Object[] objArr2 = zzdrVar.c;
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

    public final void zzab() {
        this.e = false;
    }

    public final int zzbh() {
        int iZzf;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iZzbh = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 == 0) {
                iZzf = zzaj.zzf(i4, ((Long) this.c[i2]).longValue());
            } else if (i5 == 1) {
                iZzf = zzaj.zzh(i4, ((Long) this.c[i2]).longValue());
            } else if (i5 == 2) {
                iZzf = zzaj.zzd(i4, (zzw) this.c[i2]);
            } else if (i5 == 3) {
                iZzbh = ((zzdr) this.c[i2]).zzbh() + (zzaj.zzr(i4) << 1) + iZzbh;
            } else {
                if (i5 != 5) {
                    int i6 = zzbk.b;
                    throw new IllegalStateException(new zzbj("Protocol message tag had invalid wire type."));
                }
                iZzf = zzaj.zzk(i4, ((Integer) this.c[i2]).intValue());
            }
            iZzbh = iZzf + iZzbh;
        }
        this.d = iZzbh;
        return iZzbh;
    }

    public final void zzc(lf4 lf4Var) {
        if (this.a == 0) {
            return;
        }
        ((w54) lf4Var).getClass();
        for (int i = 0; i < this.a; i++) {
            b(this.b[i], this.c[i], lf4Var);
        }
    }

    public final int zzdj() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iZze = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            iZze += zzaj.zze(this.b[i2] >>> 3, (zzw) this.c[i2]);
        }
        this.d = iZze;
        return iZze;
    }

    public zzdr(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }
}
