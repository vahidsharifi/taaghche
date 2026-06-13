package defpackage;

import android.app.Application;
import com.microsoft.appcenter.CancellationException;
import defpackage.oz;
import defpackage.xg0;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ia implements Runnable {
    public final /* synthetic */ boolean a = true;
    public final /* synthetic */ la b;

    public ia(la laVar) {
        this.b = laVar;
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.HashSet, java.util.Set<ii1>] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.HashMap, java.util.Map<java.lang.String, xg0$a>] */
    @Override // java.lang.Runnable
    public final void run() {
        la laVar = this.b;
        boolean z = this.a;
        Application application = laVar.a;
        if (application != null) {
            try {
                da.a = application.getFilesDir().getAbsolutePath();
            } catch (Exception unused) {
            }
        }
        if (application != null && application.getApplicationInfo() != null) {
            da.b = (application.getApplicationInfo().flags & 2) > 0;
        }
        Application application2 = laVar.a;
        synchronized (ky0.class) {
            if (ky0.a == null) {
                ky0.a = application2;
            }
        }
        Application application3 = laVar.a;
        synchronized (ma3.class) {
            if (ma3.a == null) {
                ma3.a = application3;
                ma3.b = application3.getSharedPreferences("AppCenter", 0);
            }
        }
        u83.a();
        boolean zD = laVar.d();
        Application application4 = laVar.a;
        Class[] clsArr = vf1.a;
        gf1 gf1Var = new gf1(new ff1(new lh0(), o82.b(application4)));
        xh0 xh0Var = new xh0();
        laVar.i = xh0Var;
        xh0Var.a("startService", new pe3());
        laVar.i.a("customProperties", new nc0());
        xg0 xg0Var = new xg0(laVar.a, laVar.c, laVar.i, gf1Var, laVar.l);
        laVar.j = xg0Var;
        if (z) {
            xg0Var.h(laVar.n);
        } else {
            xg0Var.h(10485760L);
        }
        xg0 xg0Var2 = laVar.j;
        if (xg0Var2.j != zD) {
            if (zD) {
                xg0Var2.j = true;
                xg0Var2.k = false;
                xg0Var2.m++;
                Iterator it = xg0Var2.h.iterator();
                while (it.hasNext()) {
                    ((ii1) it.next()).i();
                }
                Iterator it2 = xg0Var2.d.values().iterator();
                while (it2.hasNext()) {
                    xg0Var2.c((xg0.a) it2.next());
                }
            } else {
                xg0Var2.i(true, new CancellationException());
            }
            Iterator<oz.b> it3 = xg0Var2.e.iterator();
            while (it3.hasNext()) {
                it3.next().g(zD);
            }
        }
        laVar.j.a("group_core", 50, 3, null, null);
        laVar.j.e.add(new jc2(laVar.j, laVar.i, gf1Var, ug1.a()));
        if (!zD) {
            o82.b(laVar.a).close();
        }
        bq3 bq3Var = new bq3(laVar.l, laVar.j);
        if (zD) {
            bq3Var.c = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(bq3Var);
        }
    }
}
