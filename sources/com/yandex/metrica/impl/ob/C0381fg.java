package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0381fg extends AbstractC0339e {
    public a[] b;
    public boolean c;

    public C0381fg() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
        a[] aVarArr = this.b;
        if (aVarArr != null && aVarArr.length > 0) {
            int i = 0;
            while (true) {
                a[] aVarArr2 = this.b;
                if (i >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i];
                if (aVar != null) {
                    c0262b.b(1, aVar);
                }
                i++;
            }
        }
        c0262b.b(2, this.c);
    }

    public C0381fg b() {
        this.b = a.c();
        this.c = false;
        this.a = -1;
        return this;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fg$a */
    public static final class a extends AbstractC0339e {
        private static volatile a[] g;
        public int b;
        public String c;
        public String d;
        public long e;
        public long f;

        public a() {
            b();
        }

        public static a[] c() {
            if (g == null) {
                synchronized (C0288c.a) {
                    if (g == null) {
                        g = new a[0];
                    }
                }
            }
            return g;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
            c0262b.d(1, this.b);
            c0262b.b(2, this.c);
            c0262b.b(3, this.d);
            c0262b.e(4, this.e);
            c0262b.e(5, this.f);
        }

        public a b() {
            this.b = 1;
            this.c = "";
            this.d = "";
            this.e = 0L;
            this.f = 0L;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            return C0262b.b(5, this.f) + C0262b.b(4, this.e) + C0262b.a(3, this.d) + C0262b.a(2, this.c) + C0262b.a(1, this.b) + 0;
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
                    if (iH == 1 || iH == 2 || iH == 3) {
                        this.b = iH;
                    }
                } else if (iL == 18) {
                    this.c = c0236a.k();
                } else if (iL == 26) {
                    this.d = c0236a.k();
                } else if (iL == 32) {
                    this.e = c0236a.i();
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

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        a[] aVarArr = this.b;
        int i = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int iA = 0;
            while (true) {
                a[] aVarArr2 = this.b;
                if (i >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i];
                if (aVar != null) {
                    iA += C0262b.a(1, aVar);
                }
                i++;
            }
            i = iA;
        }
        return C0262b.a(2, this.c) + i;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public AbstractC0339e a(C0236a c0236a) throws C0314d {
        while (true) {
            int iL = c0236a.l();
            if (iL == 0) {
                break;
            }
            if (iL == 10) {
                int iA = C0389g.a(c0236a, 10);
                a[] aVarArr = this.b;
                int length = aVarArr == null ? 0 : aVarArr.length;
                int i = iA + length;
                a[] aVarArr2 = new a[i];
                if (length != 0) {
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                }
                while (length < i - 1) {
                    aVarArr2[length] = new a();
                    c0236a.a(aVarArr2[length]);
                    c0236a.l();
                    length++;
                }
                aVarArr2[length] = new a();
                c0236a.a(aVarArr2[length]);
                this.b = aVarArr2;
            } else if (iL != 16) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                this.c = c0236a.c();
            }
        }
        return this;
    }
}
