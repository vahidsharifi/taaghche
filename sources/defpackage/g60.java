package defpackage;

import android.app.Application;
import android.content.SharedPreferences;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;
import ir.taaghche.native_libs.epub_engine.Epub;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g60 {
    public final SharedPreferences a;
    public final Application b;
    public final Map<String, Object> c;
    public final rt0 d;

    public g60(Application application, rt0 rt0Var) {
        this.b = application;
        this.d = rt0Var;
        SharedPreferences sharedPreferences = application.getApplicationContext().getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        this.a = sharedPreferences;
        HashMap map = new HashMap();
        this.c = map;
        map.putAll(sharedPreferences.getAll());
        Object obj = map.get("PREFS_LAST_NOTIF_ID");
        if (obj instanceof Integer) {
            map.put("PREFS_LAST_NOTIF_ID", Long.valueOf(Long.parseLong(obj + "")));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public final synchronized boolean a() {
        Boolean bool;
        bool = (Boolean) this.c.get(li3.PREFS_CHECK_IN_PARAMS);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public final synchronized void b() {
        this.a.edit().remove("PREFS_UPDATE_APK_DID").apply();
        this.c.remove("PREFS_UPDATE_APK_DID");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void c(g1 g1Var, boolean z) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        if (!z) {
            editorEdit.putLong("PREFS_ACCOUNT_POINTS", g1Var.points);
            this.c.put("PREFS_ACCOUNT_POINTS", Long.valueOf(g1Var.points));
        }
        editorEdit.putInt("PREFS_ACCOUNT_ID", g1Var.id).putString("PREFS_ACCOUNT_MAIL", g1Var.email).putString("PREFS_ACCOUNT_PHONE", g1Var.phone).putString("PREFS_ACCOUNT_NICKNAME", g1Var.nickname).putBoolean("PREFS_ACCOUNT_HAS_PASSWORD", g1Var.hasPassword).putInt("PREFS_ACCOUNT_CREDIT", g1Var.credit).putBoolean("PREFS_ACCOUNT_IS_VERIFIED", g1Var.isVerified).putString("PREFS_ACCOUNT_PROFILE_IMAGE_URI", g1Var.profileImageUri).putInt("PREFS_ACCOUNT_NEWSLETTER_UNREAD_COUNT", g1Var.newsletterUnreadCount).putLong("PREFS_SUBSCRIPTION_REMAINING_TIME", g1Var.subscriptionRemainingTime).putBoolean("PREF_HASE_NICKNAME", g1Var.hasNickname).apply();
        this.c.put("PREFS_ACCOUNT_ID", Integer.valueOf(g1Var.id));
        this.c.put("PREFS_ACCOUNT_MAIL", g1Var.email);
        this.c.put("PREFS_ACCOUNT_PHONE", g1Var.phone);
        this.c.put("PREFS_ACCOUNT_NICKNAME", g1Var.nickname);
        this.c.put("PREFS_ACCOUNT_HAS_PASSWORD", Boolean.valueOf(g1Var.hasPassword));
        this.c.put("PREFS_ACCOUNT_CREDIT", Integer.valueOf(g1Var.credit));
        this.c.put("PREFS_ACCOUNT_PROFILE_IMAGE_URI", g1Var.profileImageUri);
        this.c.put("PREFS_ACCOUNT_IS_VERIFIED", Boolean.valueOf(g1Var.isVerified));
        this.c.put("PREFS_ACCOUNT_NEWSLETTER_UNREAD_COUNT", Integer.valueOf(g1Var.newsletterUnreadCount));
        this.c.put("PREFS_SUBSCRIPTION_REMAINING_TIME", Long.valueOf(g1Var.subscriptionRemainingTime));
        this.c.put("PREF_HASE_NICKNAME", Boolean.valueOf(g1Var.hasNickname));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v34, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v43, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v45, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public final synchronized g1 d() {
        return new g1((Integer) this.c.get("PREFS_ACCOUNT_ID"), (String) this.c.get("PREFS_ACCOUNT_MAIL"), (String) this.c.get("PREFS_ACCOUNT_PHONE"), (String) this.c.get("PREFS_ACCOUNT_NICKNAME"), this.c.get("PREFS_ACCOUNT_HAS_PASSWORD") == null ? false : ((Boolean) this.c.get("PREFS_ACCOUNT_HAS_PASSWORD")).booleanValue(), (Integer) this.c.get("PREFS_ACCOUNT_CREDIT"), (String) this.c.get("PREFS_ACCOUNT_PROFILE_IMAGE_URI"), (String) this.c.get("PREFS_ACCOUNT_LIBRARY_VERSION_STR"), this.c.get("PREFS_ACCOUNT_IS_VERIFIED") == null ? false : ((Boolean) this.c.get("PREFS_ACCOUNT_IS_VERIFIED")).booleanValue(), this.c.get("PREFS_ACCOUNT_NEWSLETTER_UNREAD_COUNT") == null ? 0 : ((Integer) this.c.get("PREFS_ACCOUNT_NEWSLETTER_UNREAD_COUNT")).intValue(), this.c.get("PREFS_SUBSCRIPTION_REMAINING_TIME") == null ? 0L : ((Long) this.c.get("PREFS_SUBSCRIPTION_REMAINING_TIME")).longValue(), this.c.get("PREF_HASE_NICKNAME") == null ? false : ((Boolean) this.c.get("PREF_HASE_NICKNAME")).booleanValue(), this.c.get("PREFS_ACCOUNT_POINTS") != null ? ((Long) this.c.get("PREFS_ACCOUNT_POINTS")).longValue() : 0L);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public final synchronized int e() {
        Integer num;
        num = (Integer) this.c.get("PREFS_ACCOUNT_ID");
        return num == null ? -1 : num.intValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public final synchronized String f() {
        String str;
        str = (String) this.c.get(li3.PREFS_APP_CENTER_KEY);
        if (str == null) {
            str = li3.DEFAULT_APP_CENTER_KEY;
        }
        return str;
    }

    public final synchronized CoreUrlResponse g() {
        String string = this.a.getString("PREFS_CORE_URL", null);
        if (string == null) {
            return new CoreUrlResponse();
        }
        return (CoreUrlResponse) new y71().c(string, CoreUrlResponse.class);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public final synchronized long h() {
        Long l;
        l = (Long) this.c.get("PREFS_LAST_NOTIF_ID");
        if (l == null) {
            l = 0L;
        }
        l2.c(l);
        return l.longValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public final synchronized String i() {
        return (String) this.c.get("PREFS_SESSION");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public final synchronized String j() {
        String str = (String) this.c.get("PREFS_TRACKING_DATA");
        if (str == null) {
            return "160";
        }
        return "160" + str;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public final synchronized int k() {
        Integer num;
        num = (Integer) this.c.get("PREFS_UPDATE_APK_DID");
        if (num == null) {
            num = -1;
        }
        return num.intValue();
    }

    public final synchronized boolean l() {
        return this.a.getBoolean("PREFS_UPDATE_BATCH_NOTIF", true);
    }

    public final synchronized void m(g1 g1Var) {
        n(g1Var, false);
    }

    public final synchronized void n(g1 g1Var, boolean z) {
        if (g1Var == null) {
            return;
        }
        g1Var.subscriptionRemainingTime = d().subscriptionRemainingTime;
        q(g1Var, z);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized void o(fh3 fh3Var) {
        if (fh3Var == null) {
            return;
        }
        if (d().hasValidAccountId()) {
            this.a.edit().putString("PREFS_SUBSCRIPTION_EXPIRATION_DATE", fh3Var.expirationDate).apply();
            this.c.put("PREFS_SUBSCRIPTION_EXPIRATION_DATE", fh3Var.expirationDate);
            this.a.edit().putLong("PREFS_SUBSCRIPTION_REMAINING_TIME", fh3Var.subscriptionRemainingSeconds).apply();
            this.c.put("PREFS_SUBSCRIPTION_REMAINING_TIME", Long.valueOf(fh3Var.subscriptionRemainingSeconds));
            if (!ma0.m(fh3Var.indexData)) {
                try {
                    wv2.o(wv2.h(this.b), fh3Var.indexData);
                    String strG = wv2.g(this.b);
                    String strI = wv2.i(this.b);
                    Epub epub = Epub.d;
                    Epub.aea(Epub.class, strG, strI);
                } catch (Exception e) {
                    pa.d(e);
                    pa.i(e);
                    e.printStackTrace();
                }
            }
        }
    }

    public final synchronized void p(g1 g1Var) {
        q(g1Var, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0061 A[Catch: all -> 0x00ad, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x000c, B:28:0x005c, B:30:0x0061, B:32:0x0079, B:34:0x0081, B:36:0x00a1, B:11:0x0021, B:13:0x002b, B:15:0x0035, B:17:0x003f, B:19:0x0049, B:21:0x004f), top: B:42:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void q(defpackage.g1 r7, boolean r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            if (r7 != 0) goto Lc
            g1 r7 = defpackage.g1.LoggedOutState()     // Catch: java.lang.Throwable -> Lad
            r6.q(r7, r8)     // Catch: java.lang.Throwable -> Lad
            goto Lab
        Lc:
            g1 r0 = r6.d()     // Catch: java.lang.Throwable -> Lad
            int r1 = r0.id     // Catch: java.lang.Throwable -> Lad
            int r2 = r7.id     // Catch: java.lang.Throwable -> Lad
            r3 = -1
            r4 = 1
            r5 = 0
            if (r1 == r2) goto L21
            if (r1 != r3) goto L1d
            r1 = 0
            goto L5a
        L1d:
            if (r2 != r3) goto L58
            r1 = 0
            goto L5c
        L21:
            java.lang.String r1 = r7.email     // Catch: java.lang.Throwable -> Lad
            java.lang.String r2 = r0.email     // Catch: java.lang.Throwable -> Lad
            boolean r1 = defpackage.ma0.k(r1, r2)     // Catch: java.lang.Throwable -> Lad
            if (r1 == 0) goto L58
            java.lang.String r1 = r7.phone     // Catch: java.lang.Throwable -> Lad
            java.lang.String r2 = r0.phone     // Catch: java.lang.Throwable -> Lad
            boolean r1 = defpackage.ma0.k(r1, r2)     // Catch: java.lang.Throwable -> Lad
            if (r1 == 0) goto L58
            java.lang.String r1 = r7.nickname     // Catch: java.lang.Throwable -> Lad
            java.lang.String r2 = r0.nickname     // Catch: java.lang.Throwable -> Lad
            boolean r1 = defpackage.ma0.k(r1, r2)     // Catch: java.lang.Throwable -> Lad
            if (r1 == 0) goto L58
            java.lang.String r1 = r7.profileImageUri     // Catch: java.lang.Throwable -> Lad
            java.lang.String r2 = r0.profileImageUri     // Catch: java.lang.Throwable -> Lad
            boolean r1 = defpackage.ma0.k(r1, r2)     // Catch: java.lang.Throwable -> Lad
            if (r1 == 0) goto L58
            boolean r1 = r7.isVerified     // Catch: java.lang.Throwable -> Lad
            boolean r2 = r0.isVerified     // Catch: java.lang.Throwable -> Lad
            if (r1 != r2) goto L58
            int r1 = r7.credit     // Catch: java.lang.Throwable -> Lad
            int r2 = r0.credit     // Catch: java.lang.Throwable -> Lad
            if (r1 == r2) goto L56
            goto L58
        L56:
            r1 = 0
            goto L59
        L58:
            r1 = 1
        L59:
            r4 = 0
        L5a:
            r5 = r4
            r4 = 0
        L5c:
            r6.c(r7, r8)     // Catch: java.lang.Throwable -> Lad
            if (r5 == 0) goto L7f
            android.content.SharedPreferences r8 = r6.a     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = "PREFS_LAST_LOGGED_IN_ACCOUNT"
            int r8 = r8.getInt(r0, r3)     // Catch: java.lang.Throwable -> Lad
            rt0 r0 = r6.d     // Catch: java.lang.Throwable -> Lad
            qv1 r1 = new qv1     // Catch: java.lang.Throwable -> Lad
            int r2 = r7.id     // Catch: java.lang.Throwable -> Lad
            r1.<init>(r2, r8)     // Catch: java.lang.Throwable -> Lad
            r0.d(r1)     // Catch: java.lang.Throwable -> Lad
            int r7 = r7.id     // Catch: java.lang.Throwable -> Lad
            if (r7 == r8) goto Lab
            java.lang.String r7 = ""
            r6.r(r7)     // Catch: java.lang.Throwable -> Lad
            goto Lab
        L7f:
            if (r4 == 0) goto L9f
            android.content.SharedPreferences r7 = r6.a     // Catch: java.lang.Throwable -> Lad
            android.content.SharedPreferences$Editor r7 = r7.edit()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r8 = "PREFS_LAST_LOGGED_IN_ACCOUNT"
            int r1 = r0.id     // Catch: java.lang.Throwable -> Lad
            android.content.SharedPreferences$Editor r7 = r7.putInt(r8, r1)     // Catch: java.lang.Throwable -> Lad
            r7.apply()     // Catch: java.lang.Throwable -> Lad
            rt0 r7 = r6.d     // Catch: java.lang.Throwable -> Lad
            rv1 r8 = new rv1     // Catch: java.lang.Throwable -> Lad
            int r0 = r0.id     // Catch: java.lang.Throwable -> Lad
            r8.<init>(r0)     // Catch: java.lang.Throwable -> Lad
            r7.d(r8)     // Catch: java.lang.Throwable -> Lad
            goto Lab
        L9f:
            if (r1 == 0) goto Lab
            rt0 r7 = r6.d     // Catch: java.lang.Throwable -> Lad
            ry r8 = new ry     // Catch: java.lang.Throwable -> Lad
            r8.<init>()     // Catch: java.lang.Throwable -> Lad
            r7.d(r8)     // Catch: java.lang.Throwable -> Lad
        Lab:
            monitor-exit(r6)
            return
        Lad:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g60.q(g1, boolean):void");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized void r(String str) {
        this.a.edit().putString("PREFS_ACCOUNT_LIBRARY_VERSION_STR", str).apply();
        this.c.put("PREFS_ACCOUNT_LIBRARY_VERSION_STR", str);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized boolean s(String str, long j) {
        Long l = (Long) this.c.get("PREFS_SESSION_TIMESTAMP");
        if (l == null) {
            l = 0L;
        }
        if (l.longValue() > j && str != null) {
            return false;
        }
        this.a.edit().putString("PREFS_SESSION", str).putLong("PREFS_SESSION_TIMESTAMP", j).apply();
        this.c.put("PREFS_SESSION", str);
        this.c.put("PREFS_SESSION_TIMESTAMP", Long.valueOf(j));
        return true;
    }

    public final synchronized void t(boolean z) {
        this.a.edit().putBoolean("PREFS_SUBSCRIPTION_LOGIN_FLAG", z).apply();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized void u(li3 li3Var) {
        String strH = new y71().h(new h5(li3Var.analyticsKey, li3Var.analyticsRate));
        String strH2 = new y71().h(new h5(li3Var.ecommerceAnalyticsKey, li3Var.ecommerceAnalyticsRate));
        this.a.edit().putString(li3.PREFS_SUPPORT_PHONE, li3Var.supportPhone).putString(li3.PREFS_HOCKEYAPP_KEY, li3Var.hockeyAppKey).putString(li3.PREFS_APP_CENTER_KEY, li3Var.appCenterKey).putString(li3.PREFS_ANALYTICS_PARAMS, strH).putString(li3.PREFS_ECOMMERCE_ANALYTICS_PARAMS, strH2).putLong(li3.PREFS_keepUpdateIntervalMinutes_PARAMS, li3Var.keepUpdateIntervalMinutes).putBoolean(li3.PREFS_SEND_GA_USER_ID_PARAMS, li3Var.sendGaUserId).putBoolean(li3.PREFS_CHECK_MOCK_PARAMS, li3Var.checkMockLocation).putBoolean(li3.PREFS_CHECK_IN_PARAMS, li3Var.checkInEnabled).apply();
        this.c.put(li3.PREFS_SUPPORT_PHONE, li3Var.supportPhone);
        this.c.put(li3.PREFS_HOCKEYAPP_KEY, li3Var.hockeyAppKey);
        this.c.put(li3.PREFS_APP_CENTER_KEY, li3Var.appCenterKey);
        this.c.put(li3.PREFS_ANALYTICS_PARAMS, strH);
        this.c.put(li3.PREFS_ECOMMERCE_ANALYTICS_PARAMS, strH2);
        this.c.put(li3.PREFS_keepUpdateIntervalMinutes_PARAMS, Integer.valueOf(li3Var.keepUpdateIntervalMinutes));
        this.c.put(li3.PREFS_SEND_GA_USER_ID_PARAMS, Boolean.valueOf(li3Var.sendGaUserId));
        this.c.put(li3.PREFS_CHECK_MOCK_PARAMS, Boolean.valueOf(li3Var.checkMockLocation));
        this.c.put(li3.PREFS_CHECK_IN_PARAMS, Boolean.valueOf(li3Var.checkInEnabled));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized void v(String str) {
        this.a.edit().putString("PREFS_TRACKING_DATA", str).apply();
        this.c.put("PREFS_TRACKING_DATA", str);
    }

    public final synchronized void w() {
        this.a.edit().putBoolean("PREFS_UPDATE_BATCH_NOTIF", true).apply();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized void x(String str) {
        this.a.edit().putString("PREFS_WEBSITE_SESSION", str).apply();
        this.c.put("PREFS_WEBSITE_SESSION", str);
    }

    public final void y(boolean z) {
        this.b.getApplicationContext().getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0).edit().putBoolean("PREFS_RECOVERY_HINT", z).apply();
    }
}
