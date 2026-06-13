package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0427hc;
import com.yandex.metrica.impl.ob.C0605og;
import com.yandex.metrica.impl.ob.M2;
import com.yandex.metrica.impl.ob.Pa;

/* JADX INFO: loaded from: classes2.dex */
public final class P0 {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile P0 y;

    @NonNull
    private final Context a;
    private volatile Xg b;
    private volatile Nh c;

    @Nullable
    private volatile C0605og d;

    @Nullable
    private volatile Sb e;

    @Nullable
    private volatile M2 f;

    @Nullable
    private volatile Gh h;

    @Nullable
    private volatile M0 i;

    @Nullable
    private volatile Bk k;

    @NonNull
    private volatile M l;

    @Nullable
    private volatile D2 m;

    @Nullable
    private volatile R1 n;

    @Nullable
    private volatile C0276bd o;

    @Nullable
    private volatile C0427hc p;

    @Nullable
    private volatile C0526lc q;

    @Nullable
    private volatile C0291c2 r;

    @Nullable
    private volatile Q s;

    @Nullable
    private volatile L9 t;

    @Nullable
    private volatile M8 u;

    @NonNull
    private C0590o1 w;

    @Nullable
    private C0303ce x;

    @NonNull
    private volatile Cn j = new Cn();

    @NonNull
    private C0787w g = new C0787w();

    @NonNull
    private C0840y2 v = new C0840y2();

    private P0(@NonNull Context context) {
        this.a = context;
        this.w = new C0590o1(context, this.j.b());
        this.l = new M(this.j.b(), this.w.b());
    }

    private void A() {
        if (this.r == null) {
            synchronized (this) {
                if (this.r == null) {
                    T9 t9A = Pa.b.a(Ee.class).a(this.a);
                    Ee ee = (Ee) t9A.b();
                    Context context = this.a;
                    Le le = new Le();
                    De de = new De(ee);
                    Qe qe = new Qe();
                    Ke ke = new Ke(this.a);
                    P0 p0I = i();
                    defpackage.kb.e(p0I, "GlobalServiceLocator.getInstance()");
                    L9 l9U = p0I.u();
                    defpackage.kb.e(l9U, "GlobalServiceLocator.get…ance().servicePreferences");
                    this.r = new C0291c2(context, t9A, le, de, qe, ke, new Me(l9U), new Fe(), ee, "[PreloadInfoStorage]");
                }
            }
        }
    }

    public static void a(@NonNull Context context) {
        if (y == null) {
            synchronized (P0.class) {
                if (y == null) {
                    y = new P0(context.getApplicationContext());
                }
            }
        }
    }

    public static P0 i() {
        return y;
    }

    @NonNull
    public C0526lc b() {
        if (this.q == null) {
            synchronized (this) {
                if (this.q == null) {
                    this.q = new C0526lc(this.a, C0551mc.a());
                }
            }
        }
        return this.q;
    }

    @NonNull
    public E c() {
        return this.w.a();
    }

    @NonNull
    public M d() {
        return this.l;
    }

    @NonNull
    public Q e() {
        if (this.s == null) {
            synchronized (this) {
                if (this.s == null) {
                    T9 t9A = Pa.b.a(P3.class).a(this.a);
                    this.s = new Q(this.a, t9A, new Q3(), new L3(), new S3(), new C0740u2(this.a), new R3(u()), new M3(), (P3) t9A.b(), "[ClidsInfoStorage]");
                }
            }
        }
        return this.s;
    }

    @NonNull
    public Context f() {
        return this.a;
    }

    @NonNull
    public Sb g() {
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    this.e = new Sb(this.w.a(), new Qb());
                }
            }
        }
        return this.e;
    }

    @NonNull
    public M0 h() {
        if (this.i == null) {
            synchronized (this) {
                if (this.i == null) {
                    this.i = new M0();
                }
            }
        }
        return this.i;
    }

    @NonNull
    public C0590o1 j() {
        return this.w;
    }

    @NonNull
    public C0276bd k() {
        C0276bd c0276bd = this.o;
        if (c0276bd == null) {
            synchronized (this) {
                c0276bd = this.o;
                if (c0276bd == null) {
                    c0276bd = new C0276bd(this.a);
                    this.o = c0276bd;
                }
            }
        }
        return c0276bd;
    }

    @Nullable
    public R1 l() {
        return this.n;
    }

    @NonNull
    public C0291c2 m() {
        A();
        return this.r;
    }

    @NonNull
    public C0605og n() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    Context context = this.a;
                    T9 t9A = Pa.b.a(C0605og.e.class).a(this.a);
                    M2 m2V = v();
                    if (this.c == null) {
                        synchronized (this) {
                            if (this.c == null) {
                                this.c = new Nh();
                            }
                        }
                    }
                    this.d = new C0605og(context, t9A, m2V, this.c, this.j.h(), new C0760um());
                }
            }
        }
        return this.d;
    }

    @NonNull
    public Xg o() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = new Xg(this.a);
                }
            }
        }
        return this.b;
    }

    @NonNull
    public C0840y2 p() {
        return this.v;
    }

    @NonNull
    public Gh q() {
        if (this.h == null) {
            synchronized (this) {
                if (this.h == null) {
                    this.h = new Gh(this.a, this.j.h());
                }
            }
        }
        return this.h;
    }

    @Nullable
    public synchronized D2 r() {
        return this.m;
    }

    @NonNull
    public Cn s() {
        return this.j;
    }

    @NonNull
    public C0427hc t() {
        if (this.p == null) {
            synchronized (this) {
                if (this.p == null) {
                    this.p = new C0427hc(new C0427hc.h(), new C0427hc.d(), new C0427hc.c(), this.j.b(), "ServiceInternal");
                }
            }
        }
        return this.p;
    }

    @NonNull
    public L9 u() {
        if (this.t == null) {
            synchronized (this) {
                if (this.t == null) {
                    this.t = new L9(Ta.a(this.a).i());
                }
            }
        }
        return this.t;
    }

    @NonNull
    public M2 v() {
        if (this.f == null) {
            synchronized (this) {
                if (this.f == null) {
                    this.f = new M2(new M2.b(u()));
                }
            }
        }
        return this.f;
    }

    @NonNull
    public Bk w() {
        if (this.k == null) {
            synchronized (this) {
                if (this.k == null) {
                    this.k = new Bk(this.a, this.j.j());
                }
            }
        }
        return this.k;
    }

    @NonNull
    public synchronized C0303ce x() {
        if (this.x == null) {
            this.x = new C0303ce(this.a, new C0277be(), new C0251ae());
        }
        return this.x;
    }

    @NonNull
    public synchronized M8 y() {
        if (this.u == null) {
            this.u = new M8(this.a);
        }
        return this.u;
    }

    public synchronized void z() {
        n().a();
        A();
        if (this.n == null) {
            R1 r1 = new R1(this.a, this.j.i(), u());
            r1.setName(ThreadFactoryC0891zn.a("YMM-NC"));
            this.w.a(r1);
            r1.start();
            this.n = r1;
        }
        k().b();
    }

    @NonNull
    public C0787w a() {
        return this.g;
    }

    public synchronized void a(@NonNull Ti ti) {
        if (this.p != null) {
            this.p.a(ti);
        }
        if (this.h != null) {
            this.h.b(ti);
        }
        if (this.i != null) {
            this.i.a(ti);
        }
        if (this.e != null) {
            this.e.b(ti);
        }
        C0303ce c0303ce = this.x;
        if (c0303ce != null) {
            c0303ce.a(ti);
        }
    }

    public synchronized void a(@NonNull E2 e2) {
        this.m = new D2(this.a, e2);
    }
}
