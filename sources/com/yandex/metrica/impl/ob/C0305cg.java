package com.yandex.metrica.impl.ob;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.yandex.metrica.impl.ob.C0262b;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0305cg extends AbstractC0339e {
    public int b;
    public double c;
    public byte[] d;
    public byte[] e;
    public byte[] f;
    public a g;
    public long h;
    public boolean i;
    public int j;
    public int k;
    public c l;
    public b m;

    public C0305cg() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
        int i = this.b;
        if (i != 1) {
            c0262b.f(1, i);
        }
        if (Double.doubleToLongBits(this.c) != Double.doubleToLongBits(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            c0262b.b(2, this.c);
        }
        c0262b.b(3, this.d);
        byte[] bArr = this.e;
        byte[] bArr2 = C0389g.d;
        if (!Arrays.equals(bArr, bArr2)) {
            c0262b.b(4, this.e);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            c0262b.b(5, this.f);
        }
        a aVar = this.g;
        if (aVar != null) {
            c0262b.b(6, aVar);
        }
        long j = this.h;
        if (j != 0) {
            c0262b.c(7, j);
        }
        boolean z = this.i;
        if (z) {
            c0262b.b(8, z);
        }
        int i2 = this.j;
        if (i2 != 0) {
            c0262b.d(9, i2);
        }
        int i3 = this.k;
        if (i3 != 1) {
            c0262b.d(10, i3);
        }
        c cVar = this.l;
        if (cVar != null) {
            c0262b.b(11, cVar);
        }
        b bVar = this.m;
        if (bVar != null) {
            c0262b.b(12, bVar);
        }
    }

    public C0305cg b() {
        this.b = 1;
        this.c = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        byte[] bArr = C0389g.d;
        this.d = bArr;
        this.e = bArr;
        this.f = bArr;
        this.g = null;
        this.h = 0L;
        this.i = false;
        this.j = 0;
        this.k = 1;
        this.l = null;
        this.m = null;
        this.a = -1;
        return this;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cg$b */
    public static final class b extends AbstractC0339e {
        public boolean b;
        public C0122b c;
        public a d;

        public b() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            boolean z = this.b;
            if (z) {
                c0262b.b(1, z);
            }
            C0122b c0122b = this.c;
            if (c0122b != null) {
                c0262b.b(2, c0122b);
            }
            a aVar = this.d;
            if (aVar != null) {
                c0262b.b(3, aVar);
            }
        }

        public b b() {
            this.b = false;
            this.c = null;
            this.d = null;
            this.a = -1;
            return this;
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cg$b$b, reason: collision with other inner class name */
        public static final class C0122b extends AbstractC0339e {
            public int b;
            public int c;

            public C0122b() {
                b();
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC0339e
            public void a(C0262b c0262b) throws C0262b.a {
                int i = this.b;
                if (i != 0) {
                    c0262b.f(1, i);
                }
                int i2 = this.c;
                if (i2 != 0) {
                    c0262b.d(2, i2);
                }
            }

            public C0122b b() {
                this.b = 0;
                this.c = 0;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC0339e
            public int a() {
                int i = this.b;
                int iC = i != 0 ? 0 + C0262b.c(1, i) : 0;
                int i2 = this.c;
                return i2 != 0 ? iC + C0262b.a(2, i2) : iC;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC0339e
            public AbstractC0339e a(C0236a c0236a) throws C0314d {
                while (true) {
                    int iL = c0236a.l();
                    if (iL == 0) {
                        break;
                    }
                    if (iL == 8) {
                        this.b = c0236a.h();
                    } else if (iL != 16) {
                        if (!c0236a.f(iL)) {
                            break;
                        }
                    } else {
                        int iH = c0236a.h();
                        if (iH == 0 || iH == 1 || iH == 2 || iH == 3 || iH == 4) {
                            this.c = iH;
                        }
                    }
                }
                return this;
            }
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            boolean z = this.b;
            int iA = z ? 0 + C0262b.a(1, z) : 0;
            C0122b c0122b = this.c;
            if (c0122b != null) {
                iA += C0262b.a(2, c0122b);
            }
            a aVar = this.d;
            return aVar != null ? iA + C0262b.a(3, aVar) : iA;
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cg$b$a */
        public static final class a extends AbstractC0339e {
            public long b;
            public C0122b c;
            public int d;
            public byte[] e;

            public a() {
                b();
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC0339e
            public void a(C0262b c0262b) throws C0262b.a {
                long j = this.b;
                if (j != 0) {
                    c0262b.c(1, j);
                }
                C0122b c0122b = this.c;
                if (c0122b != null) {
                    c0262b.b(2, c0122b);
                }
                int i = this.d;
                if (i != 0) {
                    c0262b.f(3, i);
                }
                if (Arrays.equals(this.e, C0389g.d)) {
                    return;
                }
                c0262b.b(4, this.e);
            }

            public a b() {
                this.b = 0L;
                this.c = null;
                this.d = 0;
                this.e = C0389g.d;
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC0339e
            public int a() {
                long j = this.b;
                int iA = j != 0 ? 0 + C0262b.a(1, j) : 0;
                C0122b c0122b = this.c;
                if (c0122b != null) {
                    iA += C0262b.a(2, c0122b);
                }
                int i = this.d;
                if (i != 0) {
                    iA += C0262b.c(3, i);
                }
                return !Arrays.equals(this.e, C0389g.d) ? iA + C0262b.a(4, this.e) : iA;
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
                    } else if (iL == 18) {
                        if (this.c == null) {
                            this.c = new C0122b();
                        }
                        c0236a.a(this.c);
                    } else if (iL == 24) {
                        this.d = c0236a.h();
                    } else if (iL != 34) {
                        if (!c0236a.f(iL)) {
                            break;
                        }
                    } else {
                        this.e = c0236a.d();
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
                if (iL == 8) {
                    this.b = c0236a.c();
                } else if (iL == 18) {
                    if (this.c == null) {
                        this.c = new C0122b();
                    }
                    c0236a.a(this.c);
                } else if (iL != 26) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    if (this.d == null) {
                        this.d = new a();
                    }
                    c0236a.a(this.d);
                }
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cg$a */
    public static final class a extends AbstractC0339e {
        public byte[] b;
        public byte[] c;

        public a() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            if (!Arrays.equals(bArr, bArr2)) {
                c0262b.b(1, this.b);
            }
            if (Arrays.equals(this.c, bArr2)) {
                return;
            }
            c0262b.b(2, this.c);
        }

        public a b() {
            byte[] bArr = C0389g.d;
            this.b = bArr;
            this.c = bArr;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            int iA = Arrays.equals(bArr, bArr2) ? 0 : 0 + C0262b.a(1, this.b);
            return !Arrays.equals(this.c, bArr2) ? iA + C0262b.a(2, this.c) : iA;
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
                } else if (iL != 18) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    this.c = c0236a.d();
                }
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cg$c */
    public static final class c extends AbstractC0339e {
        public byte[] b;
        public long c;
        public int d;
        public byte[] e;
        public long f;

        public c() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            if (!Arrays.equals(bArr, bArr2)) {
                c0262b.b(1, this.b);
            }
            long j = this.c;
            if (j != 0) {
                c0262b.e(2, j);
            }
            int i = this.d;
            if (i != 0) {
                c0262b.d(3, i);
            }
            if (!Arrays.equals(this.e, bArr2)) {
                c0262b.b(4, this.e);
            }
            long j2 = this.f;
            if (j2 != 0) {
                c0262b.e(5, j2);
            }
        }

        public c b() {
            byte[] bArr = C0389g.d;
            this.b = bArr;
            this.c = 0L;
            this.d = 0;
            this.e = bArr;
            this.f = 0L;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            int iA = Arrays.equals(bArr, bArr2) ? 0 : 0 + C0262b.a(1, this.b);
            long j = this.c;
            if (j != 0) {
                iA += C0262b.b(2, j);
            }
            int i = this.d;
            if (i != 0) {
                iA += C0262b.a(3, i);
            }
            if (!Arrays.equals(this.e, bArr2)) {
                iA += C0262b.a(4, this.e);
            }
            long j2 = this.f;
            return j2 != 0 ? iA + C0262b.b(5, j2) : iA;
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
                    this.c = c0236a.i();
                } else if (iL == 24) {
                    int iH = c0236a.h();
                    if (iH == 0 || iH == 1 || iH == 2) {
                        this.d = iH;
                    }
                } else if (iL == 34) {
                    this.e = c0236a.d();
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
        int i = this.b;
        int iC = i != 1 ? 0 + C0262b.c(1, i) : 0;
        if (Double.doubleToLongBits(this.c) != Double.doubleToLongBits(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            iC += C0262b.a(2, this.c);
        }
        int iA = C0262b.a(3, this.d) + iC;
        byte[] bArr = this.e;
        byte[] bArr2 = C0389g.d;
        if (!Arrays.equals(bArr, bArr2)) {
            iA += C0262b.a(4, this.e);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            iA += C0262b.a(5, this.f);
        }
        a aVar = this.g;
        if (aVar != null) {
            iA += C0262b.a(6, aVar);
        }
        long j = this.h;
        if (j != 0) {
            iA += C0262b.a(7, j);
        }
        boolean z = this.i;
        if (z) {
            iA += C0262b.a(8, z);
        }
        int i2 = this.j;
        if (i2 != 0) {
            iA += C0262b.a(9, i2);
        }
        int i3 = this.k;
        if (i3 != 1) {
            iA += C0262b.a(10, i3);
        }
        c cVar = this.l;
        if (cVar != null) {
            iA += C0262b.a(11, cVar);
        }
        b bVar = this.m;
        return bVar != null ? iA + C0262b.a(12, bVar) : iA;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public AbstractC0339e a(C0236a c0236a) throws C0314d {
        while (true) {
            int iL = c0236a.l();
            switch (iL) {
                case 0:
                    break;
                case 8:
                    this.b = c0236a.h();
                    break;
                case 17:
                    this.c = Double.longBitsToDouble(c0236a.g());
                    break;
                case 26:
                    this.d = c0236a.d();
                    break;
                case 34:
                    this.e = c0236a.d();
                    break;
                case 42:
                    this.f = c0236a.d();
                    break;
                case 50:
                    if (this.g == null) {
                        this.g = new a();
                    }
                    c0236a.a(this.g);
                    break;
                case 56:
                    this.h = c0236a.i();
                    break;
                case 64:
                    this.i = c0236a.c();
                    break;
                case 72:
                    int iH = c0236a.h();
                    if (iH == 0 || iH == 1 || iH == 2) {
                        this.j = iH;
                    }
                    break;
                case 80:
                    int iH2 = c0236a.h();
                    if (iH2 == 1 || iH2 == 2) {
                        this.k = iH2;
                    }
                    break;
                case 90:
                    if (this.l == null) {
                        this.l = new c();
                    }
                    c0236a.a(this.l);
                    break;
                case 98:
                    if (this.m == null) {
                        this.m = new b();
                    }
                    c0236a.a(this.m);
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
