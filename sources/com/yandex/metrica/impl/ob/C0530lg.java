package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0262b;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0530lg extends AbstractC0339e {
    public a b;
    public boolean c;

    public C0530lg() {
        b();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public void a(C0262b c0262b) throws C0262b.a {
        a aVar = this.b;
        if (aVar != null) {
            c0262b.b(1, aVar);
        }
        boolean z = this.c;
        if (z) {
            c0262b.b(2, z);
        }
    }

    public C0530lg b() {
        this.b = null;
        this.c = false;
        this.a = -1;
        return this;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg$a */
    public static final class a extends AbstractC0339e {
        public C0124a[] b;

        public a() {
            b();
        }

        @Override // com.yandex.metrica.impl.ob.AbstractC0339e
        public void a(C0262b c0262b) throws C0262b.a {
            C0124a[] c0124aArr = this.b;
            if (c0124aArr == null || c0124aArr.length <= 0) {
                return;
            }
            int i = 0;
            while (true) {
                C0124a[] c0124aArr2 = this.b;
                if (i >= c0124aArr2.length) {
                    return;
                }
                C0124a c0124a = c0124aArr2[i];
                if (c0124a != null) {
                    c0262b.b(1, c0124a);
                }
                i++;
            }
        }

        public a b() {
            this.b = C0124a.c();
            this.a = -1;
            return this;
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lg$a$a, reason: collision with other inner class name */
        public static final class C0124a extends AbstractC0339e {
            private static volatile C0124a[] d;
            public String b;
            public String c;

            public C0124a() {
                b();
            }

            public static C0124a[] c() {
                if (d == null) {
                    synchronized (C0288c.a) {
                        if (d == null) {
                            d = new C0124a[0];
                        }
                    }
                }
                return d;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC0339e
            public void a(C0262b c0262b) throws C0262b.a, UnsupportedEncodingException {
                c0262b.b(1, this.b);
                if (this.c.equals("")) {
                    return;
                }
                c0262b.b(2, this.c);
            }

            public C0124a b() {
                this.b = "";
                this.c = "";
                this.a = -1;
                return this;
            }

            @Override // com.yandex.metrica.impl.ob.AbstractC0339e
            public int a() {
                int iA = C0262b.a(1, this.b) + 0;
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
            C0124a[] c0124aArr = this.b;
            int i = 0;
            if (c0124aArr == null || c0124aArr.length <= 0) {
                return 0;
            }
            int iA = 0;
            while (true) {
                C0124a[] c0124aArr2 = this.b;
                if (i >= c0124aArr2.length) {
                    return iA;
                }
                C0124a c0124a = c0124aArr2[i];
                if (c0124a != null) {
                    iA += C0262b.a(1, c0124a);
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
                    C0124a[] c0124aArr = this.b;
                    int length = c0124aArr == null ? 0 : c0124aArr.length;
                    int i = iA + length;
                    C0124a[] c0124aArr2 = new C0124a[i];
                    if (length != 0) {
                        System.arraycopy(c0124aArr, 0, c0124aArr2, 0, length);
                    }
                    while (length < i - 1) {
                        c0124aArr2[length] = new C0124a();
                        c0236a.a(c0124aArr2[length]);
                        c0236a.l();
                        length++;
                    }
                    c0124aArr2[length] = new C0124a();
                    c0236a.a(c0124aArr2[length]);
                    this.b = c0124aArr2;
                }
            }
            return this;
        }
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0339e
    public int a() {
        a aVar = this.b;
        int iA = aVar != null ? 0 + C0262b.a(1, aVar) : 0;
        boolean z = this.c;
        return z ? iA + C0262b.a(2, z) : iA;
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
