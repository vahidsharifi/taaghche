package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class Uf extends AbstractC0339e {
    public int b;
    public q c;
    public o d;
    public p e;
    public b f;
    public h g;

    public Uf() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
        int i2 = this.b;
        if (i2 != 0) {
            c0262b.d(1, i2);
        }
        q qVar = this.c;
        if (qVar != null) {
            c0262b.b(2, qVar);
        }
        o oVar = this.d;
        if (oVar != null) {
            c0262b.b(3, oVar);
        }
        p pVar = this.e;
        if (pVar != null) {
            c0262b.b(4, pVar);
        }
        b bVar = this.f;
        if (bVar != null) {
            c0262b.b(5, bVar);
        }
        h hVar = this.g;
        if (hVar != null) {
            c0262b.b(6, hVar);
        }
    }

    public Uf b() {
        this.b = 0;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.a = -1;
        return this;
    }

    public static final class b extends AbstractC0339e {
        public c b;

        public b() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            c cVar = this.b;
            if (cVar != null) {
                c0262b.b(1, cVar);
            }
        }

        public b b() {
            this.b = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            c cVar = this.b;
            if (cVar != null) {
                return 0 + C0262b.a(1, cVar);
            }
            return 0;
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
                    if (this.b == null) {
                        this.b = new c();
                    }
                    c0236a.a(this.b);
                }
            }
            return this;
        }
    }

    public static final class h extends AbstractC0339e {
        public f b;

        public h() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            f fVar = this.b;
            if (fVar != null) {
                c0262b.b(1, fVar);
            }
        }

        public h b() {
            this.b = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            f fVar = this.b;
            if (fVar != null) {
                return 0 + C0262b.a(1, fVar);
            }
            return 0;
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
                    if (this.b == null) {
                        this.b = new f();
                    }
                    c0236a.a(this.b);
                }
            }
            return this;
        }
    }

    public static final class l extends AbstractC0339e {
        private static volatile l[] c;
        public byte[] b;

        public l() {
            b();
        }

        public static l[] c() {
            if (c == null) {
                synchronized (C0288c.a) {
                    if (c == null) {
                        c = new l[0];
                    }
                }
            }
            return c;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            if (Arrays.equals(this.b, C0389g.d)) {
                return;
            }
            c0262b.b(1, this.b);
        }

        public l b() {
            this.b = C0389g.d;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            if (Arrays.equals(this.b, C0389g.d)) {
                return 0;
            }
            return 0 + C0262b.a(1, this.b);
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
                    this.b = c0236a.d();
                }
            }
            return this;
        }
    }

    public static final class q extends AbstractC0339e {
        public n b;

        public q() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            n nVar = this.b;
            if (nVar != null) {
                c0262b.b(1, nVar);
            }
        }

        public q b() {
            this.b = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            n nVar = this.b;
            if (nVar != null) {
                return 0 + C0262b.a(1, nVar);
            }
            return 0;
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
                    if (this.b == null) {
                        this.b = new n();
                    }
                    c0236a.a(this.b);
                }
            }
            return this;
        }
    }

    public static final class i extends AbstractC0339e {
        public a[] b;
        public int c;

        public i() {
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
            int i2 = this.c;
            if (i2 != 0) {
                c0262b.f(2, i2);
            }
        }

        public i b() {
            this.b = a.c();
            this.c = 0;
            this.a = -1;
            return this;
        }

        public static final class a extends AbstractC0339e {
            private static volatile a[] d;
            public byte[] b;
            public byte[] c;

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
            int i2 = this.c;
            return i2 != 0 ? i + C0262b.c(2, i2) : i;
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
                    this.c = c0236a.h();
                }
            }
            return this;
        }
    }

    public static final class a extends AbstractC0339e {
        private static volatile a[] d;
        public byte[] b;
        public e c;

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
            if (!Arrays.equals(this.b, C0389g.d)) {
                c0262b.b(1, this.b);
            }
            e eVar = this.c;
            if (eVar != null) {
                c0262b.b(2, eVar);
            }
        }

        public a b() {
            this.b = C0389g.d;
            this.c = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            int iA = Arrays.equals(this.b, C0389g.d) ? 0 : 0 + C0262b.a(1, this.b);
            e eVar = this.c;
            return eVar != null ? iA + C0262b.a(2, eVar) : iA;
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
                    if (this.c == null) {
                        this.c = new e();
                    }
                    c0236a.a(this.c);
                }
            }
            return this;
        }
    }

    public static final class d extends AbstractC0339e {
        public byte[][] b;

        public d() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            byte[][] bArr = this.b;
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            int i = 0;
            while (true) {
                byte[][] bArr2 = this.b;
                if (i >= bArr2.length) {
                    return;
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    c0262b.b(1, bArr3);
                }
                i++;
            }
        }

        public d b() {
            this.b = C0389g.c;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            byte[][] bArr = this.b;
            if (bArr == null || bArr.length <= 0) {
                return 0;
            }
            int i = 0;
            int iB = 0;
            int i2 = 0;
            while (true) {
                byte[][] bArr2 = this.b;
                if (i >= bArr2.length) {
                    return 0 + iB + (i2 * 1);
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    i2++;
                    iB += C0262b.b(bArr3.length) + bArr3.length;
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
                    byte[][] bArr = this.b;
                    int length = bArr == null ? 0 : bArr.length;
                    int i = iA + length;
                    byte[][] bArr2 = new byte[i][];
                    if (length != 0) {
                        System.arraycopy(bArr, 0, bArr2, 0, length);
                    }
                    while (length < i - 1) {
                        bArr2[length] = c0236a.d();
                        c0236a.l();
                        length++;
                    }
                    bArr2[length] = c0236a.d();
                    this.b = bArr2;
                }
            }
            return this;
        }
    }

    public static final class e extends AbstractC0339e {
        public long b;
        public int c;

        public e() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            long j = this.b;
            if (j != 0) {
                c0262b.c(1, j);
            }
            int i = this.c;
            if (i != 0) {
                c0262b.d(2, i);
            }
        }

        public e b() {
            this.b = 0L;
            this.c = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            long j = this.b;
            int iA = j != 0 ? 0 + C0262b.a(1, j) : 0;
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
                if (iL == 8) {
                    this.b = c0236a.i();
                } else if (iL != 16) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    this.c = c0236a.h();
                }
            }
            return this;
        }
    }

    public static final class g extends AbstractC0339e {
        private static volatile g[] d;
        public int b;
        public c c;

        public g() {
            b();
        }

        public static g[] c() {
            if (d == null) {
                synchronized (C0288c.a) {
                    if (d == null) {
                        d = new g[0];
                    }
                }
            }
            return d;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            int i = this.b;
            if (i != 0) {
                c0262b.f(1, i);
            }
            c cVar = this.c;
            if (cVar != null) {
                c0262b.b(2, cVar);
            }
        }

        public g b() {
            this.b = 0;
            this.c = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            int i = this.b;
            int iC = i != 0 ? 0 + C0262b.c(1, i) : 0;
            c cVar = this.c;
            return cVar != null ? iC + C0262b.a(2, cVar) : iC;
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
                } else if (iL != 18) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    if (this.c == null) {
                        this.c = new c();
                    }
                    c0236a.a(this.c);
                }
            }
            return this;
        }
    }

    public static final class o extends AbstractC0339e {
        public k b;
        public n c;

        public o() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            k kVar = this.b;
            if (kVar != null) {
                c0262b.b(1, kVar);
            }
            n nVar = this.c;
            if (nVar != null) {
                c0262b.b(2, nVar);
            }
        }

        public o b() {
            this.b = null;
            this.c = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            k kVar = this.b;
            int iA = kVar != null ? 0 + C0262b.a(1, kVar) : 0;
            n nVar = this.c;
            return nVar != null ? iA + C0262b.a(2, nVar) : iA;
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
                        this.b = new k();
                    }
                    c0236a.a(this.b);
                } else if (iL != 18) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    if (this.c == null) {
                        this.c = new n();
                    }
                    c0236a.a(this.c);
                }
            }
            return this;
        }
    }

    public static final class p extends AbstractC0339e {
        public k b;
        public m c;

        public p() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            k kVar = this.b;
            if (kVar != null) {
                c0262b.b(1, kVar);
            }
            m mVar = this.c;
            if (mVar != null) {
                c0262b.b(2, mVar);
            }
        }

        public p b() {
            this.b = null;
            this.c = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            k kVar = this.b;
            int iA = kVar != null ? 0 + C0262b.a(1, kVar) : 0;
            m mVar = this.c;
            return mVar != null ? iA + C0262b.a(2, mVar) : iA;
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
                        this.b = new k();
                    }
                    c0236a.a(this.b);
                } else if (iL != 18) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    if (this.c == null) {
                        this.c = new m();
                    }
                    c0236a.a(this.c);
                }
            }
            return this;
        }
    }

    public static final class j extends AbstractC0339e {
        public a b;
        public a[] c;

        public j() {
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

        public j b() {
            this.b = null;
            this.c = a.c();
            this.a = -1;
            return this;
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

    public static final class m extends AbstractC0339e {
        public byte[] b;
        public byte[] c;
        public n d;

        public m() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            if (!Arrays.equals(bArr, bArr2)) {
                c0262b.b(1, this.b);
            }
            if (!Arrays.equals(this.c, bArr2)) {
                c0262b.b(2, this.c);
            }
            n nVar = this.d;
            if (nVar != null) {
                c0262b.b(3, nVar);
            }
        }

        public m b() {
            byte[] bArr = C0389g.d;
            this.b = bArr;
            this.c = bArr;
            this.d = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            int iA = Arrays.equals(bArr, bArr2) ? 0 : 0 + C0262b.a(1, this.b);
            if (!Arrays.equals(this.c, bArr2)) {
                iA += C0262b.a(2, this.c);
            }
            n nVar = this.d;
            return nVar != null ? iA + C0262b.a(3, nVar) : iA;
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
                } else if (iL == 18) {
                    this.c = c0236a.d();
                } else if (iL != 26) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    if (this.d == null) {
                        this.d = new n();
                    }
                    c0236a.a(this.d);
                }
            }
            return this;
        }
    }

    public static final class c extends AbstractC0339e {
        public k b;
        public m c;
        public e d;
        public j e;

        public c() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            k kVar = this.b;
            if (kVar != null) {
                c0262b.b(1, kVar);
            }
            m mVar = this.c;
            if (mVar != null) {
                c0262b.b(2, mVar);
            }
            e eVar = this.d;
            if (eVar != null) {
                c0262b.b(3, eVar);
            }
            j jVar = this.e;
            if (jVar != null) {
                c0262b.b(4, jVar);
            }
        }

        public c b() {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            k kVar = this.b;
            int iA = kVar != null ? 0 + C0262b.a(1, kVar) : 0;
            m mVar = this.c;
            if (mVar != null) {
                iA += C0262b.a(2, mVar);
            }
            e eVar = this.d;
            if (eVar != null) {
                iA += C0262b.a(3, eVar);
            }
            j jVar = this.e;
            return jVar != null ? iA + C0262b.a(4, jVar) : iA;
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
                        this.b = new k();
                    }
                    c0236a.a(this.b);
                } else if (iL == 18) {
                    if (this.c == null) {
                        this.c = new m();
                    }
                    c0236a.a(this.c);
                } else if (iL == 26) {
                    if (this.d == null) {
                        this.d = new e();
                    }
                    c0236a.a(this.d);
                } else if (iL != 34) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    if (this.e == null) {
                        this.e = new j();
                    }
                    c0236a.a(this.e);
                }
            }
            return this;
        }
    }

    public static final class n extends AbstractC0339e {
        public byte[] b;
        public d c;
        public byte[] d;
        public i e;

        public n() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            if (!Arrays.equals(bArr, bArr2)) {
                c0262b.b(1, this.b);
            }
            d dVar = this.c;
            if (dVar != null) {
                c0262b.b(2, dVar);
            }
            if (!Arrays.equals(this.d, bArr2)) {
                c0262b.b(3, this.d);
            }
            i iVar = this.e;
            if (iVar != null) {
                c0262b.b(4, iVar);
            }
        }

        public n b() {
            byte[] bArr = C0389g.d;
            this.b = bArr;
            this.c = null;
            this.d = bArr;
            this.e = null;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            int iA = Arrays.equals(bArr, bArr2) ? 0 : 0 + C0262b.a(1, this.b);
            d dVar = this.c;
            if (dVar != null) {
                iA += C0262b.a(2, dVar);
            }
            if (!Arrays.equals(this.d, bArr2)) {
                iA += C0262b.a(3, this.d);
            }
            i iVar = this.e;
            return iVar != null ? iA + C0262b.a(4, iVar) : iA;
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
                } else if (iL == 18) {
                    if (this.c == null) {
                        this.c = new d();
                    }
                    c0236a.a(this.c);
                } else if (iL == 26) {
                    this.d = c0236a.d();
                } else if (iL != 34) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    if (this.e == null) {
                        this.e = new i();
                    }
                    c0236a.a(this.e);
                }
            }
            return this;
        }
    }

    public static final class f extends AbstractC0339e {
        public byte[] b;
        public byte[] c;
        public i d;
        public g[] e;
        public int f;

        public f() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            if (!Arrays.equals(bArr, bArr2)) {
                c0262b.b(1, this.b);
            }
            if (!Arrays.equals(this.c, bArr2)) {
                c0262b.b(2, this.c);
            }
            i iVar = this.d;
            if (iVar != null) {
                c0262b.b(3, iVar);
            }
            g[] gVarArr = this.e;
            if (gVarArr != null && gVarArr.length > 0) {
                int i = 0;
                while (true) {
                    g[] gVarArr2 = this.e;
                    if (i >= gVarArr2.length) {
                        break;
                    }
                    g gVar = gVarArr2[i];
                    if (gVar != null) {
                        c0262b.b(4, gVar);
                    }
                    i++;
                }
            }
            int i2 = this.f;
            if (i2 != 0) {
                c0262b.f(5, i2);
            }
        }

        public f b() {
            byte[] bArr = C0389g.d;
            this.b = bArr;
            this.c = bArr;
            this.d = null;
            this.e = g.c();
            this.f = 0;
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            int i = 0;
            int iA = !Arrays.equals(bArr, bArr2) ? C0262b.a(1, this.b) + 0 : 0;
            if (!Arrays.equals(this.c, bArr2)) {
                iA += C0262b.a(2, this.c);
            }
            i iVar = this.d;
            if (iVar != null) {
                iA += C0262b.a(3, iVar);
            }
            g[] gVarArr = this.e;
            if (gVarArr != null && gVarArr.length > 0) {
                while (true) {
                    g[] gVarArr2 = this.e;
                    if (i >= gVarArr2.length) {
                        break;
                    }
                    g gVar = gVarArr2[i];
                    if (gVar != null) {
                        iA += C0262b.a(4, gVar);
                    }
                    i++;
                }
            }
            int i2 = this.f;
            return i2 != 0 ? iA + C0262b.c(5, i2) : iA;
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
                } else if (iL == 18) {
                    this.c = c0236a.d();
                } else if (iL == 26) {
                    if (this.d == null) {
                        this.d = new i();
                    }
                    c0236a.a(this.d);
                } else if (iL == 34) {
                    int iA = C0389g.a(c0236a, 34);
                    g[] gVarArr = this.e;
                    int length = gVarArr == null ? 0 : gVarArr.length;
                    int i = iA + length;
                    g[] gVarArr2 = new g[i];
                    if (length != 0) {
                        System.arraycopy(gVarArr, 0, gVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        gVarArr2[length] = new g();
                        c0236a.a(gVarArr2[length]);
                        c0236a.l();
                        length++;
                    }
                    gVarArr2[length] = new g();
                    c0236a.a(gVarArr2[length]);
                    this.e = gVarArr2;
                } else if (iL != 40) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    this.f = c0236a.h();
                }
            }
            return this;
        }
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        int i2 = this.b;
        int iA = i2 != 0 ? 0 + C0262b.a(1, i2) : 0;
        q qVar = this.c;
        if (qVar != null) {
            iA += C0262b.a(2, qVar);
        }
        o oVar = this.d;
        if (oVar != null) {
            iA += C0262b.a(3, oVar);
        }
        p pVar = this.e;
        if (pVar != null) {
            iA += C0262b.a(4, pVar);
        }
        b bVar = this.f;
        if (bVar != null) {
            iA += C0262b.a(5, bVar);
        }
        h hVar = this.g;
        return hVar != null ? iA + C0262b.a(6, hVar) : iA;
    }

    public static final class k extends AbstractC0339e {
        public byte[] b;
        public byte[] c;
        public d d;
        public i e;
        public j f;
        public j g;
        public l[] h;

        public k() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            if (!Arrays.equals(bArr, bArr2)) {
                c0262b.b(1, this.b);
            }
            if (!Arrays.equals(this.c, bArr2)) {
                c0262b.b(2, this.c);
            }
            d dVar = this.d;
            if (dVar != null) {
                c0262b.b(3, dVar);
            }
            i iVar = this.e;
            if (iVar != null) {
                c0262b.b(4, iVar);
            }
            j jVar = this.f;
            if (jVar != null) {
                c0262b.b(5, jVar);
            }
            j jVar2 = this.g;
            if (jVar2 != null) {
                c0262b.b(6, jVar2);
            }
            l[] lVarArr = this.h;
            if (lVarArr == null || lVarArr.length <= 0) {
                return;
            }
            int i = 0;
            while (true) {
                l[] lVarArr2 = this.h;
                if (i >= lVarArr2.length) {
                    return;
                }
                l lVar = lVarArr2[i];
                if (lVar != null) {
                    c0262b.b(7, lVar);
                }
                i++;
            }
        }

        public k b() {
            byte[] bArr = C0389g.d;
            this.b = bArr;
            this.c = bArr;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = l.c();
            this.a = -1;
            return this;
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public int a() {
            byte[] bArr = this.b;
            byte[] bArr2 = C0389g.d;
            int i = 0;
            int iA = !Arrays.equals(bArr, bArr2) ? C0262b.a(1, this.b) + 0 : 0;
            if (!Arrays.equals(this.c, bArr2)) {
                iA += C0262b.a(2, this.c);
            }
            d dVar = this.d;
            if (dVar != null) {
                iA += C0262b.a(3, dVar);
            }
            i iVar = this.e;
            if (iVar != null) {
                iA += C0262b.a(4, iVar);
            }
            j jVar = this.f;
            if (jVar != null) {
                iA += C0262b.a(5, jVar);
            }
            j jVar2 = this.g;
            if (jVar2 != null) {
                iA += C0262b.a(6, jVar2);
            }
            l[] lVarArr = this.h;
            if (lVarArr != null && lVarArr.length > 0) {
                while (true) {
                    l[] lVarArr2 = this.h;
                    if (i >= lVarArr2.length) {
                        break;
                    }
                    l lVar = lVarArr2[i];
                    if (lVar != null) {
                        iA += C0262b.a(7, lVar);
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
                    this.b = c0236a.d();
                } else if (iL == 18) {
                    this.c = c0236a.d();
                } else if (iL == 26) {
                    if (this.d == null) {
                        this.d = new d();
                    }
                    c0236a.a(this.d);
                } else if (iL == 34) {
                    if (this.e == null) {
                        this.e = new i();
                    }
                    c0236a.a(this.e);
                } else if (iL == 42) {
                    if (this.f == null) {
                        this.f = new j();
                    }
                    c0236a.a(this.f);
                } else if (iL == 50) {
                    if (this.g == null) {
                        this.g = new j();
                    }
                    c0236a.a(this.g);
                } else if (iL != 58) {
                    if (!c0236a.f(iL)) {
                        break;
                    }
                } else {
                    int iA = C0389g.a(c0236a, 58);
                    l[] lVarArr = this.h;
                    int length = lVarArr == null ? 0 : lVarArr.length;
                    int i = iA + length;
                    l[] lVarArr2 = new l[i];
                    if (length != 0) {
                        System.arraycopy(lVarArr, 0, lVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        lVarArr2[length] = new l();
                        c0236a.a(lVarArr2[length]);
                        c0236a.l();
                        length++;
                    }
                    lVarArr2[length] = new l();
                    c0236a.a(lVarArr2[length]);
                    this.h = lVarArr2;
                }
            }
            return this;
        }
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public AbstractC0339e a(C0236a c0236a) throws C0314d {
        while (true) {
            int iL = c0236a.l();
            if (iL != 0) {
                if (iL == 8) {
                    int iH = c0236a.h();
                    switch (iH) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            this.b = iH;
                            break;
                    }
                } else if (iL == 18) {
                    if (this.c == null) {
                        this.c = new q();
                    }
                    c0236a.a(this.c);
                } else if (iL == 26) {
                    if (this.d == null) {
                        this.d = new o();
                    }
                    c0236a.a(this.d);
                } else if (iL == 34) {
                    if (this.e == null) {
                        this.e = new p();
                    }
                    c0236a.a(this.e);
                } else if (iL == 42) {
                    if (this.f == null) {
                        this.f = new b();
                    }
                    c0236a.a(this.f);
                } else if (iL != 50) {
                    if (!c0236a.f(iL)) {
                    }
                } else {
                    if (this.g == null) {
                        this.g = new h();
                    }
                    c0236a.a(this.g);
                }
            }
        }
        return this;
    }
}
