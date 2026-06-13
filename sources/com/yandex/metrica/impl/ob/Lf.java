package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class Lf extends AbstractC0339e {
    public Sf b;
    public Sf[] c;
    public String d;

    public Lf() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        Sf sf = this.b;
        if (sf != null) {
            c0262b.b(1, sf);
        }
        Sf[] sfArr = this.c;
        if (sfArr != null && sfArr.length > 0) {
            int i = 0;
            while (true) {
                Sf[] sfArr2 = this.c;
                if (i >= sfArr2.length) {
                    break;
                }
                Sf sf2 = sfArr2[i];
                if (sf2 != null) {
                    c0262b.b(2, sf2);
                }
                i++;
            }
        }
        if (this.d.equals("")) {
            return;
        }
        c0262b.b(3, this.d);
    }

    public Lf b() {
        this.b = null;
        this.c = Sf.c();
        this.d = "";
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        Sf sf = this.b;
        int i = 0;
        int iA = sf != null ? C0262b.a(1, sf) + 0 : 0;
        Sf[] sfArr = this.c;
        if (sfArr != null && sfArr.length > 0) {
            while (true) {
                Sf[] sfArr2 = this.c;
                if (i >= sfArr2.length) {
                    break;
                }
                Sf sf2 = sfArr2[i];
                if (sf2 != null) {
                    iA += C0262b.a(2, sf2);
                }
                i++;
            }
        }
        return !this.d.equals("") ? iA + C0262b.a(3, this.d) : iA;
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
                    this.b = new Sf();
                }
                c0236a.a(this.b);
            } else if (iL == 18) {
                int iA = C0389g.a(c0236a, 18);
                Sf[] sfArr = this.c;
                int length = sfArr == null ? 0 : sfArr.length;
                int i = iA + length;
                Sf[] sfArr2 = new Sf[i];
                if (length != 0) {
                    System.arraycopy(sfArr, 0, sfArr2, 0, length);
                }
                while (length < i - 1) {
                    sfArr2[length] = new Sf();
                    c0236a.a(sfArr2[length]);
                    c0236a.l();
                    length++;
                }
                sfArr2[length] = new Sf();
                c0236a.a(sfArr2[length]);
                this.c = sfArr2;
            } else if (iL != 26) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                this.d = c0236a.k();
            }
        }
        return this;
    }
}
