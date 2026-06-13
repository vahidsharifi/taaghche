package com.yandex.metrica.impl.ob;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.yandex.metrica.impl.ob.C0262b;

/* JADX INFO: loaded from: classes2.dex */
public final class Xf extends AbstractC0339e {
    public b[] b;
    public a[] c;

    public Xf() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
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
        a[] aVarArr = this.c;
        if (aVarArr == null || aVarArr.length <= 0) {
            return;
        }
        while (true) {
            a[] aVarArr2 = this.c;
            if (i >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i];
            if (aVar != null) {
                c0262b.b(2, aVar);
            }
            i++;
        }
    }

    public Xf b() {
        this.b = b.c();
        this.c = a.c();
        this.a = -1;
        return this;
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
        a[] aVarArr = this.c;
        if (aVarArr != null && aVarArr.length > 0) {
            while (true) {
                a[] aVarArr2 = this.c;
                if (i >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i];
                if (aVar != null) {
                    iA += C0262b.a(2, aVar);
                }
                i++;
            }
        }
        return iA;
    }

    public static final class a extends AbstractC0339e {
        private static volatile a[] i;
        public long b;
        public long c;
        public Wf[] d;
        public Zf[] e;
        public long f;
        public int g;
        public int h;

        public a() {
            b();
        }

        public static a[] c() {
            if (i == null) {
                synchronized (C0288c.a) {
                    if (i == null) {
                        i = new a[0];
                    }
                }
            }
            return i;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            c0262b.e(1, this.b);
            c0262b.e(2, this.c);
            Wf[] wfArr = this.d;
            int i2 = 0;
            if (wfArr != null && wfArr.length > 0) {
                int i3 = 0;
                while (true) {
                    Wf[] wfArr2 = this.d;
                    if (i3 >= wfArr2.length) {
                        break;
                    }
                    Wf wf = wfArr2[i3];
                    if (wf != null) {
                        c0262b.b(3, wf);
                    }
                    i3++;
                }
            }
            Zf[] zfArr = this.e;
            if (zfArr != null && zfArr.length > 0) {
                while (true) {
                    Zf[] zfArr2 = this.e;
                    if (i2 >= zfArr2.length) {
                        break;
                    }
                    Zf zf = zfArr2[i2];
                    if (zf != null) {
                        c0262b.b(4, zf);
                    }
                    i2++;
                }
            }
            long j = this.f;
            if (j != 0) {
                c0262b.e(5, j);
            }
            int i4 = this.g;
            if (i4 != 0) {
                c0262b.d(6, i4);
            }
            int i5 = this.h;
            if (i5 != 0) {
                c0262b.d(7, i5);
            }
        }

        public a b() {
            this.b = 0L;
            this.c = 0L;
            this.d = Wf.c();
            this.e = Zf.c();
            this.f = 0L;
            this.g = 0;
            this.h = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            int i2 = 0;
            int iB = C0262b.b(2, this.c) + C0262b.b(1, this.b) + 0;
            Wf[] wfArr = this.d;
            if (wfArr != null && wfArr.length > 0) {
                int i3 = 0;
                while (true) {
                    Wf[] wfArr2 = this.d;
                    if (i3 >= wfArr2.length) {
                        break;
                    }
                    Wf wf = wfArr2[i3];
                    if (wf != null) {
                        iB += C0262b.a(3, wf);
                    }
                    i3++;
                }
            }
            Zf[] zfArr = this.e;
            if (zfArr != null && zfArr.length > 0) {
                while (true) {
                    Zf[] zfArr2 = this.e;
                    if (i2 >= zfArr2.length) {
                        break;
                    }
                    Zf zf = zfArr2[i2];
                    if (zf != null) {
                        iB += C0262b.a(4, zf);
                    }
                    i2++;
                }
            }
            long j = this.f;
            if (j != 0) {
                iB += C0262b.b(5, j);
            }
            int i4 = this.g;
            if (i4 != 0) {
                iB += C0262b.a(6, i4);
            }
            int i5 = this.h;
            return i5 != 0 ? iB + C0262b.a(7, i5) : iB;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public AbstractC0339e a(C0236a c0236a) throws C0314d {
            while (true) {
                int iL = c0236a.l();
                if (iL == 0) {
                    break;
                }
                if (iL == 8) {
                    this.b = c0236a.i();
                } else if (iL == 16) {
                    this.c = c0236a.i();
                } else if (iL == 26) {
                    int iA = C0389g.a(c0236a, 26);
                    Wf[] wfArr = this.d;
                    int length = wfArr == null ? 0 : wfArr.length;
                    int i2 = iA + length;
                    Wf[] wfArr2 = new Wf[i2];
                    if (length != 0) {
                        System.arraycopy(wfArr, 0, wfArr2, 0, length);
                    }
                    while (length < i2 - 1) {
                        wfArr2[length] = new Wf();
                        c0236a.a(wfArr2[length]);
                        c0236a.l();
                        length++;
                    }
                    wfArr2[length] = new Wf();
                    c0236a.a(wfArr2[length]);
                    this.d = wfArr2;
                } else if (iL == 34) {
                    int iA2 = C0389g.a(c0236a, 34);
                    Zf[] zfArr = this.e;
                    int length2 = zfArr == null ? 0 : zfArr.length;
                    int i3 = iA2 + length2;
                    Zf[] zfArr2 = new Zf[i3];
                    if (length2 != 0) {
                        System.arraycopy(zfArr, 0, zfArr2, 0, length2);
                    }
                    while (length2 < i3 - 1) {
                        zfArr2[length2] = new Zf();
                        c0236a.a(zfArr2[length2]);
                        c0236a.l();
                        length2++;
                    }
                    zfArr2[length2] = new Zf();
                    c0236a.a(zfArr2[length2]);
                    this.e = zfArr2;
                } else if (iL == 40) {
                    this.f = c0236a.i();
                } else if (iL == 48) {
                    int iH = c0236a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3 || iH == 4) {
                        this.g = iH;
                    }
                } else if (iL != 56) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    int iH2 = c0236a.h();
                    if (iH2 == 0 || iH2 == 1 || iH2 == 2 || iH2 == 3) {
                        this.h = iH2;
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
            } else if (iL != 18) {
                if (!c0236a.f(iL)) {
                    break;
                }
            } else {
                int iA2 = C0389g.a(c0236a, 18);
                a[] aVarArr = this.c;
                int length2 = aVarArr == null ? 0 : aVarArr.length;
                int i2 = iA2 + length2;
                a[] aVarArr2 = new a[i2];
                if (length2 != 0) {
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    aVarArr2[length2] = new a();
                    c0236a.a(aVarArr2[length2]);
                    c0236a.l();
                    length2++;
                }
                aVarArr2[length2] = new a();
                c0236a.a(aVarArr2[length2]);
                this.c = aVarArr2;
            }
        }
        return this;
    }

    public static final class b extends AbstractC0339e {
        private static volatile b[] o;
        public long b;
        public long c;
        public long d;
        public double e;
        public double f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public long m;
        public int n;

        public b() {
            b();
        }

        public static b[] c() {
            if (o == null) {
                synchronized (C0288c.a) {
                    if (o == null) {
                        o = new b[0];
                    }
                }
            }
            return o;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            c0262b.e(1, this.b);
            c0262b.e(2, this.c);
            long j = this.d;
            if (j != 0) {
                c0262b.e(3, j);
            }
            c0262b.b(4, this.e);
            c0262b.b(5, this.f);
            int i = this.g;
            if (i != 0) {
                c0262b.f(6, i);
            }
            int i2 = this.h;
            if (i2 != 0) {
                c0262b.f(7, i2);
            }
            int i3 = this.i;
            if (i3 != 0) {
                c0262b.f(8, i3);
            }
            int i4 = this.j;
            if (i4 != 0) {
                c0262b.d(9, i4);
            }
            int i5 = this.k;
            if (i5 != 0) {
                c0262b.d(10, i5);
            }
            int i6 = this.l;
            if (i6 != 0) {
                c0262b.d(11, i6);
            }
            long j2 = this.m;
            if (j2 != 0) {
                c0262b.e(12, j2);
            }
            int i7 = this.n;
            if (i7 != 0) {
                c0262b.d(13, i7);
            }
        }

        public b b() {
            this.b = 0L;
            this.c = 0L;
            this.d = 0L;
            this.e = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            this.f = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.l = 0;
            this.m = 0L;
            this.n = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            int iB = C0262b.b(2, this.c) + C0262b.b(1, this.b) + 0;
            long j = this.d;
            if (j != 0) {
                iB += C0262b.b(3, j);
            }
            int iA = C0262b.a(5, this.f) + C0262b.a(4, this.e) + iB;
            int i = this.g;
            if (i != 0) {
                iA += C0262b.c(6, i);
            }
            int i2 = this.h;
            if (i2 != 0) {
                iA += C0262b.c(7, i2);
            }
            int i3 = this.i;
            if (i3 != 0) {
                iA += C0262b.c(8, i3);
            }
            int i4 = this.j;
            if (i4 != 0) {
                iA += C0262b.a(9, i4);
            }
            int i5 = this.k;
            if (i5 != 0) {
                iA += C0262b.a(10, i5);
            }
            int i6 = this.l;
            if (i6 != 0) {
                iA += C0262b.a(11, i6);
            }
            long j2 = this.m;
            if (j2 != 0) {
                iA += C0262b.b(12, j2);
            }
            int i7 = this.n;
            return i7 != 0 ? iA + C0262b.a(13, i7) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public AbstractC0339e a(C0236a c0236a) throws C0314d {
            while (true) {
                int iL = c0236a.l();
                switch (iL) {
                    case 0:
                        break;
                    case 8:
                        this.b = c0236a.i();
                        break;
                    case 16:
                        this.c = c0236a.i();
                        break;
                    case 24:
                        this.d = c0236a.i();
                        break;
                    case 33:
                        this.e = Double.longBitsToDouble(c0236a.g());
                        break;
                    case 41:
                        this.f = Double.longBitsToDouble(c0236a.g());
                        break;
                    case 48:
                        this.g = c0236a.h();
                        break;
                    case 56:
                        this.h = c0236a.h();
                        break;
                    case 64:
                        this.i = c0236a.h();
                        break;
                    case 72:
                        this.j = c0236a.h();
                        break;
                    case 80:
                        int iH = c0236a.h();
                        if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                            this.k = iH;
                        }
                        break;
                    case 88:
                        int iH2 = c0236a.h();
                        if (iH2 == 0 || iH2 == 1 || iH2 == 2 || iH2 == 3) {
                            this.l = iH2;
                        }
                        break;
                    case 96:
                        this.m = c0236a.i();
                        break;
                    case 104:
                        int iH3 = c0236a.h();
                        if (iH3 == 0 || iH3 == 1 || iH3 == 2 || iH3 == 3 || iH3 == 4) {
                            this.n = iH3;
                        }
                        break;
                    default:
                        if (!c0236a.f(iL)) {
                        }
                        break;
                }
            }
            return this;
        }
    }
}
