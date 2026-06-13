package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class Vf extends AbstractC0339e {
    public byte[] b;

    public Vf() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
        if (Arrays.equals(this.b, C0389g.d)) {
            return;
        }
        c0262b.b(1, this.b);
    }

    public Vf b() {
        this.b = C0389g.d;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        if (Arrays.equals(this.b, C0389g.d)) {
            return 0;
        }
        return 0 + C0262b.a(1, this.b);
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
                this.b = c0236a.d();
            }
        }
        return this;
    }
}
