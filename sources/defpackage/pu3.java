package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class pu3 implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final Map<Integer, pu3> d = new HashMap();
    public WeakReference<Activity> a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public AtomicBoolean c = new AtomicBoolean(false);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                View viewA = pu3.this.a();
                Activity activity = pu3.this.a.get();
                if (viewA != null && activity != null) {
                    for (View view : (ArrayList) lh3.a(viewA)) {
                        if (!je0.v(view)) {
                            String strI = du3.i(view);
                            if (!strI.isEmpty() && strI.length() <= 300) {
                                tu3.b(view, viewA, activity.getLocalClassName());
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public pu3(Activity activity) {
        this.a = new WeakReference<>(activity);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.Integer, pu3>] */
    public static void c(Activity activity) {
        View viewA;
        int iHashCode = activity.hashCode();
        ?? r1 = d;
        if (r1.containsKey(Integer.valueOf(iHashCode))) {
            return;
        }
        pu3 pu3Var = new pu3(activity);
        r1.put(Integer.valueOf(iHashCode), pu3Var);
        if (pu3Var.c.getAndSet(true) || (viewA = pu3Var.a()) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = viewA.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalLayoutListener(pu3Var);
            pu3Var.b();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.Integer, pu3>] */
    public static void d(Activity activity) {
        View viewA;
        int iHashCode = activity.hashCode();
        ?? r0 = d;
        if (r0.containsKey(Integer.valueOf(iHashCode))) {
            pu3 pu3Var = (pu3) r0.get(Integer.valueOf(iHashCode));
            r0.remove(Integer.valueOf(iHashCode));
            if (pu3Var.c.getAndSet(false) && (viewA = pu3Var.a()) != null) {
                ViewTreeObserver viewTreeObserver = viewA.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(pu3Var);
                }
            }
        }
    }

    @Nullable
    public final View a() {
        Window window;
        Activity activity = this.a.get();
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView().getRootView();
    }

    public final void b() {
        a aVar = new a();
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            aVar.run();
        } else {
            this.b.post(aVar);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        b();
    }
}
