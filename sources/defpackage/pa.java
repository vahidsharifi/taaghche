package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.microsoft.appcenter.crashes.Crashes;
import com.webengage.sdk.android.WebEngage;
import com.yandex.metrica.YandexMetrica;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.ecommerce.ECommerceScreen;

/* JADX INFO: loaded from: classes.dex */
public final class pa {
    public static ma a = null;
    public static boolean b = false;
    public static boolean c = false;
    public static l d;
    public static FirebaseAnalytics e;

    public static void a() {
        c = true;
        d = new l();
        c("CrashlyticsHelper:init");
    }

    public static void b(Context context) {
        FirebaseApp.initializeApp(context);
        if (e == null) {
            e = FirebaseAnalytics.getInstance(context);
        }
        FirebaseAnalytics firebaseAnalytics = e;
        if (l.g == null) {
            l.g = new g51(firebaseAnalytics);
        }
        if (bl2.a == null) {
            bl2.a = new dl2(firebaseAnalytics);
        }
        if (ic.a == null) {
            ic.a = new y23(firebaseAnalytics);
        }
        if (l80.a == null) {
            l80.a = new io(firebaseAnalytics);
        }
        if (da.e == null) {
            da.e = new xm(firebaseAnalytics);
        }
        if (y53.e == null) {
            y53.e = new gi1(firebaseAnalytics);
        }
        if (ic.b == null) {
            ic.b = new kr1(firebaseAnalytics);
        }
        if (nu.e == null) {
            nu.e = new bp2(firebaseAnalytics);
        }
        if (ug1.a == null) {
            ug1.a = new gh2(firebaseAnalytics);
        }
        if (kx0.f == null) {
            kx0.f = new bp2(firebaseAnalytics);
        }
        if (je0.b == null) {
            je0.b = new ks2(firebaseAnalytics);
        }
        if (t81.b == null) {
            t81.b = new cp0(firebaseAnalytics);
        }
    }

    public static void c(String str) {
        if (c) {
            d.getClass();
            FirebaseCrashlytics.getInstance().log(str);
        }
    }

    public static void d(Throwable th) {
        if (c) {
            d.getClass();
            FirebaseCrashlytics.getInstance().recordException(th);
        }
    }

    public static void e(Activity activity, String str, String str2) {
        FirebaseAnalytics firebaseAnalytics = e;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.setCurrentScreen(activity, str, str2);
        }
        WebEngage.get().analytics().screenNavigated(str);
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            YandexMetrica.reportECommerce(ECommerceEvent.showScreenEvent(new ECommerceScreen().setName(str)));
        } catch (Exception unused) {
        }
    }

    public static void f(int i) {
        FirebaseAnalytics firebaseAnalytics = e;
        if (firebaseAnalytics != null) {
            if (i == -1) {
                firebaseAnalytics.setUserId(null);
            } else {
                firebaseAnalytics.setUserId(String.valueOf(i));
            }
            String strValueOf = String.valueOf(i);
            if (c) {
                d.getClass();
                FirebaseCrashlytics.getInstance().setUserId(strValueOf);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void g(java.lang.String r8) {
        /*
            boolean r0 = defpackage.pa.b
            if (r0 == 0) goto L7f
            ma r0 = defpackage.pa.a
            r0.getClass()
            la r0 = defpackage.la.c()
            monitor-enter(r0)
            boolean r1 = r0.e     // Catch: java.lang.Throwable -> L7c
            if (r1 != 0) goto L15
            monitor-exit(r0)
            goto L7f
        L15:
            java.lang.String r1 = r0.c     // Catch: java.lang.Throwable -> L7c
            if (r1 != 0) goto L1f
            java.lang.String r2 = r0.d     // Catch: java.lang.Throwable -> L7c
            if (r2 != 0) goto L1f
            monitor-exit(r0)
            goto L7f
        L1f:
            if (r8 == 0) goto L73
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L34
            int r1 = r8.length()     // Catch: java.lang.Throwable -> L7c
            r4 = 256(0x100, float:3.59E-43)
            if (r1 <= r4) goto L2f
            r1 = 0
            goto L30
        L2f:
            r1 = 1
        L30:
            if (r1 != 0) goto L34
            monitor-exit(r0)
            goto L7f
        L34:
            java.lang.String r1 = r0.d     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L73
            boolean r1 = r8.isEmpty()     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L3f
            goto L6f
        L3f:
            java.lang.String r1 = ":"
            int r4 = r8.indexOf(r1)     // Catch: java.lang.Throwable -> L7c
            if (r4 < 0) goto L6e
            java.lang.String r5 = r8.substring(r2, r4)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r6 = "c"
            boolean r7 = r5.equals(r6)     // Catch: java.lang.Throwable -> L7c
            if (r7 != 0) goto L66
            r4 = 4
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L7c
            r4[r2] = r6     // Catch: java.lang.Throwable -> L7c
            r4[r3] = r1     // Catch: java.lang.Throwable -> L7c
            r3 = 2
            r4[r3] = r5     // Catch: java.lang.Throwable -> L7c
            r3 = 3
            r4[r3] = r1     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = "userId prefix must be '%s%s', '%s%s' is not supported."
            java.lang.String.format(r1, r4)     // Catch: java.lang.Throwable -> L7c
            goto L6f
        L66:
            int r1 = r8.length()     // Catch: java.lang.Throwable -> L7c
            int r1 = r1 - r3
            if (r4 != r1) goto L6e
            goto L6f
        L6e:
            r2 = 1
        L6f:
            if (r2 != 0) goto L73
            monitor-exit(r0)
            goto L7f
        L73:
            js3 r1 = defpackage.js3.a()     // Catch: java.lang.Throwable -> L7c
            r1.c(r8)     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r0)
            goto L7f
        L7c:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa.g(java.lang.String):void");
    }

    public static void h(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("USER_INFO_ID", str);
        bundle.putString("USER_INFO_PHONE", str2);
        bundle.putString("USER_INFO_NAME", str3);
        if (c) {
            d.getClass();
            FirebaseCrashlytics.getInstance().setCustomKey("UserId", bundle.getString("USER_INFO_ID", "-1"));
            FirebaseCrashlytics.getInstance().setCustomKey("UserEmail", bundle.getString("USER_INFO_PHONE"));
            FirebaseCrashlytics.getInstance().setCustomKey("UserName", bundle.getString("USER_INFO_NAME"));
        }
    }

    public static void i(Throwable th) {
        if (b) {
            a.getClass();
            Crashes.x(th, null, null);
        }
    }
}
