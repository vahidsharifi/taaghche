package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class Rf extends AbstractC0339e {
    private static volatile Rf[] h;
    public String b;
    public String c;
    public int d;
    public String e;
    public boolean f;
    public int g;

    public Rf() {
        b();
    }

    public static Rf[] c() {
        if (h == null) {
            synchronized (C0288c.a) {
                if (h == null) {
                    h = new Rf[0];
                }
            }
        }
        return h;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        if (!this.b.equals("")) {
            c0262b.b(1, this.b);
        }
        if (!this.c.equals("")) {
            c0262b.b(2, this.c);
        }
        int i = this.d;
        if (i != -1) {
            c0262b.e(3, i);
        }
        if (!this.e.equals("")) {
            c0262b.b(4, this.e);
        }
        boolean z = this.f;
        if (z) {
            c0262b.b(5, z);
        }
        int i2 = this.g;
        if (i2 != -1) {
            c0262b.e(6, i2);
        }
    }

    public Rf b() {
        this.b = "";
        this.c = "";
        this.d = -1;
        this.e = "";
        this.f = false;
        this.g = -1;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        int iA = this.b.equals("") ? 0 : 0 + C0262b.a(1, this.b);
        if (!this.c.equals("")) {
            iA += C0262b.a(2, this.c);
        }
        int i = this.d;
        if (i != -1) {
            iA += C0262b.b(3, i);
        }
        if (!this.e.equals("")) {
            iA += C0262b.a(4, this.e);
        }
        boolean z = this.f;
        if (z) {
            iA += C0262b.a(5, z);
        }
        int i2 = this.g;
        return i2 != -1 ? iA + C0262b.b(6, i2) : iA;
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
            } else if (iL == 24) {
                this.d = c0236a.j();
            } else if (iL == 34) {
                this.e = c0236a.k();
            } else if (iL == 40) {
                this.f = c0236a.c();
            } else if (iL != 48) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                this.g = c0236a.j();
            }
        }
        return this;
    }
}
