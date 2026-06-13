package com.google.android.gms.internal.clearcut;

import defpackage.wh4;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfw implements Cloneable {
    public int[] a;
    public wh4[] b;
    public int c;

    static {
        new ArrayList();
    }

    public zzfw() {
        this(10);
    }

    public zzfw(int i) {
        int i2 = i << 2;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.a = new int[i5];
        this.b = new wh4[i5];
        this.c = 0;
    }

    public final /* synthetic */ Object clone() {
        int i = this.c;
        zzfw zzfwVar = new zzfw(i);
        System.arraycopy(this.a, 0, zzfwVar.a, 0, i);
        for (int i2 = 0; i2 < i; i2++) {
            wh4[] wh4VarArr = this.b;
            if (wh4VarArr[i2] != null) {
                zzfwVar.b[i2] = (wh4) wh4VarArr[i2].clone();
            }
        }
        zzfwVar.c = i;
        return zzfwVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfw)) {
            return false;
        }
        zzfw zzfwVar = (zzfw) obj;
        int i = this.c;
        if (i != zzfwVar.c) {
            return false;
        }
        int[] iArr = this.a;
        int[] iArr2 = zzfwVar.a;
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
            wh4[] wh4VarArr = this.b;
            wh4[] wh4VarArr2 = zzfwVar.b;
            int i3 = this.c;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    z2 = true;
                    break;
                }
                if (!wh4VarArr[i4].equals(wh4VarArr2[i4])) {
                    z2 = false;
                    break;
                }
                i4++;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 17;
        for (int i = 0; i < this.c; i++) {
            iHashCode = (((iHashCode * 31) + this.a[i]) * 31) + this.b[i].hashCode();
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.c == 0;
    }
}
