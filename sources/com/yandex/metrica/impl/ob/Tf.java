package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class Tf extends AbstractC0339e {
    private static volatile Tf[] g;
    public String b;
    public String c;
    public Rf[] d;
    public Tf e;
    public Tf[] f;

    public Tf() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        c0262b.b(1, this.b);
        if (!this.c.equals("")) {
            c0262b.b(2, this.c);
        }
        Rf[] rfArr = this.d;
        int i = 0;
        if (rfArr != null && rfArr.length > 0) {
            int i2 = 0;
            while (true) {
                Rf[] rfArr2 = this.d;
                if (i2 >= rfArr2.length) {
                    break;
                }
                Rf rf = rfArr2[i2];
                if (rf != null) {
                    c0262b.b(3, rf);
                }
                i2++;
            }
        }
        Tf tf = this.e;
        if (tf != null) {
            c0262b.b(4, tf);
        }
        Tf[] tfArr = this.f;
        if (tfArr == null || tfArr.length <= 0) {
            return;
        }
        while (true) {
            Tf[] tfArr2 = this.f;
            if (i >= tfArr2.length) {
                return;
            }
            Tf tf2 = tfArr2[i];
            if (tf2 != null) {
                c0262b.b(5, tf2);
            }
            i++;
        }
    }

    public Tf b() {
        this.b = "";
        this.c = "";
        this.d = Rf.c();
        this.e = null;
        if (g == null) {
            synchronized (C0288c.a) {
                if (g == null) {
                    g = new Tf[0];
                }
            }
        }
        this.f = g;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        int i = 0;
        int iA = C0262b.a(1, this.b) + 0;
        if (!this.c.equals("")) {
            iA += C0262b.a(2, this.c);
        }
        Rf[] rfArr = this.d;
        if (rfArr != null && rfArr.length > 0) {
            int i2 = 0;
            while (true) {
                Rf[] rfArr2 = this.d;
                if (i2 >= rfArr2.length) {
                    break;
                }
                Rf rf = rfArr2[i2];
                if (rf != null) {
                    iA += C0262b.a(3, rf);
                }
                i2++;
            }
        }
        Tf tf = this.e;
        if (tf != null) {
            iA += C0262b.a(4, tf);
        }
        Tf[] tfArr = this.f;
        if (tfArr != null && tfArr.length > 0) {
            while (true) {
                Tf[] tfArr2 = this.f;
                if (i >= tfArr2.length) {
                    break;
                }
                Tf tf2 = tfArr2[i];
                if (tf2 != null) {
                    iA += C0262b.a(5, tf2);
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
            } else if (iL == 18) {
                this.c = c0236a.k();
            } else if (iL == 26) {
                int iA = C0389g.a(c0236a, 26);
                Rf[] rfArr = this.d;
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
                this.d = rfArr2;
            } else if (iL == 34) {
                if (this.e == null) {
                    this.e = new Tf();
                }
                c0236a.a(this.e);
            } else if (iL != 42) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                int iA2 = C0389g.a(c0236a, 42);
                Tf[] tfArr = this.f;
                int length2 = tfArr == null ? 0 : tfArr.length;
                int i2 = iA2 + length2;
                Tf[] tfArr2 = new Tf[i2];
                if (length2 != 0) {
                    System.arraycopy(tfArr, 0, tfArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    tfArr2[length2] = new Tf();
                    c0236a.a(tfArr2[length2]);
                    c0236a.l();
                    length2++;
                }
                tfArr2[length2] = new Tf();
                c0236a.a(tfArr2[length2]);
                this.f = tfArr2;
            }
        }
        return this;
    }
}
