package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class Mf extends AbstractC0339e {
    public Lf b;
    public String c;
    public int d;

    public Mf() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        Lf lf = this.b;
        if (lf != null) {
            c0262b.b(1, lf);
        }
        if (!this.c.equals("")) {
            c0262b.b(2, this.c);
        }
        int i = this.d;
        if (i != -1) {
            c0262b.d(3, i);
        }
    }

    public Mf b() {
        this.b = null;
        this.c = "";
        this.d = -1;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        Lf lf = this.b;
        int iA = lf != null ? 0 + C0262b.a(1, lf) : 0;
        if (!this.c.equals("")) {
            iA += C0262b.a(2, this.c);
        }
        int i = this.d;
        return i != -1 ? iA + C0262b.a(3, i) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public AbstractC0339e a(C0236a c0236a) throws C0314d {
        while (true) {
            int iL = c0236a.l();
            if (iL == 0) {
                break;
            }
            if (iL == 10) {
                if (this.b == null) {
                    this.b = new Lf();
                }
                c0236a.a(this.b);
            } else if (iL == 18) {
                this.c = c0236a.k();
            } else if (iL != 24) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                int iH = c0236a.h();
                if (iH == -1 || iH == 0 || iH == 1) {
                    this.d = iH;
                }
            }
        }
        return this;
    }
}
