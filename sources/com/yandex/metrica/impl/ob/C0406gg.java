package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0406gg extends AbstractC0339e {
    public a b;
    public a[] c;

    public C0406gg() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
        a aVar = this.b;
        if (aVar != null) {
            c0262b.b(1, aVar);
        }
        a[] aVarArr = this.c;
        if (aVarArr == null || aVarArr.length <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            a[] aVarArr2 = this.c;
            if (i >= aVarArr2.length) {
                return;
            }
            a aVar2 = aVarArr2[i];
            if (aVar2 != null) {
                c0262b.b(2, aVar2);
            }
            i++;
        }
    }

    public C0406gg b() {
        this.b = null;
        this.c = a.c();
        this.a = -1;
        return this;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gg$b */
    public static final class b extends AbstractC0339e {
        public a[] b;

        public b() {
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

        public b b() {
            this.b = a.c();
            this.a = -1;
            return this;
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gg$b$a */
        public static final class a extends AbstractC0339e {
            private static volatile a[] d;
            public String b;
            public String c;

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
                if (!this.b.equals("")) {
                    c0262b.b(1, this.b);
                }
                if (this.c.equals("")) {
                    return;
                }
                c0262b.b(2, this.c);
            }

            public a b() {
                this.b = "";
                this.c = "";
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC0339e
            public int a() {
                int iA = this.b.equals("") ? 0 : 0 + C0262b.a(1, this.b);
                return !this.c.equals("") ? iA + C0262b.a(2, this.c) : iA;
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
                        this.c = c0236a.k();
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

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gg$a */
    public static final class a extends AbstractC0339e {
        private static volatile a[] d;
        public b b;
        public int c;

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
        public void a(C0262b c0262b) throws C0262b.a {
            b bVar = this.b;
            if (bVar != null) {
                c0262b.b(1, bVar);
            }
            int i = this.c;
            if (i != 0) {
                c0262b.d(2, i);
            }
        }

        public a b() {
            this.b = null;
            this.c = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            b bVar = this.b;
            int iA = bVar != null ? 0 + C0262b.a(1, bVar) : 0;
            int i = this.c;
            return i != 0 ? iA + C0262b.a(2, i) : iA;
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
                        this.b = new b();
                    }
                    c0236a.a(this.b);
                } else if (iL != 16) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    int iH = c0236a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                        this.c = iH;
                    }
                }
            }
            return this;
        }
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        a aVar = this.b;
        int i = 0;
        int iA = aVar != null ? C0262b.a(1, aVar) + 0 : 0;
        a[] aVarArr = this.c;
        if (aVarArr != null && aVarArr.length > 0) {
            while (true) {
                a[] aVarArr2 = this.c;
                if (i >= aVarArr2.length) {
                    break;
                }
                a aVar2 = aVarArr2[i];
                if (aVar2 != null) {
                    iA += C0262b.a(2, aVar2);
                }
                i++;
            }
        }
        return iA;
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
                    this.b = new a();
                }
                c0236a.a(this.b);
            } else if (iL != 18) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                int iA = C0389g.a(c0236a, 18);
                a[] aVarArr = this.c;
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
                this.c = aVarArr2;
            }
        }
        return this;
    }
}
