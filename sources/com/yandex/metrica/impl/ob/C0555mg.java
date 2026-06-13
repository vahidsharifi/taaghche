package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0555mg extends AbstractC0339e {
    public a[] b;
    public String c;
    public long d;
    public boolean e;
    public boolean f;

    public C0555mg() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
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
        c0262b.c(3, this.d);
        c0262b.b(4, this.e);
        c0262b.b(5, this.f);
    }

    public C0555mg b() {
        this.b = a.c();
        this.c = "";
        this.d = 0L;
        this.e = false;
        this.f = false;
        this.a = -1;
        return this;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mg$a */
    public static final class a extends AbstractC0339e {
        private static volatile a[] d;
        public String b;
        public String[] c;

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
            String[] strArr = this.c;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            int i = 0;
            while (true) {
                String[] strArr2 = this.c;
                if (i >= strArr2.length) {
                    return;
                }
                String str = strArr2[i];
                if (str != null) {
                    c0262b.b(2, str);
                }
                i++;
            }
        }

        public a b() {
            this.b = "";
            this.c = C0389g.b;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            int i = 0;
            int iA = C0262b.a(1, this.b) + 0;
            String[] strArr = this.c;
            if (strArr == null || strArr.length <= 0) {
                return iA;
            }
            int iA2 = 0;
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.c;
                if (i >= strArr2.length) {
                    return iA + iA2 + (i2 * 1);
                }
                String str = strArr2[i];
                if (str != null) {
                    i2++;
                    iA2 = C0262b.a(str) + iA2;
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
                if (iL == 10) {
                    this.b = c0236a.k();
                } else if (iL != 18) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    int iA = C0389g.a(c0236a, 18);
                    String[] strArr = this.c;
                    int length = strArr == null ? 0 : strArr.length;
                    int i = iA + length;
                    String[] strArr2 = new String[i];
                    if (length != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                    }
                    while (length < i - 1) {
                        strArr2[length] = c0236a.k();
                        c0236a.l();
                        length++;
                    }
                    strArr2[length] = c0236a.k();
                    this.c = strArr2;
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
        return C0262b.a(5, this.f) + C0262b.a(4, this.e) + C0262b.a(3, this.d) + C0262b.a(2, this.c) + i;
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
            } else if (iL == 18) {
                this.c = c0236a.k();
            } else if (iL == 24) {
                this.d = c0236a.i();
            } else if (iL == 32) {
                this.e = c0236a.c();
            } else if (iL != 40) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                this.f = c0236a.c();
            }
        }
        return this;
    }
}
