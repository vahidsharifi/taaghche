package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0431hg extends AbstractC0339e {
    public boolean b;
    public int c;
    public int d;
    public int[] e;

    public C0431hg() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
        c0262b.b(1, this.b);
        c0262b.f(2, this.c);
        c0262b.f(3, this.d);
        int[] iArr = this.e;
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr2 = this.e;
            if (i >= iArr2.length) {
                return;
            }
            c0262b.d(4, iArr2[i]);
            i++;
        }
    }

    public C0431hg b() {
        this.b = false;
        this.c = 0;
        this.d = 0;
        this.e = C0389g.a;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        int i = 0;
        int iC = C0262b.c(3, this.d) + C0262b.c(2, this.c) + C0262b.a(1, this.b) + 0;
        int[] iArr = this.e;
        if (iArr == null || iArr.length <= 0) {
            return iC;
        }
        int iA = 0;
        while (true) {
            int[] iArr2 = this.e;
            if (i < iArr2.length) {
                iA += C0262b.a(iArr2[i]);
                i++;
            } else {
                return iC + iA + (iArr2.length * 1);
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public AbstractC0339e a(C0236a c0236a) throws C0314d {
        while (true) {
            int iL = c0236a.l();
            if (iL == 0) {
                break;
            }
            if (iL == 8) {
                this.b = c0236a.c();
            } else if (iL == 16) {
                this.c = c0236a.h();
            } else if (iL == 24) {
                this.d = c0236a.h();
            } else if (iL == 32) {
                int iA = C0389g.a(c0236a, 32);
                int[] iArr = this.e;
                int length = iArr == null ? 0 : iArr.length;
                int i = iA + length;
                int[] iArr2 = new int[i];
                if (length != 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                }
                while (length < i - 1) {
                    iArr2[length] = c0236a.h();
                    c0236a.l();
                    length++;
                }
                iArr2[length] = c0236a.h();
                this.e = iArr2;
            } else if (iL != 34) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                int iC = c0236a.c(c0236a.h());
                int iB = c0236a.b();
                int i2 = 0;
                while (c0236a.a() > 0) {
                    c0236a.h();
                    i2++;
                }
                c0236a.e(iB);
                int[] iArr3 = this.e;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int i3 = i2 + length2;
                int[] iArr4 = new int[i3];
                if (length2 != 0) {
                    System.arraycopy(iArr3, 0, iArr4, 0, length2);
                }
                while (length2 < i3) {
                    iArr4[length2] = c0236a.h();
                    length2++;
                }
                this.e = iArr4;
                c0236a.b(iC);
            }
        }
        return this;
    }
}
