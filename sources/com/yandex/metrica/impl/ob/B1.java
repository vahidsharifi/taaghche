package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.MetricaService;
import com.yandex.metrica.YandexMetrica;
import com.yandex.metrica.impl.ob.Ti;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class B1 implements InterfaceC0839y1 {

    @NonNull
    private final C0840y2 A;

    @Nullable
    private Ti a;
    private boolean b;

    @NonNull
    private final Context c;

    @NonNull
    private volatile MetricaService.e d;

    @NonNull
    private final C0433hi e;

    @NonNull
    private C0416h1 f;

    @NonNull
    private final L0 g;

    @NonNull
    private D4 h;

    @NonNull
    private final M1 i;

    @Nullable
    private Gd j;

    @NonNull
    private L9 k;

    @NonNull
    private C0367f2 l;

    @NonNull
    private final O0 m;

    @NonNull
    private final C0451ib n;

    @NonNull
    private final F3 o;

    @Nullable
    private G7 p;

    @NonNull
    private final W6 q;

    @NonNull
    private final C0472j8 r;

    @NonNull
    private final E s;

    @NonNull
    private final InterfaceExecutorC0786vn t;

    @NonNull
    private final K1 u;

    @NonNull
    private Xm<String> v;

    @NonNull
    private Xm<File> w;

    @Nullable
    private M7<String> x;
    private InterfaceExecutorC0786vn y;

    @NonNull
    private C0392g2 z;

    public class a implements Xm<File> {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        @WorkerThread
        public void b(@NonNull File file) {
            B1.this.a(file);
        }
    }

    @MainThread
    public B1(@NonNull Context context, @NonNull MetricaService.e eVar) {
        this(context, eVar, new J4(context));
    }

    public static void d(B1 b1) {
        Gd gd = b1.j;
        if (gd != null) {
            gd.a(b1);
        }
    }

    public static void e(B1 b1) {
        Gd gd = b1.j;
        if (gd != null) {
            gd.b(b1);
        }
    }

    public static void g(B1 b1) {
        if (b1.a != null) {
            P0.i().q().a(b1.a);
        }
    }

    @Override // com.yandex.metrica.impl.ob.O1
    @WorkerThread
    public void b(Intent intent) {
        this.i.b(intent);
        if (intent != null) {
            String action = intent.getAction();
            Uri data = intent.getData();
            String encodedAuthority = data == null ? null : data.getEncodedAuthority();
            if ("com.yandex.metrica.IMetricaService".equals(action) && data != null && data.getPath().equals("/client")) {
                int i = Integer.parseInt(data.getQueryParameter("pid"));
                this.h.a(encodedAuthority, i, data.getQueryParameter("psid"));
                this.s.a(i);
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.O1
    @WorkerThread
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        C0615p1.a(this.c).b(configuration);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    @WorkerThread
    public void reportData(Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        this.f.a();
        this.l.a(C0489k0.a(bundle), bundle);
    }

    @MainThread
    private B1(@NonNull Context context, @NonNull MetricaService.e eVar, @NonNull J4 j4) {
        this(context, eVar, new D4(context, j4), new M1(), new L0(), new O0(), new C0451ib(context), F3.a(), new C0433hi(context), P0.i().c(), P0.i().j().c(), C0472j8.a(), P0.i().s().f(), P0.i().s().b(), new K1(), P0.i().p());
    }

    @Override // com.yandex.metrica.impl.ob.O1
    @WorkerThread
    public void a() {
        P0.i().a().a();
        if (this.b) {
            C0615p1.a(this.c).b(this.c.getResources().getConfiguration());
        } else {
            this.k = P0.i().u();
            this.m.a(this.c);
            P0.i().z();
            Om.c().d();
            this.j = new Gd(C0403gd.a(this.c), C0266b3.a(this.c), this.k);
            this.a = new Ti.b(this.c).a();
            P0.i().x().a(this.a);
            this.i.b(new F1(this));
            this.i.c(new G1(this));
            this.i.d(new H1(this));
            this.i.e(new I1(this));
            this.i.a(new J1(this));
            this.o.a(this, K3.class, J3.a(new D1(this)).a(new C1(this)).a());
            P0.i().t().a(this.c, this.a);
            this.f = new C0416h1(this.k, this.a.u(), new Qm(), new R2(), Rh.a());
            Ti ti = this.a;
            if (ti != null) {
                this.e.b(ti);
            }
            a(this.a);
            K1 k1 = this.u;
            Context context = this.c;
            D4 d4 = this.h;
            k1.getClass();
            this.l = new C0367f2(context, d4, P0.i().s().f(), new L0());
            YandexMetrica.getReporter(this.c, "20799a27-fa80-4b36-b2db-0f8141f24180");
            File fileA = this.g.a(this.c, "appmetrica_crashes");
            if (fileA != null) {
                K1 k12 = this.u;
                Xm<File> xm = this.w;
                k12.getClass();
                this.p = new G7(fileA, xm);
                ((C0761un) this.t).execute(new RunnableC0296c7(this.c, fileA, this.w));
                this.p.a();
            }
            if (U2.a(21)) {
                K1 k13 = this.u;
                C0367f2 c0367f2 = this.l;
                k13.getClass();
                this.x = new C0271b8(new C0323d8(c0367f2));
                this.v = new E1(this);
                if (this.r.b()) {
                    this.x.a();
                    ((C0761un) this.y).a(new RunnableC0572n8(), 1L, TimeUnit.MINUTES);
                }
            }
            P0.i().g().a(this.a);
            this.b = true;
        }
        if (U2.a(21)) {
            this.q.a(this.v);
        }
    }

    @Override // com.yandex.metrica.impl.ob.O1
    @WorkerThread
    public void c(Intent intent) {
        this.i.c(intent);
    }

    @WorkerThread
    private Integer c(@NonNull Bundle bundle) {
        U3 u3;
        bundle.setClassLoader(U3.class.getClassLoader());
        String str = U3.c;
        try {
            u3 = (U3) bundle.getParcelable("PROCESS_CFG_OBJ");
        } catch (Throwable unused) {
            u3 = null;
        }
        if (u3 == null) {
            return null;
        }
        return u3.g();
    }

    public static void b(B1 b1) {
        b1.e.b();
    }

    @MainThread
    @VisibleForTesting
    public B1(@NonNull Context context, @NonNull MetricaService.e eVar, @NonNull D4 d4, @NonNull M1 m1, @NonNull L0 l0, @NonNull O0 o0, @NonNull C0451ib c0451ib, @NonNull F3 f3, @NonNull C0433hi c0433hi, @NonNull E e, @NonNull W6 w6, @NonNull C0472j8 c0472j8, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn2, @NonNull K1 k1, @NonNull C0840y2 c0840y2) {
        this.b = false;
        this.w = new a();
        this.c = context;
        this.d = eVar;
        this.h = d4;
        this.i = m1;
        this.g = l0;
        this.m = o0;
        this.n = c0451ib;
        this.o = f3;
        this.e = c0433hi;
        this.s = e;
        this.t = interfaceExecutorC0786vn;
        this.y = interfaceExecutorC0786vn2;
        this.u = k1;
        this.q = w6;
        this.r = c0472j8;
        this.z = new C0392g2(this, context);
        this.A = c0840y2;
    }

    @Override // com.yandex.metrica.impl.ob.O1
    @MainThread
    public void b() {
        if (U2.a(21)) {
            this.q.b(this.v);
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    @WorkerThread
    public void b(@NonNull Bundle bundle) {
        Integer numC = c(bundle);
        if (numC != null) {
            this.s.c(numC.intValue());
        }
    }

    private void b(Intent intent, int i) {
        if (intent != null) {
            intent.getExtras().setClassLoader(CounterConfiguration.class.getClassLoader());
            if (!(intent.getData() == null)) {
                Bundle extras = intent.getExtras();
                T3 t3 = new T3(extras);
                if (!T3.a(t3, this.c)) {
                    C0489k0 c0489k0A = C0489k0.a(extras);
                    if (!((EnumC0490k1.EVENT_TYPE_UNDEFINED.b() == c0489k0A.e) | (c0489k0A.a == null))) {
                        try {
                            this.l.a(C4.a(t3), c0489k0A, new X3(t3));
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
        MetricaService.this.stopSelfResult(i);
    }

    public static void b(B1 b1, Ti ti) {
        Gd gd = b1.j;
        if (gd != null) {
            gd.a(ti);
        }
    }

    @Override // com.yandex.metrica.impl.ob.O1
    @WorkerThread
    public void a(Intent intent, int i) {
        b(intent, i);
    }

    @Override // com.yandex.metrica.impl.ob.O1
    @WorkerThread
    public void a(Intent intent, int i, int i2) {
        b(intent, i2);
    }

    @Override // com.yandex.metrica.impl.ob.O1
    @WorkerThread
    public void a(Intent intent) {
        this.i.a(intent);
    }

    public static void a(B1 b1, Ti ti) {
        b1.a = ti;
        C6 c6 = new C6(b1.c);
        ((C0761un) b1.y).execute(new A1(b1, c6));
        Gd gd = b1.j;
        if (gd != null) {
            gd.a(ti);
        }
        b1.f.a(b1.a.u());
        b1.n.a(ti);
        b1.e.b(ti);
    }

    public static void a(B1 b1, Intent intent) {
        b1.e.a();
        b1.A.a(Bm.f(intent.getStringExtra("screen_size")));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    @WorkerThread
    @Deprecated
    public void a(String str, int i, String str2, Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        this.l.a(new C0489k0(str2, str, i, new Qm()), bundle);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    @WorkerThread
    public void a(int i, Bundle bundle) {
        this.z.a(i, bundle);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    @WorkerThread
    public void a(@NonNull Bundle bundle) {
        Integer numC = c(bundle);
        if (numC != null) {
            this.s.b(numC.intValue());
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    public void a(@NonNull MetricaService.e eVar) {
        this.d = eVar;
    }

    @WorkerThread
    public void a(@NonNull File file) {
        this.l.a(file);
    }

    @WorkerThread
    private void a(@NonNull Ti ti) {
        Gd gd = this.j;
        if (gd != null) {
            gd.a(ti);
        }
    }
}
