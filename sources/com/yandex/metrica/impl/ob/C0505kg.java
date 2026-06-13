package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0505kg extends AbstractC0339e {
    public a[] b;
    public String[] c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$a */
    public static final class a extends AbstractC0339e {
        private static volatile a[] h;
        public String b;
        public String c;
        public String d;
        public C0123a[] e;
        public long f;
        public int[] g;

        public a() {
            b();
        }

        public static a[] c() {
            if (h == null) {
                synchronized (C0288c.a) {
                    if (h == null) {
                        h = new a[0];
                    }
                }
            }
            return h;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
            c0262b.b(1, this.b);
            c0262b.b(2, this.c);
            c0262b.b(3, this.d);
            C0123a[] c0123aArr = this.e;
            int i = 0;
            if (c0123aArr != null && c0123aArr.length > 0) {
                int i2 = 0;
                while (true) {
                    C0123a[] c0123aArr2 = this.e;
                    if (i2 >= c0123aArr2.length) {
                        break;
                    }
                    C0123a c0123a = c0123aArr2[i2];
                    if (c0123a != null) {
                        c0262b.b(4, c0123a);
                    }
                    i2++;
                }
            }
            c0262b.e(5, this.f);
            int[] iArr = this.g;
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            while (true) {
                int[] iArr2 = this.g;
                if (i >= iArr2.length) {
                    return;
                }
                c0262b.d(6, iArr2[i]);
                i++;
            }
        }

        public a b() {
            this.b = "";
            this.c = "";
            this.d = "";
            this.e = C0123a.c();
            this.f = 0L;
            this.g = C0389g.a;
            this.a = -1;
            return this;
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$a$a, reason: collision with other inner class name */
        public static final class C0123a extends AbstractC0339e {
            private static volatile C0123a[] d;
            public String b;
            public String c;

            public C0123a() {
                b();
            }

            public static C0123a[] c() {
                if (d == null) {
                    synchronized (C0288c.a) {
                        if (d == null) {
                            d = new C0123a[0];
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

            public C0123a b() {
                this.b = "";
                this.c = "";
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
            int i = 0;
            int iA = C0262b.a(3, this.d) + C0262b.a(2, this.c) + C0262b.a(1, this.b) + 0;
            C0123a[] c0123aArr = this.e;
            if (c0123aArr != null && c0123aArr.length > 0) {
                int i2 = 0;
                while (true) {
                    C0123a[] c0123aArr2 = this.e;
                    if (i2 >= c0123aArr2.length) {
                        break;
                    }
                    C0123a c0123a = c0123aArr2[i2];
                    if (c0123a != null) {
                        iA += C0262b.a(4, c0123a);
                    }
                    i2++;
                }
            }
            int iB = C0262b.b(5, this.f) + iA;
            int[] iArr = this.g;
            if (iArr == null || iArr.length <= 0) {
                return iB;
            }
            int iA2 = 0;
            while (true) {
                int[] iArr2 = this.g;
                if (i < iArr2.length) {
                    iA2 += C0262b.a(iArr2[i]);
                    i++;
                } else {
                    return iB + iA2 + (iArr2.length * 1);
                }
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
                } else if (iL == 18) {
                    this.c = c0236a.k();
                } else if (iL == 26) {
                    this.d = c0236a.k();
                } else if (iL == 34) {
                    int iA = C0389g.a(c0236a, 34);
                    C0123a[] c0123aArr = this.e;
                    int length = c0123aArr == null ? 0 : c0123aArr.length;
                    int i = iA + length;
                    C0123a[] c0123aArr2 = new C0123a[i];
                    if (length != 0) {
                        System.arraycopy(c0123aArr, 0, c0123aArr2, 0, length);
                    }
                    while (length < i - 1) {
                        c0123aArr2[length] = new C0123a();
                        c0236a.a(c0123aArr2[length]);
                        c0236a.l();
                        length++;
                    }
                    c0123aArr2[length] = new C0123a();
                    c0236a.a(c0123aArr2[length]);
                    this.e = c0123aArr2;
                } else if (iL == 40) {
                    this.f = c0236a.i();
                } else if (iL == 48) {
                    int iA2 = C0389g.a(c0236a, 48);
                    int[] iArr = new int[iA2];
                    int i2 = 0;
                    for (int i3 = 0; i3 < iA2; i3++) {
                        if (i3 != 0) {
                            c0236a.l();
                        }
                        int iH = c0236a.h();
                        if (iH == 1 || iH == 2) {
                            iArr[i2] = iH;
                            i2++;
                        }
                    }
                    if (i2 != 0) {
                        int[] iArr2 = this.g;
                        int length2 = iArr2 == null ? 0 : iArr2.length;
                        if (length2 == 0 && i2 == iA2) {
                            this.g = iArr;
                        } else {
                            int[] iArr3 = new int[length2 + i2];
                            if (length2 != 0) {
                                System.arraycopy(iArr2, 0, iArr3, 0, length2);
                            }
                            System.arraycopy(iArr, 0, iArr3, length2, i2);
                            this.g = iArr3;
                        }
                    }
                } else if (iL != 50) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    int iC = c0236a.c(c0236a.h());
                    int iB = c0236a.b();
                    int i4 = 0;
                    while (c0236a.a() > 0) {
                        int iH2 = c0236a.h();
                        if (iH2 == 1 || iH2 == 2) {
                            i4++;
                        }
                    }
                    if (i4 != 0) {
                        c0236a.e(iB);
                        int[] iArr4 = this.g;
                        int length3 = iArr4 == null ? 0 : iArr4.length;
                        int[] iArr5 = new int[i4 + length3];
                        if (length3 != 0) {
                            System.arraycopy(iArr4, 0, iArr5, 0, length3);
                        }
                        while (c0236a.a() > 0) {
                            int iH3 = c0236a.h();
                            if (iH3 == 1 || iH3 == 2) {
                                iArr5[length3] = iH3;
                                length3++;
                            }
                        }
                        this.g = iArr5;
                    }
                    c0236a.b(iC);
                }
            }
            return this;
        }
    }

    public C0505kg() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
        a[] aVarArr = this.b;
        int i = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                a[] aVarArr2 = this.b;
                if (i2 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i2];
                if (aVar != null) {
                    c0262b.b(1, aVar);
                }
                i2++;
            }
        }
        String[] strArr = this.c;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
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

    public C0505kg b() {
        this.b = a.c();
        this.c = C0389g.b;
        this.a = -1;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        int iA;
        a[] aVarArr = this.b;
        int i = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int i2 = 0;
            iA = 0;
            while (true) {
                a[] aVarArr2 = this.b;
                if (i2 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i2];
                if (aVar != null) {
                    iA += C0262b.a(1, aVar);
                }
                i2++;
            }
        } else {
            iA = 0;
        }
        String[] strArr = this.c;
        if (strArr == null || strArr.length <= 0) {
            return iA;
        }
        int iA2 = 0;
        int i3 = 0;
        while (true) {
            String[] strArr2 = this.c;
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
            } else if (iL != 18) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                int iA2 = C0389g.a(c0236a, 18);
                String[] strArr = this.c;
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
                this.c = strArr2;
            }
        }
        return this;
    }
}
