package defpackage;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class la {

    @SuppressLint({"StaticFieldLeak"})
    public static la o;
    public Application a;
    public uc b;
    public String c;
    public String d;
    public boolean e;
    public Set<ra> g;
    public Set<ra> h;
    public xh0 i;
    public xg0 j;
    public HandlerThread k;
    public Handler l;
    public ha m;
    public final List<String> f = new ArrayList();
    public long n = 10485760;

    public static synchronized la c() {
        if (o == null) {
            o = new la();
        }
        return o;
    }

    public final void a(Application application, String str, Class[] clsArr) {
        int i;
        boolean z;
        synchronized (this) {
            if (application != null) {
                if ((application.getApplicationInfo().flags & 2) == 2) {
                    by2.a = 5;
                }
                String str2 = this.c;
                if (b(str)) {
                    if (this.l != null) {
                        String str3 = this.c;
                        if (str3 != null && !str3.equals(str2)) {
                            this.l.post(new ga(this));
                        }
                    } else {
                        this.a = application;
                        HandlerThread handlerThread = new HandlerThread("AppCenter.Looper");
                        this.k = handlerThread;
                        handlerThread.start();
                        Handler handler = new Handler(this.k.getLooper());
                        this.l = handler;
                        this.m = new ha(this);
                        uc ucVar = new uc(handler);
                        this.b = ucVar;
                        this.a.registerActivityLifecycleCallbacks(ucVar);
                        this.g = new HashSet();
                        this.h = new HashSet();
                        this.l.post(new ia(this));
                    }
                    z = true;
                }
            }
            z = false;
        }
        if (z) {
            synchronized (this) {
                if (this.a == null) {
                    for (Class cls : clsArr) {
                        cls.getClass();
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Class cls2 : clsArr) {
                    if (cls2 != null) {
                        try {
                            e((ra) cls2.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), arrayList, arrayList2);
                        } catch (Exception unused) {
                        }
                    }
                }
                this.l.post(new ka(this, arrayList2, arrayList));
            }
        }
    }

    public final boolean b(String str) {
        if (this.e) {
            return false;
        }
        this.e = true;
        for (String str2 : str.split(";")) {
            String[] strArrSplit = str2.split("=", -1);
            String str3 = strArrSplit[0];
            if (strArrSplit.length == 1) {
                if (!str3.isEmpty()) {
                    this.c = str3;
                }
            } else if (!strArrSplit[1].isEmpty()) {
                String str4 = strArrSplit[1];
                if ("appsecret".equals(str3)) {
                    this.c = str4;
                } else if ("target".equals(str3)) {
                    this.d = str4;
                }
            }
        }
        return true;
    }

    public final boolean d() {
        return ma3.a("enabled", true);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashSet, java.util.Set<ra>] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.HashSet, java.util.Set<ra>] */
    public final void e(ra raVar, Collection collection, Collection collection2) {
        raVar.c();
        if (this.g.contains(raVar)) {
            if (this.h.remove(raVar)) {
                collection2.add(raVar);
                return;
            } else {
                raVar.c();
                return;
            }
        }
        if (this.c == null) {
            raVar.i();
        } else {
            f(raVar, collection);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final boolean f(ra raVar, Collection<ra> collection) {
        boolean z;
        raVar.c();
        try {
            String string = kx0.i().getString("APP_CENTER_DISABLE");
            if (string != null) {
                for (String str : string.split(",")) {
                    String strTrim = str.trim();
                    if (strTrim.equals("All") || strTrim.equals("Crashes")) {
                        z = true;
                        break;
                    }
                }
            }
        } catch (IllegalStateException | LinkageError unused) {
        }
        z = false;
        if (z) {
            return false;
        }
        raVar.a(this.m);
        this.b.f.add(raVar);
        this.a.registerActivityLifecycleCallbacks(raVar);
        this.g.add(raVar);
        collection.add(raVar);
        return true;
    }
}
