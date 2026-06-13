package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class Sf extends AbstractC0339e {
    private static volatile Sf[] h;
    public String b;
    public int c;
    public long d;
    public String e;
    public int f;
    public Rf[] g;

    public Sf() {
        b();
    }

    public static Sf[] c() {
        if (h == null) {
            synchronized (C0288c.a) {
                if (h == null) {
                    h = new Sf[0];
                }
            }
        }
        return h;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        c0262b.b(1, this.b);
        c0262b.e(2, this.c);
        c0262b.d(3, this.d);
        if (!this.e.equals("")) {
            c0262b.b(4, this.e);
        }
        int i = this.f;
        if (i != 0) {
            c0262b.f(5, i);
        }
        Rf[] rfArr = this.g;
        if (rfArr == null || rfArr.length <= 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            Rf[] rfArr2 = this.g;
            if (i2 >= rfArr2.length) {
                return;
            }
            Rf rf = rfArr2[i2];
            if (rf != null) {
                c0262b.b(6, rf);
            }
            i2++;
        }
    }

    public Sf b() {
        this.b = "";
        this.c = 0;
        this.d = 0L;
        this.e = "";
        this.f = 0;
        this.g = Rf.c();
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        int i = 0;
        int iB = C0262b.b(2, this.c) + C0262b.a(1, this.b) + 0;
        long j = this.d;
        int iA = C0262b.a((j >> 63) ^ (j << 1)) + C0262b.c(3) + iB;
        if (!this.e.equals("")) {
            iA += C0262b.a(4, this.e);
        }
        int i2 = this.f;
        if (i2 != 0) {
            iA += C0262b.c(5, i2);
        }
        Rf[] rfArr = this.g;
        if (rfArr != null && rfArr.length > 0) {
            while (true) {
                Rf[] rfArr2 = this.g;
                if (i >= rfArr2.length) {
                    break;
                }
                Rf rf = rfArr2[i];
                if (rf != null) {
                    iA += C0262b.a(6, rf);
                }
                i++;
            }
        }
        return iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public AbstractC0339e a(C0236a c0236a) throws C0314d {
        while (true) {
            int iL = c0236a.l();
            if (iL == 0) {
                break;
            }
            if (iL == 10) {
                this.b = c0236a.k();
            } else if (iL == 16) {
                this.c = c0236a.j();
            } else if (iL == 24) {
                long jI = c0236a.i();
                this.d = (-(jI & 1)) ^ (jI >>> 1);
            } else if (iL == 34) {
                this.e = c0236a.k();
            } else if (iL == 40) {
                this.f = c0236a.h();
            } else if (iL != 50) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                int iA = C0389g.a(c0236a, 50);
                Rf[] rfArr = this.g;
                int length = rfArr == null ? 0 : rfArr.length;
                int i = iA + length;
                Rf[] rfArr2 = new Rf[i];
                if (length != 0) {
                    System.arraycopy(rfArr, 0, rfArr2, 0, length);
                }
                while (length < i - 1) {
                    rfArr2[length] = new Rf();
                    c0236a.a(rfArr2[length]);
                    c0236a.l();
                    length++;
                }
                rfArr2[length] = new Rf();
                c0236a.a(rfArr2[length]);
                this.g = rfArr2;
            }
        }
        return this;
    }
}
