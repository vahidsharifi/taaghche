package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class Zf extends AbstractC0339e {
    private static volatile Zf[] g;
    public String b;
    public int c;
    public String d;
    public boolean e;
    public long f;

    public Zf() {
        b();
    }

    public static Zf[] c() {
        if (g == null) {
            synchronized (C0288c.a) {
                if (g == null) {
                    g = new Zf[0];
                }
            }
        }
        return g;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        c0262b.b(1, this.b);
        int i = this.c;
        if (i != 0) {
            c0262b.e(2, i);
        }
        if (!this.d.equals("")) {
            c0262b.b(3, this.d);
        }
        boolean z = this.e;
        if (z) {
            c0262b.b(4, z);
        }
        long j = this.f;
        if (j != 0) {
            c0262b.e(5, j);
        }
    }

    public Zf b() {
        this.b = "";
        this.c = 0;
        this.d = "";
        this.e = false;
        this.f = 0L;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        int iA = C0262b.a(1, this.b) + 0;
        int i = this.c;
        if (i != 0) {
            iA += C0262b.b(2, i);
        }
        if (!this.d.equals("")) {
            iA += C0262b.a(3, this.d);
        }
        boolean z = this.e;
        if (z) {
            iA += C0262b.a(4, z);
        }
        long j = this.f;
        return j != 0 ? iA + C0262b.b(5, j) : iA;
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
            } else if (iL == 26) {
                this.d = c0236a.k();
            } else if (iL == 32) {
                this.e = c0236a.c();
            } else if (iL != 40) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                this.f = c0236a.i();
            }
        }
        return this;
    }
}
