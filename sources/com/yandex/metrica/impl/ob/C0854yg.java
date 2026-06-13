package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IReporter;
import com.yandex.metrica.ReporterConfig;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.YandexMetricaConfig;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.impl.ob.C0837y;
import com.yandex.metrica.profile.UserProfile;
import defpackage.cz3;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0854yg extends C0655qg {

    @NonNull
    private final C0754ug i;
    private final Bg j;
    private final Ag k;

    @NonNull
    private final I2 l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$A */
    public class A implements Runnable {
        public final /* synthetic */ C0837y.c a;

        public A(C0837y.c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$B */
    public class B implements Runnable {
        public final /* synthetic */ String a;

        public B(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).reportEvent(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$C */
    public class C implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public C(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).reportEvent(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$D */
    public class D implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ List b;

        public D(String str, List list) {
            this.a = str;
            this.b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).reportEvent(this.a, U2.a(this.b));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$E */
    public class E implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Throwable b;

        public E(String str, Throwable th) {
            this.a = str;
            this.b = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).reportError(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$a, reason: case insensitive filesystem */
    public class RunnableC0855a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Throwable c;

        public RunnableC0855a(String str, String str2, Throwable th) {
            this.a = str;
            this.b = str2;
            this.c = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).reportError(this.a, this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$b, reason: case insensitive filesystem */
    public class RunnableC0856b implements Runnable {
        public final /* synthetic */ Throwable a;

        public RunnableC0856b(Throwable th) {
            this.a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).reportUnhandledException(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$c, reason: case insensitive filesystem */
    public class RunnableC0857c implements Runnable {
        public final /* synthetic */ String a;

        public RunnableC0857c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).c(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$d, reason: case insensitive filesystem */
    public class RunnableC0858d implements Runnable {
        public final /* synthetic */ Intent a;

        public RunnableC0858d(Intent intent) {
            this.a = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.c(C0854yg.this).a().a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$e, reason: case insensitive filesystem */
    public class RunnableC0859e implements Runnable {
        public final /* synthetic */ String a;

        public RunnableC0859e(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.c(C0854yg.this).a().a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$f */
    public class f implements Runnable {
        public final /* synthetic */ Intent a;

        public f(Intent intent) {
            this.a = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.c(C0854yg.this).a().a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$g */
    public class g implements Runnable {
        public final /* synthetic */ String a;

        public g(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$h */
    public class h implements Runnable {
        public final /* synthetic */ Location a;

        public h(Location location) {
            this.a = location;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0804wg c0804wgE = C0854yg.this.e();
            Location location = this.a;
            c0804wgE.getClass();
            C0517l3.a(location);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$i */
    public class i implements Runnable {
        public final /* synthetic */ boolean a;

        public i(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0804wg c0804wgE = C0854yg.this.e();
            boolean z = this.a;
            c0804wgE.getClass();
            C0517l3.a(z);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$j */
    public class j implements Runnable {
        public final /* synthetic */ boolean a;

        public j(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0804wg c0804wgE = C0854yg.this.e();
            boolean z = this.a;
            c0804wgE.getClass();
            C0517l3.a(z);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$k */
    public class k implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ YandexMetricaConfig b;
        public final /* synthetic */ com.yandex.metrica.b c;

        public k(Context context, YandexMetricaConfig yandexMetricaConfig, com.yandex.metrica.b bVar) {
            this.a = context;
            this.b = yandexMetricaConfig;
            this.c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0804wg c0804wgE = C0854yg.this.e();
            Context context = this.a;
            c0804wgE.getClass();
            C0517l3.a(context).b(this.b, C0854yg.this.c().a(this.c));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$l */
    public class l implements Runnable {
        public final /* synthetic */ boolean a;

        public l(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0804wg c0804wgE = C0854yg.this.e();
            boolean z = this.a;
            c0804wgE.getClass();
            C0517l3.c(z);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$m */
    public class m implements Runnable {
        public final /* synthetic */ String a;

        public m(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0804wg c0804wgE = C0854yg.this.e();
            String str = this.a;
            c0804wgE.getClass();
            C0517l3.a(str);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$n */
    public class n implements Runnable {
        public final /* synthetic */ UserProfile a;

        public n(UserProfile userProfile) {
            this.a = userProfile;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).reportUserProfile(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$o */
    public class o implements Runnable {
        public final /* synthetic */ Revenue a;

        public o(Revenue revenue) {
            this.a = revenue;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).reportRevenue(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$p */
    public class p implements Runnable {
        public final /* synthetic */ ECommerceEvent a;

        public p(ECommerceEvent eCommerceEvent) {
            this.a = eCommerceEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).reportECommerce(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$q */
    public class q implements Runnable {
        public final /* synthetic */ DeferredDeeplinkParametersListener a;

        public q(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
            this.a = deferredDeeplinkParametersListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.this.e().getClass();
            C0517l3.k().a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$r */
    public class r implements Runnable {
        public final /* synthetic */ DeferredDeeplinkListener a;

        public r(DeferredDeeplinkListener deferredDeeplinkListener) {
            this.a = deferredDeeplinkListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.this.e().getClass();
            C0517l3.k().a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$s */
    public class s implements Runnable {
        public final /* synthetic */ AppMetricaDeviceIDListener a;

        public s(AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
            this.a = appMetricaDeviceIDListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.this.e().getClass();
            C0517l3.k().b(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$t */
    public class t implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public t(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0804wg c0804wgE = C0854yg.this.e();
            String str = this.a;
            String str2 = this.b;
            c0804wgE.getClass();
            C0517l3.a(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$u */
    public class u implements Runnable {
        public u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).a(C0854yg.this.h());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$v */
    public class v implements Runnable {
        public v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).sendEventsBuffer();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$w */
    public class w implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public w(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).a(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$x */
    public class x implements Runnable {
        public final /* synthetic */ String a;

        public x(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.a(C0854yg.this).b(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$y */
    public class y implements Runnable {
        public final /* synthetic */ Activity a;

        public y(Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.this.l.b(this.a, C0854yg.a(C0854yg.this));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yg$z */
    public class z implements Runnable {
        public final /* synthetic */ Activity a;

        public z(Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0854yg.this.l.a(this.a, C0854yg.a(C0854yg.this));
        }
    }

    public C0854yg(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(new C0804wg(), interfaceExecutorC0786vn, new Bg(), new Ag(), new X2());
    }

    public void a(@NonNull Context context, @NonNull YandexMetricaConfig yandexMetricaConfig) {
        this.j.a(context, yandexMetricaConfig);
        com.yandex.metrica.b bVarA = this.k.a(yandexMetricaConfig instanceof com.yandex.metrica.b ? (com.yandex.metrica.b) yandexMetricaConfig : new com.yandex.metrica.b(yandexMetricaConfig));
        cz3 cz3VarG = g();
        cz3VarG.getClass();
        cz3VarG.e.a(context);
        Boolean bool = bVarA.sessionsAutoTrackingEnabled;
        Boolean bool2 = Boolean.TRUE;
        if (bool == null) {
            bool = bool2;
        }
        if (bool.booleanValue()) {
            cz3VarG.d.a(true);
        }
        cz3VarG.a.getClass();
        C0517l3.a(context).b(bVarA);
        ((C0761un) d()).execute(new k(context, yandexMetricaConfig, bVarA));
        e().getClass();
        C0517l3.j();
    }

    public void c(@Nullable Activity activity) {
        a().a(null);
        this.j.getClass();
        g().getClass();
        ((C0761un) d()).execute(new y(activity));
    }

    public void d(@NonNull String str) {
        a().a(null);
        this.j.c(str);
        g().getClass();
        ((C0761un) d()).execute(new RunnableC0857c(str));
    }

    public void e(@NonNull String str) {
        a().a(null);
        this.j.a(str);
        ((C0761un) d()).execute(new g(str));
    }

    public void f(@Nullable String str) {
        this.j.getClass();
        g().getClass();
        ((C0761un) d()).execute(new m(str));
    }

    public void i() {
        a().a(null);
        this.j.getClass();
        g().getClass();
        ((C0761un) d()).execute(new v());
    }

    private C0854yg(@NonNull C0804wg c0804wg, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Bg bg, @NonNull Ag ag, @NonNull X2 x2) {
        this(c0804wg, interfaceExecutorC0786vn, bg, ag, new C0630pg(c0804wg), new C0754ug(c0804wg), x2, new cz3(c0804wg, x2), C0729tg.a(), Y.g().f(), Y.g().k(), Y.g().e());
    }

    public void b(@NonNull String str) {
        a().a(null);
        this.j.reportEvent(str);
        g().getClass();
        ((C0761un) d()).execute(new B(str));
    }

    @VisibleForTesting
    public C0854yg(@NonNull C0804wg c0804wg, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Bg bg, @NonNull Ag ag, @NonNull C0630pg c0630pg, @NonNull C0754ug c0754ug, @NonNull X2 x2, @NonNull cz3 cz3Var, @NonNull C0729tg c0729tg, @NonNull C0738u0 c0738u0, @NonNull I2 i2, @NonNull C0440i0 c0440i0) {
        super(c0804wg, interfaceExecutorC0786vn, c0630pg, x2, cz3Var, c0729tg, c0738u0, c0440i0);
        this.k = ag;
        this.j = bg;
        this.i = c0754ug;
        this.l = i2;
    }

    public void b(@NonNull String str, @Nullable String str2) {
        a().a(null);
        this.j.reportEvent(str, str2);
        g().getClass();
        ((C0761un) d()).execute(new C(str, str2));
    }

    public void c(@NonNull String str, @Nullable String str2) {
        a().a(null);
        if (this.j.f(str)) {
            g().getClass();
            ((C0761un) d()).execute(new w(str, str2));
        }
    }

    public void b(@NonNull Activity activity) {
        Intent intent = null;
        a().a(null);
        this.j.c(activity);
        g().getClass();
        if (activity != null) {
            try {
                intent = activity.getIntent();
            } catch (Throwable unused) {
            }
        }
        ((C0761un) d()).execute(new RunnableC0858d(intent));
    }

    public void c(@NonNull String str) {
        if (this.i.a().b() && this.j.g(str)) {
            g().getClass();
            ((C0761un) d()).execute(new x(str));
        }
    }

    public static C0714t1 c(C0854yg c0854yg) {
        c0854yg.e().getClass();
        return C0517l3.k().d();
    }

    public void a(@Nullable Activity activity) {
        a().a(null);
        this.j.getClass();
        g().getClass();
        ((C0761un) d()).execute(new z(activity));
    }

    public void b(@NonNull Context context, boolean z2) {
        this.j.b(context);
        g().e.a(context);
        ((C0761un) d()).execute(new l(z2));
    }

    public void a(@NonNull Application application) {
        a().a(null);
        this.j.a(application);
        cz3 cz3VarG = g();
        cz3VarG.c.a(application);
        C0837y.c cVarA = cz3VarG.d.a(false);
        ((C0761un) d()).execute(new A(cVarA));
    }

    public void a(@NonNull String str, @Nullable Map<String, Object> map) {
        a().a(null);
        this.j.reportEvent(str, map);
        g().getClass();
        List listA = U2.a((Map) map);
        ((C0761un) d()).execute(new D(str, listA));
    }

    public void a(@NonNull String str, @Nullable Throwable th) {
        a().a(null);
        this.j.reportError(str, th);
        g().getClass();
        if (th == null) {
            th = new S6();
            th.fillInStackTrace();
        }
        ((C0761un) d()).execute(new E(str, th));
    }

    public void a(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        a().a(null);
        this.j.reportError(str, str2, th);
        ((C0761un) d()).execute(new RunnableC0855a(str, str2, th));
    }

    public void a(@NonNull Throwable th) {
        a().a(null);
        this.j.reportUnhandledException(th);
        g().getClass();
        ((C0761un) d()).execute(new RunnableC0856b(th));
    }

    public void a(@NonNull String str) {
        a().a(null);
        this.j.e(str);
        g().getClass();
        ((C0761un) d()).execute(new RunnableC0859e(str));
    }

    public void a(@NonNull Intent intent) {
        a().a(null);
        this.j.a(intent);
        g().getClass();
        ((C0761un) d()).execute(new f(intent));
    }

    public void a(@Nullable Location location) {
        this.j.getClass();
        g().getClass();
        ((C0761un) d()).execute(new h(location));
    }

    public void a(boolean z2) {
        this.j.getClass();
        g().getClass();
        ((C0761un) d()).execute(new i(z2));
    }

    public void a(@NonNull Context context, boolean z2) {
        this.j.a(context);
        g().e.a(context);
        ((C0761un) d()).execute(new j(z2));
    }

    public void a(@NonNull UserProfile userProfile) {
        a().a(null);
        this.j.reportUserProfile(userProfile);
        g().getClass();
        ((C0761un) d()).execute(new n(userProfile));
    }

    public void a(@NonNull Revenue revenue) {
        a().a(null);
        this.j.reportRevenue(revenue);
        g().getClass();
        ((C0761un) d()).execute(new o(revenue));
    }

    public void a(@NonNull ECommerceEvent eCommerceEvent) {
        a().a(null);
        this.j.reportECommerce(eCommerceEvent);
        g().getClass();
        ((C0761un) d()).execute(new p(eCommerceEvent));
    }

    public void a(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        a().a(null);
        this.j.a(deferredDeeplinkParametersListener);
        g().getClass();
        ((C0761un) d()).execute(new q(deferredDeeplinkParametersListener));
    }

    public void a(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        a().a(null);
        this.j.a(deferredDeeplinkListener);
        g().getClass();
        ((C0761un) d()).execute(new r(deferredDeeplinkListener));
    }

    public void a(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        a().a(null);
        this.j.a(appMetricaDeviceIDListener);
        g().getClass();
        ((C0761un) d()).execute(new s(appMetricaDeviceIDListener));
    }

    @NonNull
    public IReporter a(@NonNull Context context, @NonNull String str) {
        this.j.a(context, str);
        b().a(context);
        return f().a(context, str);
    }

    public void a(@NonNull Context context, @NonNull ReporterConfig reporterConfig) {
        this.j.a(context, reporterConfig);
        com.yandex.metrica.a aVar = new com.yandex.metrica.a(reporterConfig);
        g().e.a(context);
        f().a(context, aVar);
    }

    public void a(@NonNull String str, @Nullable String str2) {
        this.j.d(str);
        g().getClass();
        ((C0761un) d()).execute(new t(str, str2));
    }

    public void a(@NonNull WebView webView) {
        a().a(null);
        this.j.a(webView);
        g().b.a(webView, this);
        ((C0761un) d()).execute(new u());
    }

    public static U0 a(C0854yg c0854yg) {
        c0854yg.e().getClass();
        return C0517l3.k().d().b();
    }
}
