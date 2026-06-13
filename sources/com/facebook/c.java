package com.facebook;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.internal.BoltsMeasurementEventListener;
import com.facebook.marketing.internal.MarketingInitProvider;
import defpackage.ac;
import defpackage.at3;
import defpackage.b2;
import defpackage.bc;
import defpackage.bj1;
import defpackage.cc;
import defpackage.cj1;
import defpackage.dv1;
import defpackage.k72;
import defpackage.l72;
import defpackage.m83;
import defpackage.mx0;
import defpackage.ub;
import defpackage.us3;
import defpackage.uv1;
import defpackage.vx0;
import defpackage.zb;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static Executor b;
    public static volatile String c;

    @Nullable
    public static volatile String d;
    public static volatile String e;
    public static volatile Boolean f;
    public static Context i;
    public static String l;
    public static Boolean m;
    public static Boolean n;
    public static final HashSet<uv1> a = new HashSet<>(Arrays.asList(uv1.DEVELOPER_ERRORS));
    public static volatile String g = "facebook.com";
    public static AtomicLong h = new AtomicLong(65536);
    public static int j = 64206;
    public static final Object k = new Object();

    public static class a implements Callable<File> {
        @Override // java.util.concurrent.Callable
        public final File call() {
            return c.i.getCacheDir();
        }
    }

    public static class b implements mx0.a {
        @Override // mx0.a
        public final void a(boolean z) {
            if (z && c.a()) {
                mx0.a(12, new bj1());
                mx0.a(13, new cj1());
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.c$c, reason: collision with other inner class name */
    public static class C0069c implements mx0.a {
        @Override // mx0.a
        public final void a(boolean z) {
            if (z && c.a()) {
                mx0.a(6, new zb());
                mx0.a(5, new ac());
                mx0.a(7, new bc());
                mx0.a(10, new cc());
            }
        }
    }

    public static class d implements Callable<Void> {
        public final /* synthetic */ e a;
        public final /* synthetic */ Context b;

        public d(e eVar, Context context) {
            this.a = eVar;
            this.b = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.util.concurrent.Callable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Void call() {
            /*
                Method dump skipped, instruction units count: 211
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.c.d.call():java.lang.Object");
        }
    }

    public interface e {
    }

    static {
        Collection<String> collection = m83.a;
        l = "v5.0";
        Boolean bool = Boolean.FALSE;
        m = bool;
        n = bool;
    }

    public static boolean a() {
        h.b();
        return h.d.a();
    }

    public static Executor b() {
        synchronized (k) {
            if (b == null) {
                b = AsyncTask.THREAD_POOL_EXECUTOR;
            }
        }
        return b;
    }

    public static String c() {
        AccessToken accessTokenC = AccessToken.c();
        String str = accessTokenC != null ? accessTokenC.k : null;
        return str == null ? g : str.equals("gaming") ? g.replace("facebook.com", "fb.gg") : g;
    }

    public static boolean d(Context context) {
        at3.d();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static synchronized boolean e() {
        return n.booleanValue();
    }

    public static synchronized boolean f() {
        return m.booleanValue();
    }

    public static void g() {
        synchronized (a) {
        }
    }

    public static void h(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || applicationInfo.metaData == null) {
                return;
            }
            if (c == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.toLowerCase(Locale.ROOT).startsWith("fb")) {
                        c = str.substring(2);
                    } else {
                        c = str;
                    }
                } else if (obj instanceof Integer) {
                    throw new FacebookException("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (d == null) {
                d = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (e == null) {
                e = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (j == 64206) {
                j = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f == null) {
                f = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @Deprecated
    public static synchronized void i(Context context, e eVar) {
        if (m.booleanValue()) {
            if (eVar != null) {
                MarketingInitProvider marketingInitProvider = MarketingInitProvider.this;
                int i2 = MarketingInitProvider.a;
                marketingInitProvider.a();
            }
            return;
        }
        at3.b(context, "applicationContext");
        int i3 = at3.a;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                packageManager.getActivityInfo(new ComponentName(context, "com.facebook.FacebookActivity"), 1);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        int i4 = at3.a;
        context.checkCallingOrSelfPermission("android.permission.INTERNET");
        i = context.getApplicationContext();
        ub.a(context);
        h(i);
        if (us3.q(c)) {
            throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        }
        Boolean bool = Boolean.TRUE;
        m = bool;
        h.b();
        if (h.c.a()) {
            n = bool;
        }
        if (i instanceof Application) {
            h.b();
            if (h.d.a()) {
                b2.c((Application) i, c);
            }
        }
        vx0.c();
        if (l72.c.compareAndSet(false, true)) {
            b().execute(new k72());
        }
        h.c();
        Context context2 = i;
        if (BoltsMeasurementEventListener.b == null) {
            BoltsMeasurementEventListener boltsMeasurementEventListener = new BoltsMeasurementEventListener(context2);
            BoltsMeasurementEventListener.b = boltsMeasurementEventListener;
            LocalBroadcastManager.getInstance(boltsMeasurementEventListener.a).registerReceiver(boltsMeasurementEventListener, new IntentFilter("com.parse.bolts.measurement_event"));
            BoltsMeasurementEventListener boltsMeasurementEventListener2 = BoltsMeasurementEventListener.b;
        }
        new dv1(new a());
        mx0.a(11, new b());
        mx0.a(3, new C0069c());
        b().execute(new FutureTask(new d(eVar, context)));
    }
}
