package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class Qf extends AbstractC0339e {
    public int b;
    public String c;

    public Qf() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        int i = this.b;
        if (i != 0) {
            c0262b.d(1, i);
        }
        if (this.c.equals("")) {
            return;
        }
        c0262b.b(2, this.c);
    }

    public Qf b() {
        this.b = 0;
        this.c = "";
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        int i = this.b;
        int iA = i != 0 ? 0 + C0262b.a(1, i) : 0;
        return !this.c.equals("") ? iA + C0262b.a(2, this.c) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public AbstractC0339e a(C0236a c0236a) throws C0314d {
        while (true) {
            int iL = c0236a.l();
            if (iL == 0) {
                break;
            }
            if (iL == 8) {
                int iH = c0236a.h();
                if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                    this.b = iH;
                }
            } else if (iL != 18) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                this.c = c0236a.k();
            }
        }
        return this;
    }
}
