package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.PreloadInfo;
import com.yandex.metrica.impl.ob.C0414h;
import com.yandex.metrica.impl.ob.C0837y;
import com.yandex.metrica.impl.ob.C0867z;
import defpackage.p12;
import defpackage.ux3;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0689s1 extends J implements U0 {

    @NonNull
    private final ux3 p;

    @NonNull
    private final Fg q;

    @NonNull
    private final com.yandex.metrica.b r;

    @NonNull
    private final Li s;

    @NonNull
    private C0414h t;

    @NonNull
    private final C0311cm u;

    @NonNull
    private final C0867z v;
    private final AtomicBoolean w;
    private final E3 x;

    @NonNull
    private final R7 y;
    private static final xo<String> z = new uo(new so("Referral url"));
    private static final Long A = Long.valueOf(TimeUnit.SECONDS.toMillis(5));

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s1$a */
    public class a implements C0414h.b {
        public final /* synthetic */ InterfaceExecutorC0786vn a;
        public final /* synthetic */ C0565n1 b;
        public final /* synthetic */ S2 c;
        public final /* synthetic */ S2 d;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s1$a$a, reason: collision with other inner class name */
        public class RunnableC0129a implements Runnable {
            public final /* synthetic */ C0347e7 a;

            public RunnableC0129a(C0347e7 c0347e7) {
                this.a = c0347e7;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0689s1.this.a(this.a);
                if (a.this.b.a(this.a.a.f)) {
                    a.this.c.a().a(this.a);
                }
                if (a.this.b.b(this.a.a.f)) {
                    a.this.d.a().a(this.a);
                }
            }
        }

        public a(InterfaceExecutorC0786vn interfaceExecutorC0786vn, C0565n1 c0565n1, S2 s2, S2 s22) {
            this.a = interfaceExecutorC0786vn;
            this.b = c0565n1;
            this.c = s2;
            this.d = s22;
        }

        @Override // com.yandex.metrica.impl.ob.C0414h.b
        public void a() {
            C0347e7 c0347e7A = C0689s1.this.x.a();
            ((C0761un) this.a).execute(new RunnableC0129a(c0347e7A));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s1$b */
    public class b implements ux3.a {
        public b() {
        }

        @Override // ux3.a
        public void a() {
            C0689s1 c0689s1 = C0689s1.this;
            c0689s1.i.a(c0689s1.b.a());
        }

        @Override // ux3.a
        public void b() {
            C0689s1 c0689s1 = C0689s1.this;
            c0689s1.i.b(c0689s1.b.a());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s1$c */
    public static class c {
        public C0311cm a(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull I9 i9, @NonNull C0689s1 c0689s1, @NonNull Li li) {
            return new C0311cm(context, i9, c0689s1, interfaceExecutorC0786vn, li.d());
        }
    }

    @VisibleForTesting
    @WorkerThread
    public C0689s1(@NonNull Context context, @NonNull U3 u3, @NonNull com.yandex.metrica.b bVar, @NonNull C0566n2 c0566n2, @NonNull R7 r7, @NonNull Li li, @NonNull S2 s2, @NonNull S2 s22, @NonNull I9 i9, @NonNull Fg fg, @NonNull Y y, @NonNull K0 k0) {
        C0491k2 c0491k2 = new C0491k2(u3, new CounterConfiguration(bVar, CounterConfiguration.b.MAIN), bVar.userProfileID);
        Integer num = bVar.sessionTimeout;
        if (num == null) {
            TimeUnit.SECONDS.toMillis(10L);
        } else {
            num.intValue();
        }
        this(context, bVar, c0566n2, r7, c0491k2, new ux3(), fg, li, new C0565n1(), y.j(), s2, s22, i9, y.c(), k0, new c(), new C0867z(), new Ah(), new C0885zh(bVar.appVersion, bVar.a), new C0244a7(k0), new F7(), new A7(), new C0745u7(), new C0695s7());
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashSet, java.util.Set<ux3$b>] */
    private void h() {
        this.i.a(this.b.a());
        ux3 ux3Var = this.p;
        b bVar = new b();
        long jLongValue = A.longValue();
        synchronized (ux3Var) {
            ux3Var.b.add(new ux3.b(bVar, ux3Var.a, jLongValue));
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void a(boolean z2) {
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashSet, java.util.Set<ux3$b>] */
    @Override // com.yandex.metrica.impl.ob.U0
    public void b(@Nullable Activity activity) {
        if (this.v.a(activity, C0867z.a.PAUSED)) {
            d(activity != null ? activity.getClass().getSimpleName() : null);
            ux3 ux3Var = this.p;
            synchronized (ux3Var) {
                for (ux3.b bVar : ux3Var.b) {
                    if (!bVar.d) {
                        bVar.d = true;
                        ((C0761un) bVar.a).a(bVar.e, bVar.c);
                    }
                }
            }
            if (activity != null) {
                this.u.a(activity);
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.J, com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void c(String str, String str2) {
        super.c(str, str2);
        this.y.a(this.b.c.a());
    }

    public final void g() {
        if (this.w.compareAndSet(false, true)) {
            this.t.c();
        }
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@NonNull String str, boolean z2) {
        if (this.c.c()) {
            this.c.b("App opened via deeplink: " + f(str));
        }
        this.i.a(J0.a(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, str, z2, this.c), this.b);
    }

    @VisibleForTesting
    @WorkerThread
    public C0689s1(@NonNull Context context, @NonNull com.yandex.metrica.b bVar, @NonNull C0566n2 c0566n2, @NonNull R7 r7, @NonNull C0491k2 c0491k2, @NonNull ux3 ux3Var, @NonNull Fg fg, @NonNull Li li, @NonNull C0565n1 c0565n1, @NonNull Km km, @NonNull S2 s2, @NonNull S2 s22, @NonNull I9 i9, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull K0 k0, @NonNull c cVar, @NonNull C0867z c0867z, @NonNull Ah ah, @NonNull C0885zh c0885zh, @NonNull C0244a7 c0244a7, @NonNull F7 f7, @NonNull A7 a7, @NonNull C0745u7 c0745u7, @NonNull C0695s7 c0695s7) {
        super(context, c0566n2, c0491k2, k0, km, ah.a(c0566n2.b(), bVar.apiKey, true), c0885zh, f7, a7, c0745u7, c0695s7, c0244a7);
        this.w = new AtomicBoolean(false);
        this.x = new E3();
        this.b.a(a(bVar));
        this.p = ux3Var;
        this.q = fg;
        this.y = r7;
        this.r = bVar;
        this.v = c0867z;
        C0311cm c0311cmA = cVar.a(context, interfaceExecutorC0786vn, i9, this, li);
        this.u = c0311cmA;
        this.s = li;
        li.a(c0311cmA);
        a(bVar.nativeCrashReporting, this.b);
        li.b();
        fg.a();
        this.t = a(interfaceExecutorC0786vn, c0565n1, s2, s22);
        if (C0439i.a(bVar.k)) {
            g();
        }
        h();
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@NonNull String str) {
        ((uo) z).a(str);
        this.i.a(J0.a("referral", str, false, this.c), this.b);
        if (this.c.c()) {
            this.c.b("Referral URL received: " + f(str));
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void b(boolean z2) {
        this.b.b().g(z2);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0561mm
    public void b(@NonNull JSONObject jSONObject) {
        C0566n2 c0566n2 = this.i;
        Lm lm = this.c;
        List<Integer> list = J0.i;
        c0566n2.a(new S(jSONObject.toString(), "view_tree", EnumC0490k1.EVENT_TYPE_VIEW_TREE.b(), 0, lm), this.b);
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@NonNull C0837y.c cVar) {
        if (cVar == C0837y.c.WATCHING) {
            if (this.c.c()) {
                this.c.b("Enable activity auto tracking");
            }
        } else if (this.c.c()) {
            Lm lm = this.c;
            StringBuilder sbA = p12.a("Could not enable activity auto tracking. ");
            sbA.append(cVar.a);
            lm.c(sbA.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashSet, java.util.Set<ux3$b>] */
    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@Nullable Activity activity) {
        if (this.v.a(activity, C0867z.a.RESUMED)) {
            e(activity != null ? activity.getClass().getSimpleName() : null);
            ux3 ux3Var = this.p;
            synchronized (ux3Var) {
                for (ux3.b bVar : ux3Var.b) {
                    if (bVar.d) {
                        bVar.d = false;
                        ((C0761un) bVar.a).a(bVar.e);
                        bVar.b.b();
                    }
                }
            }
            if (activity != null) {
                this.u.b(activity);
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void a(@Nullable Location location) {
        this.b.b().c(location);
        if (this.c.c()) {
            this.c.a("Set location: %s", location);
        }
    }

    @NonNull
    private C0414h a(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0565n1 c0565n1, @NonNull S2 s2, @NonNull S2 s22) {
        return new C0414h(new a(interfaceExecutorC0786vn, c0565n1, s2, s22));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0561mm
    public void a(@NonNull JSONObject jSONObject) {
        C0566n2 c0566n2 = this.i;
        Lm lm = this.c;
        List<Integer> list = J0.i;
        c0566n2.a(new S(jSONObject.toString(), "view_tree", EnumC0490k1.EVENT_TYPE_RAW_VIEW_TREE.b(), 0, lm), this.b);
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@NonNull Rl rl, boolean z2) {
        this.u.a(rl, z2);
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@NonNull X2 x2) {
        x2.a(this.c);
    }

    @WorkerThread
    private void a(@Nullable Boolean bool, C0491k2 c0491k2) {
        Boolean bool2 = Boolean.TRUE;
        if (bool == null) {
            bool = bool2;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.y.a(zBooleanValue, c0491k2.b().a(), c0491k2.c.a());
        if (this.c.c()) {
            this.c.a("Set report native crashes enabled: %b", Boolean.valueOf(zBooleanValue));
        }
    }

    @NonNull
    private Se a(@NonNull com.yandex.metrica.b bVar) {
        PreloadInfo preloadInfo = bVar.preloadInfo;
        Lm lm = this.c;
        Boolean bool = bVar.i;
        Boolean bool2 = Boolean.FALSE;
        if (bool == null) {
            bool = bool2;
        }
        return new Se(preloadInfo, lm, bool.booleanValue());
    }
}
