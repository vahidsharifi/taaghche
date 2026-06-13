package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0279bg extends AbstractC0339e {
    public String b;
    public long c;
    public long d;
    public int e;

    public C0279bg() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        if (!this.b.equals("")) {
            c0262b.b(1, this.b);
        }
        long j = this.c;
        if (j != 0) {
            c0262b.e(2, j);
        }
        long j2 = this.d;
        if (j2 != 0) {
            c0262b.e(3, j2);
        }
        int i = this.e;
        if (i != 0) {
            c0262b.d(4, i);
        }
    }

    public C0279bg b() {
        this.b = "";
        this.c = 0L;
        this.d = 0L;
        this.e = 0;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        int iA = this.b.equals("") ? 0 : 0 + C0262b.a(1, this.b);
        long j = this.c;
        if (j != 0) {
            iA += C0262b.b(2, j);
        }
        long j2 = this.d;
        if (j2 != 0) {
            iA += C0262b.b(3, j2);
        }
        int i = this.e;
        return i != 0 ? iA + C0262b.a(4, i) : iA;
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
                this.c = c0236a.i();
            } else if (iL == 24) {
                this.d = c0236a.i();
            } else if (iL != 32) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                int iH = c0236a.h();
                if (iH == 0 || iH == 1 || iH == 2) {
                    this.e = iH;
                }
            }
        }
        return this;
    }

    public static C0279bg a(byte[] bArr) {
        return (C0279bg) AbstractC0339e.a(new C0279bg(), bArr);
    }
}
