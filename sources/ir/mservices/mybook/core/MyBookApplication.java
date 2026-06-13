package ir.mservices.mybook.core;

import android.app.ActivityManager;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.work.Configuration;
import com.yandex.metrica.YandexMetrica;
import com.yandex.metrica.YandexMetricaConfig;
import com.yandex.metrica.profile.Attribute;
import com.yandex.metrica.profile.UserProfile;
import defpackage.bl2;
import defpackage.c72;
import defpackage.cc1;
import defpackage.d92;
import defpackage.dg1;
import defpackage.ea2;
import defpackage.g1;
import defpackage.g60;
import defpackage.ji3;
import defpackage.jp;
import defpackage.ki3;
import defpackage.kx3;
import defpackage.ma0;
import defpackage.mb0;
import defpackage.n51;
import defpackage.n70;
import defpackage.o12;
import defpackage.oi3;
import defpackage.p12;
import defpackage.pa;
import defpackage.pk2;
import defpackage.pq0;
import defpackage.qk3;
import defpackage.qm2;
import defpackage.r2;
import defpackage.rm0;
import defpackage.rt0;
import defpackage.rx2;
import defpackage.sd0;
import defpackage.si3;
import defpackage.tw3;
import defpackage.w8;
import defpackage.wv2;
import defpackage.y31;
import defpackage.y71;
import io.adtrace.sdk.AdTrace;
import io.adtrace.sdk.AdTraceConfig;
import io.adtrace.sdk.LogLevel;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.widget.TextWidgetProvider;
import ir.taaghche.apiprovider.di.ApiUrl;
import ir.taaghche.core.app.TaaghcheBaseApplication;
import ir.taaghche.core.utils.StorageNotFoundException;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes.dex */
public class MyBookApplication extends cc1 implements qm2.a, dg1.b, Configuration.Provider {
    public static MyBookApplication o = null;
    public static volatile Handler p = null;
    public static boolean q = false;
    public static int r;
    public HiltWorkerFactory f;
    public oi3 g;
    public g60 h;
    public rm0 i;
    public pk2 j;
    public kx3 k;
    public rx2 l;
    public rt0 m;
    public final n70 n = new n70();

    public class a implements Callback<CoreUrlResponse> {
        public a() {
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
        }

        @Override // retrofit.Callback
        public final void success(CoreUrlResponse coreUrlResponse, Response response) {
            CoreUrlResponse coreUrlResponse2 = coreUrlResponse;
            if (coreUrlResponse2 != null) {
                w8 w8Var = MyBookApplication.this.g.d;
                ApiUrl apiUrl = (ApiUrl) new y71().c(new y71().h(coreUrlResponse2), ApiUrl.class);
                apiUrl.setHasValue(true);
                w8Var.getClass();
                c72 c72Var = w8Var.a;
                c72Var.getClass();
                c72Var.a = apiUrl;
                g60 g60Var = MyBookApplication.this.h;
                synchronized (g60Var) {
                    g60Var.a.edit().putString("PREFS_CORE_URL", new y71().h(coreUrlResponse2)).apply();
                }
            }
        }
    }

    public static /* synthetic */ void e(MyBookApplication myBookApplication, mb0 mb0Var) {
        myBookApplication.getClass();
        if (mb0Var.o()) {
            ea2.a(myBookApplication, mb0Var.n());
        }
    }

    public static /* synthetic */ void f(MyBookApplication myBookApplication) {
        myBookApplication.getClass();
        TextWidgetProvider.a(myBookApplication);
    }

    public static /* synthetic */ void g(final MyBookApplication myBookApplication, final mb0 mb0Var) {
        myBookApplication.getClass();
        mb0Var.n().setCreationDate(sd0.a(new Date()));
        myBookApplication.g.b().c(mb0Var.n(), new Runnable() { // from class: d62
            @Override // java.lang.Runnable
            public final void run() {
                MyBookApplication.e(this.a, mb0Var);
            }
        });
    }

    public static void k(Runnable runnable) {
        l(runnable, 0L);
    }

    public static void l(Runnable runnable, long j) {
        if (j == 0) {
            p.post(runnable);
        } else {
            p.postDelayed(runnable, j);
        }
    }

    @Override // dg1.b
    public final void K0(jp jpVar, int i) {
        if (jpVar == null) {
            return;
        }
        TextWidgetProvider.a(this);
    }

    @Override // qm2.a
    public final void a(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            final d92 d92Var = (d92) new y71().c(str, d92.class);
            ki3 ki3Var = new ki3();
            ki3Var.status = d92Var.getSystemNotification();
            ji3 ji3Var = new ji3();
            rx2 rx2Var = this.l;
            getApplicationContext();
            rx2Var.a(false, true, ji3Var, ki3Var);
            k(new Runnable() { // from class: e62
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.m.d(new mb0(d92Var, true));
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.work.Configuration.Provider
    @NonNull
    public final Configuration getWorkManagerConfiguration() {
        return new Configuration.Builder().setMinimumLoggingLevel(7).setWorkerFactory(this.f).build();
    }

    public final void h() {
        pa.c("MainActivity::activityOnCreateCalled");
    }

    public final void j() {
        if (wv2.m()) {
            this.g.a().g(new a());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m() {
        /*
            r3 = this;
            g60 r0 = r3.h
            g1 r0 = r0.d()
            g60 r1 = r3.h
            java.lang.String r1 = r1.i()
            boolean r1 = defpackage.ma0.m(r1)
            if (r1 != 0) goto L30
            com.auth0.android.jwt.JWT r1 = new com.auth0.android.jwt.JWT
            g60 r2 = r3.h
            java.lang.String r2 = r2.i()
            r1.<init>(r2)
            z30 r1 = r1.c()
            java.lang.String r2 = r1.asString()
            boolean r2 = defpackage.ma0.m(r2)
            if (r2 != 0) goto L30
            java.lang.String r1 = r1.asString()
            goto L32
        L30:
            java.lang.String r1 = ""
        L32:
            java.lang.String r2 = r0.phone
            boolean r2 = defpackage.ma0.m(r2)
            if (r2 == 0) goto L46
            int r2 = r0.id
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r0 = r0.email
            defpackage.pa.h(r2, r0, r1)
            goto L59
        L46:
            java.lang.String r2 = r0.email
            boolean r2 = defpackage.ma0.m(r2)
            if (r2 == 0) goto L59
            int r2 = r0.id
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r0 = r0.phone
            defpackage.pa.h(r2, r0, r1)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.mybook.core.MyBookApplication.m():void");
    }

    @Override // defpackage.cc1, android.app.Application
    public final void onCreate() {
        String str;
        int i;
        String packageName = getPackageName();
        int iMyPid = Process.myPid();
        Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) getSystemService("activity")).getRunningAppProcesses().iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next.pid == iMyPid) {
                str = next.processName;
                break;
            }
        }
        if (packageName.equals(str)) {
            o = this;
            p = new Handler(getApplicationContext().getMainLooper());
            Thread.setDefaultUncaughtExceptionHandler(new si3(this, Thread.getDefaultUncaughtExceptionHandler()));
            pa.b(this);
            pa.a();
            b();
            super.onCreate();
            this.n.b(this.m.b(mb0.class).a(new y31() { // from class: b62
                @Override // defpackage.y31
                public final Object invoke(Object obj) {
                    MyBookApplication.g(this.a, (mb0) obj);
                    return null;
                }
            }));
            this.n.b(this.m.c(pq0.class).a(new y31() { // from class: a62
                @Override // defpackage.y31
                public final Object invoke(Object obj) {
                    MyBookApplication.f(this.a);
                    return null;
                }
            }));
            this.n.b(this.m.b(mb0.class).a(new y31() { // from class: c62
                @Override // defpackage.y31
                public final Object invoke(Object obj) {
                    MyBookApplication.o.j();
                    return null;
                }
            }));
            wv2.k(getApplicationContext(), this.g);
            m();
            ma0.i(this, this.h.f(), TaaghcheBaseApplication.b, TaaghcheBaseApplication.c);
            if (this.h.d().id != -1) {
                StringBuilder sbA = p12.a("UserId:");
                sbA.append(this.h.d().id);
                pa.g(sbA.toString());
            } else {
                StringBuilder sbA2 = p12.a("AndroidId:");
                sbA2.append(TaaghcheBaseApplication.a);
                pa.g(sbA2.toString());
            }
            si3.d(this.h);
            si3.c(getApplicationContext());
            this.k.a(getApplicationContext());
            int iB = this.j.b();
            try {
                i = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                pa.d(e);
                pa.i(e);
                Log.getStackTraceString(e);
                i = 0;
            }
            if (iB < i) {
                this.h.v("");
                try {
                    this.h.b();
                    if (this.i.f(this.h.k()) != null) {
                        this.i.r(this.h.k());
                    }
                    new File(this.i.j()).delete();
                } catch (StorageNotFoundException e2) {
                    pa.d(e2);
                    pa.i(e2);
                }
                boolean z = iB > 0;
                q = z;
                r = iB;
                if (z) {
                    this.j.l();
                }
                this.j.j(16);
                if (iB != 0) {
                    if (wv2.l()) {
                        g1 g1VarD = this.h.d();
                        g1VarD.hasNickname = true;
                        this.h.p(g1VarD);
                    }
                    if (iB <= 502) {
                        this.g.c().c(this);
                        if (wv2.l()) {
                            this.h.d();
                        }
                    }
                    if (iB <= 511) {
                        this.g.c().a();
                    }
                    if (iB <= 514) {
                        this.g.c().d(this);
                    }
                    if (iB <= 635) {
                        this.h.getClass();
                        getApplicationContext().getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0).edit().putBoolean("PREFS_ACCOUNT_IS_VERIFIED", false).apply();
                    }
                    if (iB <= 645) {
                        this.h.getClass();
                        getApplicationContext().getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0).edit().putInt("PREFS_ACCOUNT_NEWSLETTER_UNREAD_COUNT", 0).apply();
                    }
                    if (iB <= 660) {
                        this.h.getClass();
                        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
                        sharedPreferences.edit().putString("PREFS_SUBSCRIPTION_EXPIRATION_DATE", "").apply();
                        sharedPreferences.edit().putLong("PREFS_SUBSCRIPTION_REMAINING_TIME", 0L).apply();
                    }
                }
                this.j.g(i);
            }
            ArrayList<Integer> arrayList = rm0.h;
            wv2.n(this);
            j();
            AdTraceConfig adTraceConfig = new AdTraceConfig(this, "a0gch6j2y8vh", AdTraceConfig.ENVIRONMENT_PRODUCTION, true);
            adTraceConfig.setLogLevel(LogLevel.SUPRESS);
            AdTrace.enableLocation(true);
            adTraceConfig.setSendInBackground(true);
            adTraceConfig.enableSendInstalledApps(false);
            AdTrace.onCreate(adTraceConfig);
            registerActivityLifecycleCallbacks(new r2());
            if (!this.h.l()) {
                this.h.w();
                this.g.b().d();
            }
            tw3.a(this, this.h, new n51());
            if (wv2.l()) {
                tw3.b(o12.a(new StringBuilder(), this.h.d().id, ""), this.h.d().email);
            } else {
                tw3.c();
            }
            YandexMetrica.activate(getApplicationContext(), YandexMetricaConfig.newConfigBuilder("ffec279d-b7e6-47f1-9b6a-131686c52b08").withLocationTracking(false).build());
            YandexMetrica.enableActivityAutoTracking(this);
            if (wv2.l()) {
                g1 g1VarD2 = this.h.d();
                UserProfile.Builder builderApply = UserProfile.newBuilder().apply(Attribute.name().withValue(g1VarD2.nickname));
                if (!ma0.m(g1VarD2.email)) {
                    builderApply.apply(Attribute.customString("email").withValue(g1VarD2.email));
                }
                if (!ma0.m(g1VarD2.phone)) {
                    builderApply.apply(Attribute.customString("phone").withValue(g1VarD2.phone));
                }
                if (!ma0.m(g1VarD2.nickname)) {
                    builderApply.apply(Attribute.customString("nickname").withValue(g1VarD2.nickname));
                }
                if (!ma0.m(g1VarD2.profileImageUri)) {
                    builderApply.apply(Attribute.customString("profileImageUri").withValue(g1VarD2.profileImageUri));
                }
                builderApply.apply(Attribute.customNumber("credit").withValue(g1VarD2.credit));
                builderApply.apply(Attribute.customNumber("subscriptionRemainingTime").withValue(g1VarD2.subscriptionRemainingTime));
                builderApply.apply(Attribute.customBoolean("hasPassword").withValue(g1VarD2.hasPassword));
                builderApply.apply(Attribute.customBoolean("hasNickname").withValue(g1VarD2.hasNickname));
                builderApply.apply(Attribute.customBoolean("isVerified").withValue(g1VarD2.isVerified));
                YandexMetrica.setUserProfileID(g1VarD2.id + "");
                YandexMetrica.reportUserProfile(builderApply.build());
            }
            qm2.a().b(this);
            this.g.b().b(this);
            TextWidgetProvider.a(this);
        }
    }

    @Override // ir.taaghche.core.app.TaaghcheBaseApplication, android.app.Application
    public final void onTerminate() {
        this.n.a();
        this.g.b().a(this);
        bl2.j(qk3.c());
        super.onTerminate();
    }
}
