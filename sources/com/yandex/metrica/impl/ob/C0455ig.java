package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0455ig extends AbstractC0339e {
    public a[] b;

    public C0455ig() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
        a[] aVarArr = this.b;
        if (aVarArr == null || aVarArr.length <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            a[] aVarArr2 = this.b;
            if (i >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i];
            if (aVar != null) {
                c0262b.b(1, aVar);
            }
            i++;
        }
    }

    public C0455ig b() {
        this.b = a.c();
        this.a = -1;
        return this;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ig$a */
    public static final class a extends AbstractC0339e {
        private static volatile a[] d;
        public String b;
        public boolean c;

        public a() {
            b();
        }

        public static a[] c() {
            if (d == null) {
                synchronized (C0288c.a) {
                    if (d == null) {
                        d = new a[0];
                    }
                }
            }
            return d;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
            c0262b.b(1, this.b);
            c0262b.b(2, this.c);
        }

        public a b() {
            this.b = "";
            this.c = false;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            return C0262b.a(2, this.c) + C0262b.a(1, this.b) + 0;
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

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        a[] aVarArr = this.b;
        int i = 0;
        if (aVarArr == null || aVarArr.length <= 0) {
            return 0;
        }
        int iA = 0;
        while (true) {
            a[] aVarArr2 = this.b;
            if (i >= aVarArr2.length) {
                return iA;
            }
            a aVar = aVarArr2[i];
            if (aVar != null) {
                iA += C0262b.a(1, aVar);
            }
            i++;
        }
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
            }
        }
        return this;
    }
}
