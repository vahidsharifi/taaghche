package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class Pf extends AbstractC0339e {
    private static byte[] m;
    private static volatile boolean n;
    public Tf b;
    public Lf c;
    public String d;
    public int e;
    public Rf[] f;
    public String g;
    public int h;
    public a i;
    public byte[] j;
    public byte[] k;
    public Nf[] l;

    public static final class a extends AbstractC0339e {
        public String b;

        public a() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
            c0262b.b(1, this.b);
        }

        public a b() {
            this.b = "";
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            return C0262b.a(1, this.b) + 0;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public AbstractC0339e a(C0236a c0236a) throws C0314d {
            while (true) {
                int iL = c0236a.l();
                if (iL == 0) {
                    break;
                }
                if (iL != 10) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    this.b = c0236a.k();
                }
            }
            return this;
        }
    }

    public Pf() {
        if (!n) {
            synchronized (C0288c.a) {
                if (!n) {
                    m = C0288c.a("JVM");
                    n = true;
                }
            }
        }
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        Tf tf = this.b;
        if (tf != null) {
            c0262b.b(1, tf);
        }
        Lf lf = this.c;
        if (lf != null) {
            c0262b.b(2, lf);
        }
        if (!this.d.equals("")) {
            c0262b.b(3, this.d);
        }
        int i = this.e;
        if (i != -1) {
            c0262b.d(4, i);
        }
        Rf[] rfArr = this.f;
        int i2 = 0;
        if (rfArr != null && rfArr.length > 0) {
            int i3 = 0;
            while (true) {
                Rf[] rfArr2 = this.f;
                if (i3 >= rfArr2.length) {
                    break;
                }
                Rf rf = rfArr2[i3];
                if (rf != null) {
                    c0262b.b(5, rf);
                }
                i3++;
            }
        }
        if (!this.g.equals("")) {
            c0262b.b(6, this.g);
        }
        int i4 = this.h;
        if (i4 != 0) {
            c0262b.d(7, i4);
        }
        a aVar = this.i;
        if (aVar != null) {
            c0262b.b(8, aVar);
        }
        if (!Arrays.equals(this.j, m)) {
            c0262b.b(9, this.j);
        }
        if (!Arrays.equals(this.k, C0389g.d)) {
            c0262b.b(10, this.k);
        }
        Nf[] nfArr = this.l;
        if (nfArr == null || nfArr.length <= 0) {
            return;
        }
        while (true) {
            Nf[] nfArr2 = this.l;
            if (i2 >= nfArr2.length) {
                return;
            }
            Nf nf = nfArr2[i2];
            if (nf != null) {
                c0262b.b(11, nf);
            }
            i2++;
        }
    }

    public Pf b() {
        this.b = null;
        this.c = null;
        this.d = "";
        this.e = -1;
        this.f = Rf.c();
        this.g = "";
        this.h = 0;
        this.i = null;
        this.j = (byte[]) m.clone();
        this.k = C0389g.d;
        this.l = Nf.c();
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        Tf tf = this.b;
        int i = 0;
        int iA = tf != null ? C0262b.a(1, tf) + 0 : 0;
        Lf lf = this.c;
        if (lf != null) {
            iA += C0262b.a(2, lf);
        }
        if (!this.d.equals("")) {
            iA += C0262b.a(3, this.d);
        }
        int i2 = this.e;
        if (i2 != -1) {
            iA += C0262b.a(4, i2);
        }
        Rf[] rfArr = this.f;
        if (rfArr != null && rfArr.length > 0) {
            int i3 = 0;
            while (true) {
                Rf[] rfArr2 = this.f;
                if (i3 >= rfArr2.length) {
                    break;
                }
                Rf rf = rfArr2[i3];
                if (rf != null) {
                    iA += C0262b.a(5, rf);
                }
                i3++;
            }
        }
        if (!this.g.equals("")) {
            iA += C0262b.a(6, this.g);
        }
        int i4 = this.h;
        if (i4 != 0) {
            iA += C0262b.a(7, i4);
        }
        a aVar = this.i;
        if (aVar != null) {
            iA += C0262b.a(8, aVar);
        }
        if (!Arrays.equals(this.j, m)) {
            iA += C0262b.a(9, this.j);
        }
        if (!Arrays.equals(this.k, C0389g.d)) {
            iA += C0262b.a(10, this.k);
        }
        Nf[] nfArr = this.l;
        if (nfArr != null && nfArr.length > 0) {
            while (true) {
                Nf[] nfArr2 = this.l;
                if (i >= nfArr2.length) {
                    break;
                }
                Nf nf = nfArr2[i];
                if (nf != null) {
                    iA += C0262b.a(11, nf);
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
            switch (iL) {
                case 0:
                    break;
                case 10:
                    if (this.b == null) {
                        this.b = new Tf();
                    }
                    c0236a.a(this.b);
                    break;
                case 18:
                    if (this.c == null) {
                        this.c = new Lf();
                    }
                    c0236a.a(this.c);
                    break;
                case 26:
                    this.d = c0236a.k();
                    break;
                case 32:
                    int iH = c0236a.h();
                    if (iH == -1 || iH == 0 || iH == 1) {
                        this.e = iH;
                    }
                    break;
                case 42:
                    int iA = C0389g.a(c0236a, 42);
                    Rf[] rfArr = this.f;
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
                    this.f = rfArr2;
                    break;
                case 50:
                    this.g = c0236a.k();
                    break;
                case 56:
                    int iH2 = c0236a.h();
                    if (iH2 == 0 || iH2 == 1) {
                        this.h = iH2;
                    }
                    break;
                case 66:
                    if (this.i == null) {
                        this.i = new a();
                    }
                    c0236a.a(this.i);
                    break;
                case 74:
                    this.j = c0236a.d();
                    break;
                case 82:
                    this.k = c0236a.d();
                    break;
                case 90:
                    int iA2 = C0389g.a(c0236a, 90);
                    Nf[] nfArr = this.l;
                    int length2 = nfArr == null ? 0 : nfArr.length;
                    int i2 = iA2 + length2;
                    Nf[] nfArr2 = new Nf[i2];
                    if (length2 != 0) {
                        System.arraycopy(nfArr, 0, nfArr2, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        nfArr2[length2] = new Nf();
                        c0236a.a(nfArr2[length2]);
                        c0236a.l();
                        length2++;
                    }
                    nfArr2[length2] = new Nf();
                    c0236a.a(nfArr2[length2]);
                    this.l = nfArr2;
                    break;
                default:
                    if (!c0236a.f(iL)) {
                    }
                    break;
            }
        }
        return this;
    }
}
