package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class Of extends AbstractC0339e {
    private static byte[] l;
    private static volatile boolean m;
    public Tf b;
    public Lf c;
    public String d;
    public int e;
    public Rf[] f;
    public int g;
    public a h;
    public byte[] i;
    public byte[] j;
    public Nf[] k;

    public Of() {
        if (!m) {
            synchronized (C0288c.a) {
                if (!m) {
                    l = C0288c.a("JVM");
                    m = true;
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
        int i4 = this.g;
        if (i4 != 0) {
            c0262b.d(6, i4);
        }
        a aVar = this.h;
        if (aVar != null) {
            c0262b.b(7, aVar);
        }
        if (!Arrays.equals(this.i, l)) {
            c0262b.b(8, this.i);
        }
        if (!Arrays.equals(this.j, C0389g.d)) {
            c0262b.b(9, this.j);
        }
        Nf[] nfArr = this.k;
        if (nfArr == null || nfArr.length <= 0) {
            return;
        }
        while (true) {
            Nf[] nfArr2 = this.k;
            if (i2 >= nfArr2.length) {
                return;
            }
            Nf nf = nfArr2[i2];
            if (nf != null) {
                c0262b.b(10, nf);
            }
            i2++;
        }
    }

    public Of b() {
        this.b = null;
        this.c = null;
        this.d = "";
        this.e = -1;
        this.f = Rf.c();
        this.g = 0;
        this.h = null;
        this.i = (byte[]) l.clone();
        this.j = C0389g.d;
        this.k = Nf.c();
        this.a = -1;
        return this;
    }

    public static final class a extends AbstractC0339e {
        public byte[] b;
        public Qf c;

        public a() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            if (!Arrays.equals(this.b, C0389g.d)) {
                c0262b.b(1, this.b);
            }
            Qf qf = this.c;
            if (qf != null) {
                c0262b.b(2, qf);
            }
        }

        public a b() {
            this.b = C0389g.d;
            this.c = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            int iA = Arrays.equals(this.b, C0389g.d) ? 0 : 0 + C0262b.a(1, this.b);
            Qf qf = this.c;
            return qf != null ? iA + C0262b.a(2, qf) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public AbstractC0339e a(C0236a c0236a) throws C0314d {
            while (true) {
                int iL = c0236a.l();
                if (iL == 0) {
                    break;
                }
                if (iL == 10) {
                    this.b = c0236a.d();
                } else if (iL != 18) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    if (this.c == null) {
                        this.c = new Qf();
                    }
                    c0236a.a(this.c);
                }
            }
            return this;
        }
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
        int i4 = this.g;
        if (i4 != 0) {
            iA += C0262b.a(6, i4);
        }
        a aVar = this.h;
        if (aVar != null) {
            iA += C0262b.a(7, aVar);
        }
        if (!Arrays.equals(this.i, l)) {
            iA += C0262b.a(8, this.i);
        }
        if (!Arrays.equals(this.j, C0389g.d)) {
            iA += C0262b.a(9, this.j);
        }
        Nf[] nfArr = this.k;
        if (nfArr != null && nfArr.length > 0) {
            while (true) {
                Nf[] nfArr2 = this.k;
                if (i >= nfArr2.length) {
                    break;
                }
                Nf nf = nfArr2[i];
                if (nf != null) {
                    iA += C0262b.a(10, nf);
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
                case 48:
                    int iH2 = c0236a.h();
                    if (iH2 == 0 || iH2 == 1) {
                        this.g = iH2;
                    }
                    break;
                case 58:
                    if (this.h == null) {
                        this.h = new a();
                    }
                    c0236a.a(this.h);
                    break;
                case 66:
                    this.i = c0236a.d();
                    break;
                case 74:
                    this.j = c0236a.d();
                    break;
                case 82:
                    int iA2 = C0389g.a(c0236a, 82);
                    Nf[] nfArr = this.k;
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
                    this.k = nfArr2;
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
