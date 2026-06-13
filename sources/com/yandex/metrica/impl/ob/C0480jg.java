package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0480jg extends AbstractC0339e {
    public a b;
    public b[] c;

    public C0480jg() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
        a aVar = this.b;
        if (aVar != null) {
            c0262b.b(1, aVar);
        }
        b[] bVarArr = this.c;
        if (bVarArr == null || bVarArr.length <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            b[] bVarArr2 = this.c;
            if (i >= bVarArr2.length) {
                return;
            }
            b bVar = bVarArr2[i];
            if (bVar != null) {
                c0262b.b(2, bVar);
            }
            i++;
        }
    }

    public C0480jg b() {
        this.b = null;
        this.c = b.c();
        this.a = -1;
        return this;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jg$b */
    public static final class b extends AbstractC0339e {
        private static volatile b[] e;
        public String b;
        public String c;
        public int d;

        public b() {
            b();
        }

        public static b[] c() {
            if (e == null) {
                synchronized (C0288c.a) {
                    if (e == null) {
                        e = new b[0];
                    }
                }
            }
            return e;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
            if (!this.b.equals("")) {
                c0262b.b(1, this.b);
            }
            if (!this.c.equals("")) {
                c0262b.b(2, this.c);
            }
            c0262b.d(3, this.d);
        }

        public b b() {
            this.b = "";
            this.c = "";
            this.d = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            int iA = this.b.equals("") ? 0 : 0 + C0262b.a(1, this.b);
            if (!this.c.equals("")) {
                iA += C0262b.a(2, this.c);
            }
            return C0262b.a(3, this.d) + iA;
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
                } else if (iL == 18) {
                    this.c = c0236a.k();
                } else if (iL != 24) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    int iH = c0236a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                        this.d = iH;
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
        b[] bVarArr = this.c;
        if (bVarArr != null && bVarArr.length > 0) {
            while (true) {
                b[] bVarArr2 = this.c;
                if (i >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i];
                if (bVar != null) {
                    iA += C0262b.a(2, bVar);
                }
                i++;
            }
        }
        return iA;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jg$a */
    public static final class a extends AbstractC0339e {
        public String b;
        public String c;
        public boolean d;
        public boolean e;
        public int f;

        public a() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
            if (!this.b.equals("")) {
                c0262b.b(1, this.b);
            }
            if (!this.c.equals("")) {
                c0262b.b(2, this.c);
            }
            boolean z = this.d;
            if (z) {
                c0262b.b(3, z);
            }
            boolean z2 = this.e;
            if (z2) {
                c0262b.b(4, z2);
            }
            c0262b.d(5, this.f);
        }

        public a b() {
            this.b = "";
            this.c = "";
            this.d = false;
            this.e = false;
            this.f = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            int iA = this.b.equals("") ? 0 : 0 + C0262b.a(1, this.b);
            if (!this.c.equals("")) {
                iA += C0262b.a(2, this.c);
            }
            boolean z = this.d;
            if (z) {
                iA += C0262b.a(3, z);
            }
            boolean z2 = this.e;
            if (z2) {
                iA += C0262b.a(4, z2);
            }
            return C0262b.a(5, this.f) + iA;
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
                } else if (iL == 18) {
                    this.c = c0236a.k();
                } else if (iL == 24) {
                    this.d = c0236a.c();
                } else if (iL == 32) {
                    this.e = c0236a.c();
                } else if (iL != 40) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    int iH = c0236a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                        this.f = iH;
                    }
                }
            }
            return this;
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
                b[] bVarArr = this.c;
                int length = bVarArr == null ? 0 : bVarArr.length;
                int i = iA + length;
                b[] bVarArr2 = new b[i];
                if (length != 0) {
                    System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                }
                while (length < i - 1) {
                    bVarArr2[length] = new b();
                    c0236a.a(bVarArr2[length]);
                    c0236a.l();
                    length++;
                }
                bVarArr2[length] = new b();
                c0236a.a(bVarArr2[length]);
                this.c = bVarArr2;
            }
        }
        return this;
    }
}
