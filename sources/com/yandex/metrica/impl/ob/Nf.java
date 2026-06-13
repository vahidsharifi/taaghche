package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class Nf extends AbstractC0339e {
    private static volatile Nf[] d;
    public byte[] b;
    public byte[] c;

    public Nf() {
        b();
    }

    public static Nf[] c() {
        if (d == null) {
            synchronized (C0288c.a) {
                if (d == null) {
                    d = new Nf[0];
                }
            }
        }
        return d;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
        byte[] bArr = this.b;
        byte[] bArr2 = C0389g.d;
        if (!Arrays.equals(bArr, bArr2)) {
            c0262b.b(1, this.b);
        }
        if (Arrays.equals(this.c, bArr2)) {
            return;
        }
        c0262b.b(2, this.c);
    }

    public Nf b() {
        byte[] bArr = C0389g.d;
        this.b = bArr;
        this.c = bArr;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        byte[] bArr = this.b;
        byte[] bArr2 = C0389g.d;
        int iA = Arrays.equals(bArr, bArr2) ? 0 : 0 + C0262b.a(1, this.b);
        return !Arrays.equals(this.c, bArr2) ? iA + C0262b.a(2, this.c) : iA;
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
                this.c = c0236a.d();
            }
        }
        return this;
    }
}
