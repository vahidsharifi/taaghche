package com.yandex.metrica.impl.ob;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.yandex.metrica.impl.ob.C0262b;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0331dg extends AbstractC0339e {
    public a[] b;

    public C0331dg() {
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

    public C0331dg b() {
        this.b = a.c();
        this.a = -1;
        return this;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dg$b */
    public static final class b extends AbstractC0339e {
        public boolean b;
        public boolean c;

        public b() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            boolean z = this.b;
            if (z) {
                c0262b.b(1, z);
            }
            boolean z2 = this.c;
            if (z2) {
                c0262b.b(2, z2);
            }
        }

        public b b() {
            this.b = false;
            this.c = false;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            boolean z = this.b;
            int iA = z ? 0 + C0262b.a(1, z) : 0;
            boolean z2 = this.c;
            return z2 ? iA + C0262b.a(2, z2) : iA;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public AbstractC0339e a(C0236a c0236a) throws C0314d {
            while (true) {
                int iL = c0236a.l();
                if (iL == 0) {
                    break;
                }
                if (iL == 8) {
                    this.b = c0236a.c();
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

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dg$a */
    public static final class a extends AbstractC0339e {
        private static volatile a[] f;
        public byte[] b;
        public int c;
        public b d;
        public c e;

        public a() {
            b();
        }

        public static a[] c() {
            if (f == null) {
                synchronized (C0288c.a) {
                    if (f == null) {
                        f = new a[0];
                    }
                }
            }
            return f;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            c0262b.b(1, this.b);
            c0262b.d(2, this.c);
            b bVar = this.d;
            if (bVar != null) {
                c0262b.b(3, bVar);
            }
            c cVar = this.e;
            if (cVar != null) {
                c0262b.b(4, cVar);
            }
        }

        public a b() {
            this.b = C0389g.d;
            this.c = 0;
            this.d = null;
            this.e = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            int iA = C0262b.a(2, this.c) + C0262b.a(1, this.b) + 0;
            b bVar = this.d;
            if (bVar != null) {
                iA += C0262b.a(3, bVar);
            }
            c cVar = this.e;
            return cVar != null ? iA + C0262b.a(4, cVar) : iA;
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
                } else if (iL == 16) {
                    int iH = c0236a.h();
                    if (iH == 0 || iH == 1 || iH == 2 || iH == 3) {
                        this.c = iH;
                    }
                } else if (iL == 26) {
                    if (this.d == null) {
                        this.d = new b();
                    }
                    c0236a.a(this.d);
                } else if (iL != 34) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    if (this.e == null) {
                        this.e = new c();
                    }
                    c0236a.a(this.e);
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

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dg$c */
    public static final class c extends AbstractC0339e {
        public byte[] b;
        public double c;
        public double d;
        public boolean e;

        public c() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            if (!Arrays.equals(this.b, C0389g.d)) {
                c0262b.b(1, this.b);
            }
            if (Double.doubleToLongBits(this.c) != Double.doubleToLongBits(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                c0262b.b(2, this.c);
            }
            if (Double.doubleToLongBits(this.d) != Double.doubleToLongBits(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                c0262b.b(3, this.d);
            }
            boolean z = this.e;
            if (z) {
                c0262b.b(4, z);
            }
        }

        public c b() {
            this.b = C0389g.d;
            this.c = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            this.d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            this.e = false;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            int iA = Arrays.equals(this.b, C0389g.d) ? 0 : 0 + C0262b.a(1, this.b);
            if (Double.doubleToLongBits(this.c) != Double.doubleToLongBits(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                iA += C0262b.a(2, this.c);
            }
            if (Double.doubleToLongBits(this.d) != Double.doubleToLongBits(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                iA += C0262b.a(3, this.d);
            }
            boolean z = this.e;
            return z ? iA + C0262b.a(4, z) : iA;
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
                } else if (iL == 17) {
                    this.c = Double.longBitsToDouble(c0236a.g());
                } else if (iL == 25) {
                    this.d = Double.longBitsToDouble(c0236a.g());
                } else if (iL != 32) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    this.e = c0236a.c();
                }
            }
            return this;
        }
    }
}
