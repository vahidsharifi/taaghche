package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Looper;
import com.facebook.FacebookException;
import com.facebook.c;
import defpackage.mx0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Timer;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class b2 {
    public static volatile ScheduledFuture b;
    public static volatile y83 e;
    public static String g;
    public static long h;
    public static WeakReference<Activity> j;
    public static final ScheduledExecutorService a = Executors.newSingleThreadScheduledExecutor();
    public static final Object c = new Object();
    public static AtomicInteger d = new AtomicInteger(0);
    public static AtomicBoolean f = new AtomicBoolean(false);
    public static int i = 0;

    public static class a implements mx0.a {
        @Override // mx0.a
        public final void a(boolean z) {
            if (z) {
                v40.e.set(true);
            } else {
                v40.e.set(false);
            }
        }
    }

    public static class b implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            ScheduledExecutorService scheduledExecutorService = b2.a;
            HashMap<String, String> map = sv1.c;
            c.g();
            b2.a.execute(new c2());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            ScheduledExecutorService scheduledExecutorService = b2.a;
            HashMap<String, String> map = sv1.c;
            c.g();
            ju3 ju3Var = v40.a;
            x40.a().e.remove(Integer.valueOf(activity.hashCode()));
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet, java.util.Set<x40$b>] */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Timer timer;
            ScheduledExecutorService scheduledExecutorService = b2.a;
            HashMap<String, String> map = sv1.c;
            c.g();
            if (b2.d.decrementAndGet() < 0) {
                b2.d.set(0);
            }
            b2.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strH = us3.h(activity);
            if (v40.e.get()) {
                x40 x40VarA = x40.a();
                x40VarA.getClass();
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");
                }
                x40VarA.b.remove(activity);
                x40VarA.c.clear();
                x40VarA.e.put(Integer.valueOf(activity.hashCode()), (HashSet) x40VarA.d.clone());
                x40VarA.d.clear();
                iu3 iu3Var = v40.c;
                if (iu3Var != null && iu3Var.b.get() != null && (timer = iu3Var.c) != null) {
                    try {
                        timer.cancel();
                        iu3Var.c = null;
                    } catch (Exception unused) {
                    }
                }
                SensorManager sensorManager = v40.b;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(v40.a);
                }
            }
            b2.a.execute(new e2(jCurrentTimeMillis, strH));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            ScheduledExecutorService scheduledExecutorService = b2.a;
            HashMap<String, String> map = sv1.c;
            c.g();
            b2.j = new WeakReference<>(activity);
            b2.d.incrementAndGet();
            b2.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            b2.h = jCurrentTimeMillis;
            String strH = us3.h(activity);
            if (v40.e.get()) {
                x40 x40VarA = x40.a();
                x40VarA.getClass();
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    throw new FacebookException("Can't add activity to CodelessMatcher on non-UI thread");
                }
                x40VarA.b.add(activity);
                x40VarA.d.clear();
                if (x40VarA.e.containsKey(Integer.valueOf(activity.hashCode()))) {
                    x40VarA.d = x40VarA.e.get(Integer.valueOf(activity.hashCode()));
                }
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    x40VarA.c();
                } else {
                    x40VarA.a.post(new w40(x40VarA));
                }
                Context applicationContext = activity.getApplicationContext();
                HashSet<uv1> hashSet = c.a;
                at3.d();
                String str = c.c;
                ux0 ux0VarB = vx0.b(str);
                if (ux0VarB != null && ux0VarB.g) {
                    SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                    v40.b = sensorManager;
                    if (sensorManager != null) {
                        Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                        v40.c = new iu3(activity);
                        ju3 ju3Var = v40.a;
                        ju3Var.a = new t40(ux0VarB, str);
                        v40.b.registerListener(ju3Var, defaultSensor, 2);
                        if (ux0VarB.g) {
                            iu3 iu3Var = v40.c;
                            iu3Var.getClass();
                            c.b().execute(new gu3(iu3Var, new fu3(iu3Var)));
                        }
                    }
                }
            }
            AtomicBoolean atomicBoolean = d32.a;
            try {
                if (d32.a.get()) {
                    List<f32> list = f32.d;
                    if (!new ArrayList(f32.d).isEmpty()) {
                        g32.b(activity);
                    }
                }
            } catch (Exception unused) {
            }
            mh3.b(activity);
            b2.a.execute(new d2(jCurrentTimeMillis, strH, activity.getApplicationContext()));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            ScheduledExecutorService scheduledExecutorService = b2.a;
            HashMap<String, String> map = sv1.c;
            c.g();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            b2.i++;
            ScheduledExecutorService scheduledExecutorService = b2.a;
            HashMap<String, String> map = sv1.c;
            c.g();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            ScheduledExecutorService scheduledExecutorService = b2.a;
            HashMap<String, String> map = sv1.c;
            c.g();
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = xb.c;
            mb.b.execute(new nb());
            b2.i--;
        }
    }

    public static void a() {
        synchronized (c) {
            if (b != null) {
                b.cancel(false);
            }
            b = null;
        }
    }

    public static UUID b() {
        if (e != null) {
            return e.f;
        }
        return null;
    }

    public static void c(Application application, String str) {
        if (f.compareAndSet(false, true)) {
            mx0.a(4, new a());
            g = str;
            application.registerActivityLifecycleCallbacks(new b());
        }
    }
}
