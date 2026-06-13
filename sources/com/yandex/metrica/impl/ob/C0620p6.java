package com.yandex.metrica.impl.ob;

import android.os.SystemClock;
import android.text.TextUtils;
import defpackage.p12;
import defpackage.s31;
import defpackage.ui1;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0620p6 {
    private final C0369f4 a;
    private final InterfaceC0819x6 b;
    private final C0669r6 c;
    private long d;
    private long e;
    private AtomicLong f;
    private boolean g;
    private volatile a h;
    private long i;
    private long j;
    private Qm k;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p6$a */
    public static class a {
        private final String a;
        private final String b;
        private final String c;
        private final String d;
        private final String e;
        private final int f;
        private final int g;

        public a(JSONObject jSONObject) {
            this.a = jSONObject.optString("analyticsSdkVersionName", null);
            this.b = jSONObject.optString("kitBuildNumber", null);
            this.c = jSONObject.optString("appVer", null);
            this.d = jSONObject.optString("appBuild", null);
            this.e = jSONObject.optString("osVer", null);
            this.f = jSONObject.optInt("osApiLev", -1);
            this.g = jSONObject.optInt("attribution_id", 0);
        }

        public boolean a(C0556mh c0556mh) {
            c0556mh.getClass();
            return TextUtils.equals("5.0.1", this.a) && TextUtils.equals("45001730", this.b) && TextUtils.equals(c0556mh.f(), this.c) && TextUtils.equals(c0556mh.b(), this.d) && TextUtils.equals(c0556mh.p(), this.e) && this.f == c0556mh.o() && this.g == c0556mh.D();
        }

        public String toString() {
            StringBuilder sbA = p12.a("SessionRequestParams{mKitVersionName='");
            s31.b(sbA, this.a, '\'', ", mKitBuildNumber='");
            s31.b(sbA, this.b, '\'', ", mAppVersion='");
            s31.b(sbA, this.c, '\'', ", mAppBuild='");
            s31.b(sbA, this.d, '\'', ", mOsVersion='");
            s31.b(sbA, this.e, '\'', ", mApiLevel=");
            sbA.append(this.f);
            sbA.append(", mAttributionId=");
            return ui1.a(sbA, this.g, '}');
        }
    }

    public C0620p6(C0369f4 c0369f4, InterfaceC0819x6 interfaceC0819x6, C0669r6 c0669r6, Qm qm) {
        this.a = c0369f4;
        this.b = interfaceC0819x6;
        this.c = c0669r6;
        this.k = qm;
        g();
    }

    private void g() {
        C0669r6 c0669r6 = this.c;
        this.k.getClass();
        this.e = c0669r6.a(SystemClock.elapsedRealtime());
        this.d = this.c.c(-1L);
        this.f = new AtomicLong(this.c.b(0L));
        this.g = this.c.a(true);
        long jE = this.c.e(0L);
        this.i = jE;
        this.j = this.c.d(jE - this.e);
    }

    public long a(long j) {
        InterfaceC0819x6 interfaceC0819x6 = this.b;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(j - this.e);
        this.j = seconds;
        ((C0844y6) interfaceC0819x6).b(seconds);
        return this.j;
    }

    public long b() {
        return Math.max(this.i - TimeUnit.MILLISECONDS.toSeconds(this.e), this.j);
    }

    public long c() {
        return this.d;
    }

    public long d() {
        return this.j;
    }

    public long e() {
        long andIncrement = this.f.getAndIncrement();
        ((C0844y6) this.b).c(this.f.get()).b();
        return andIncrement;
    }

    public EnumC0874z6 f() {
        return this.c.a();
    }

    public boolean h() {
        return this.g && this.d > 0;
    }

    public synchronized void i() {
        ((C0844y6) this.b).a();
        this.h = null;
    }

    public String toString() {
        StringBuilder sbA = p12.a("Session{mId=");
        sbA.append(this.d);
        sbA.append(", mInitTime=");
        sbA.append(this.e);
        sbA.append(", mCurrentReportId=");
        sbA.append(this.f);
        sbA.append(", mSessionRequestParams=");
        sbA.append(this.h);
        sbA.append(", mSleepStartSeconds=");
        sbA.append(this.i);
        sbA.append('}');
        return sbA.toString();
    }

    public boolean b(long j) {
        boolean z = this.d >= 0;
        boolean zA = a();
        this.k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.i;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return z && zA && ((((timeUnit.toSeconds(jElapsedRealtime) > j2 ? 1 : (timeUnit.toSeconds(jElapsedRealtime) == j2 ? 0 : -1)) < 0) || ((timeUnit.toSeconds(j) - j2) > ((long) this.c.a(this.a.m().O())) ? 1 : ((timeUnit.toSeconds(j) - j2) == ((long) this.c.a(this.a.m().O())) ? 0 : -1)) >= 0 || (timeUnit.toSeconds(j - this.e) > C0694s6.b ? 1 : (timeUnit.toSeconds(j - this.e) == C0694s6.b ? 0 : -1)) >= 0) ^ true);
    }

    public void c(long j) {
        InterfaceC0819x6 interfaceC0819x6 = this.b;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(j);
        this.i = seconds;
        ((C0844y6) interfaceC0819x6).e(seconds).b();
    }

    public void a(boolean z) {
        if (this.g != z) {
            this.g = z;
            ((C0844y6) this.b).a(z).b();
        }
    }

    private boolean a() {
        if (this.h == null) {
            synchronized (this) {
                if (this.h == null) {
                    try {
                        String asString = this.a.i().a(this.d, this.c.a()).getAsString("report_request_parameters");
                        if (!TextUtils.isEmpty(asString)) {
                            this.h = new a(new JSONObject(asString));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        a aVar = this.h;
        if (aVar != null) {
            return aVar.a(this.a.m());
        }
        return false;
    }
}
