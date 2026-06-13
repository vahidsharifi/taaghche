package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0356eg extends AbstractC0339e {
    public b[] b;
    public a c;
    public String[] d;

    public C0356eg() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        b[] bVarArr = this.b;
        int i = 0;
        if (bVarArr != null && bVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                b[] bVarArr2 = this.b;
                if (i2 >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i2];
                if (bVar != null) {
                    c0262b.b(1, bVar);
                }
                i2++;
            }
        }
        a aVar = this.c;
        if (aVar != null) {
            c0262b.b(2, aVar);
        }
        String[] strArr = this.d;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        while (true) {
            String[] strArr2 = this.d;
            if (i >= strArr2.length) {
                return;
            }
            String str = strArr2[i];
            if (str != null) {
                c0262b.b(3, str);
            }
            i++;
        }
    }

    public C0356eg b() {
        this.b = b.c();
        this.c = null;
        this.d = C0389g.b;
        this.a = -1;
        return this;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.eg$a */
    public static final class a extends AbstractC0339e {
        public int b;
        public int c;

        public a() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            c0262b.d(2, this.b);
            c0262b.d(3, this.c);
        }

        public a b() {
            this.b = 0;
            this.c = -1;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            return C0262b.a(3, this.c) + C0262b.a(2, this.b) + 0;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public AbstractC0339e a(C0236a c0236a) throws C0314d {
            while (true) {
                int iL = c0236a.l();
                if (iL == 0) {
                    break;
                }
                if (iL == 16) {
                    int iH = c0236a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3 || iH == 4 || iH == 5) {
                        this.b = iH;
                    }
                } else if (iL != 24) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    int iH2 = c0236a.h();
                    if (iH2 == -1 || iH2 == 0 || iH2 == 1) {
                        this.c = iH2;
                    }
                }
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.eg$b */
    public static final class b extends AbstractC0339e {
        private static volatile b[] d;
        public String b;
        public boolean c;

        public b() {
            b();
        }

        public static b[] c() {
            if (d == null) {
                synchronized (C0288c.a) {
                    if (d == null) {
                        d = new b[0];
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

        public b b() {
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
        int iA;
        b[] bVarArr = this.b;
        int i = 0;
        if (bVarArr != null && bVarArr.length > 0) {
            int i2 = 0;
            iA = 0;
            while (true) {
                b[] bVarArr2 = this.b;
                if (i2 >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i2];
                if (bVar != null) {
                    iA += C0262b.a(1, bVar);
                }
                i2++;
            }
        } else {
            iA = 0;
        }
        a aVar = this.c;
        if (aVar != null) {
            iA += C0262b.a(2, aVar);
        }
        String[] strArr = this.d;
        if (strArr == null || strArr.length <= 0) {
            return iA;
        }
        int iA2 = 0;
        int i3 = 0;
        while (true) {
            String[] strArr2 = this.d;
            if (i >= strArr2.length) {
                return iA + iA2 + (i3 * 1);
            }
            String str = strArr2[i];
            if (str != null) {
                i3++;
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
                int iA = C0389g.a(c0236a, 10);
                b[] bVarArr = this.b;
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
                this.b = bVarArr2;
            } else if (iL == 18) {
                if (this.c == null) {
                    this.c = new a();
                }
                c0236a.a(this.c);
            } else if (iL != 26) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                int iA2 = C0389g.a(c0236a, 26);
                String[] strArr = this.d;
                int length2 = strArr == null ? 0 : strArr.length;
                int i2 = iA2 + length2;
                String[] strArr2 = new String[i2];
                if (length2 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    strArr2[length2] = c0236a.k();
                    c0236a.l();
                    length2++;
                }
                strArr2[length2] = c0236a.k();
                this.d = strArr2;
            }
        }
        return this;
    }
}
