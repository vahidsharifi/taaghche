package defpackage;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a63 extends kt {
    public final transient byte[][] f;
    public final transient int[] g;

    public a63(fs fsVar, int i) {
        super(null);
        qs3.a(fsVar.b, 0L, i);
        t53 t53Var = fsVar.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = t53Var.c;
            int i6 = t53Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            t53Var = t53Var.f;
        }
        this.f = new byte[i4][];
        this.g = new int[i4 * 2];
        t53 t53Var2 = fsVar.a;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.f;
            bArr[i7] = t53Var2.a;
            int i8 = t53Var2.c;
            int i9 = t53Var2.b;
            int i10 = (i8 - i9) + i2;
            i2 = i10 > i ? i : i10;
            int[] iArr = this.g;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            t53Var2.d = true;
            i7++;
            t53Var2 = t53Var2.f;
        }
    }

    private Object writeReplace() {
        return w0();
    }

    @Override // defpackage.kt
    public final boolean I(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > V() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iQ0 = q0(i);
        while (true) {
            boolean z = true;
            if (i3 <= 0) {
                return true;
            }
            int i4 = iQ0 == 0 ? 0 : this.g[iQ0 - 1];
            int iMin = Math.min(i3, ((this.g[iQ0] - i4) + i4) - i);
            int[] iArr = this.g;
            byte[][] bArr2 = this.f;
            int i5 = (i - i4) + iArr[bArr2.length + iQ0];
            byte[] bArr3 = bArr2[iQ0];
            Charset charset = qs3.a;
            int i6 = 0;
            while (true) {
                if (i6 >= iMin) {
                    break;
                }
                if (bArr3[i6 + i5] != bArr[i6 + i2]) {
                    z = false;
                    break;
                }
                i6++;
            }
            if (!z) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iQ0++;
        }
    }

    @Override // defpackage.kt
    public final boolean R(kt ktVar, int i) {
        if (V() - i < 0) {
            return false;
        }
        int iQ0 = q0(0);
        int i2 = 0;
        int i3 = 0;
        while (i > 0) {
            int i4 = iQ0 == 0 ? 0 : this.g[iQ0 - 1];
            int iMin = Math.min(i, ((this.g[iQ0] - i4) + i4) - i2);
            int[] iArr = this.g;
            byte[][] bArr = this.f;
            if (!ktVar.I(i3, bArr[iQ0], (i2 - i4) + iArr[bArr.length + iQ0], iMin)) {
                return false;
            }
            i2 += iMin;
            i3 += iMin;
            i -= iMin;
            iQ0++;
        }
        return true;
    }

    @Override // defpackage.kt
    public final int V() {
        return this.g[this.f.length - 1];
    }

    @Override // defpackage.kt
    public final kt X() {
        return w0().X();
    }

    @Override // defpackage.kt
    public final String a() {
        return w0().a();
    }

    @Override // defpackage.kt
    public final kt a0() {
        return w0().a0();
    }

    @Override // defpackage.kt
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kt) {
            kt ktVar = (kt) obj;
            if (ktVar.V() == V() && R(ktVar, V())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kt
    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int length = this.f.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.f[i2];
            int[] iArr = this.g;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.b = i4;
        return i4;
    }

    @Override // defpackage.kt
    public final byte j(int i) {
        qs3.a(this.g[this.f.length - 1], i, 1L);
        int iQ0 = q0(i);
        int i2 = iQ0 == 0 ? 0 : this.g[iQ0 - 1];
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        return bArr[iQ0][(i - i2) + iArr[bArr.length + iQ0]];
    }

    @Override // defpackage.kt
    public final String l() {
        return w0().l();
    }

    @Override // defpackage.kt
    public final byte[] n0() {
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.g;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // defpackage.kt
    public final String o0() {
        return w0().o0();
    }

    @Override // defpackage.kt
    public final void p0(fs fsVar) {
        int length = this.f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            t53 t53Var = new t53(this.f[i], i3, (i3 + i4) - i2);
            t53 t53Var2 = fsVar.a;
            if (t53Var2 == null) {
                t53Var.g = t53Var;
                t53Var.f = t53Var;
                fsVar.a = t53Var;
            } else {
                t53Var2.g.b(t53Var);
            }
            i++;
            i2 = i4;
        }
        fsVar.b += (long) i2;
    }

    public final int q0(int i) {
        int iBinarySearch = Arrays.binarySearch(this.g, 0, this.f.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    @Override // defpackage.kt
    public final String toString() {
        return w0().toString();
    }

    public final kt w0() {
        return new kt(n0());
    }

    @Override // defpackage.kt
    public final byte[] x() {
        return n0();
    }
}
