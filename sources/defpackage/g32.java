package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class g32 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public static final Map<Integer, g32> e = new HashMap();
    public WeakReference<Activity> c;
    public final Set<String> a = new HashSet();
    public final Handler b = new Handler(Looper.getMainLooper());
    public AtomicBoolean d = new AtomicBoolean(false);

    public class a implements Runnable {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        /* JADX WARN: Removed duplicated region for block: B:79:0x01af  */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instruction units count: 554
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: g32.a.run():void");
        }
    }

    public g32(Activity activity) {
        this.c = new WeakReference<>(activity);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.Integer, g32>] */
    public static void b(Activity activity) {
        g32 g32Var;
        Window window;
        int iHashCode = activity.hashCode();
        ?? r1 = e;
        if (r1.containsKey(Integer.valueOf(iHashCode))) {
            g32Var = (g32) r1.get(Integer.valueOf(iHashCode));
        } else {
            g32Var = new g32(activity);
            r1.put(Integer.valueOf(activity.hashCode()), g32Var);
        }
        if (g32Var.d.getAndSet(true)) {
            return;
        }
        Activity activity2 = g32Var.c.get();
        View rootView = null;
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            rootView = window.getDecorView().getRootView();
        }
        if (rootView == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalFocusChangeListener(g32Var);
        }
    }

    public final void a(View view) {
        a aVar = new a(view);
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            aVar.run();
        } else {
            this.b.post(aVar);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(@Nullable View view, @Nullable View view2) {
        if (view != null) {
            a(view);
        }
        if (view2 != null) {
            a(view2);
        }
    }
}
