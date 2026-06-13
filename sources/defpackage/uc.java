package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public final class uc implements Application.ActivityLifecycleCallbacks {
    public Handler e;
    public int a = 0;
    public int b = 0;
    public boolean c = true;
    public boolean d = true;
    public final Set<b> f = new CopyOnWriteArraySet();
    public a g = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            uc ucVar = uc.this;
            if (ucVar.b == 0) {
                ucVar.c = true;
            }
            ucVar.b();
        }
    }

    public interface b {
        void b();

        void j();
    }

    public uc(Handler handler) {
        this.e = handler;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Set<uc$b>, java.util.concurrent.CopyOnWriteArraySet] */
    public final void b() {
        if (this.a == 0 && this.c) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((b) it.next()).j();
            }
            this.d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NonNull Activity activity) {
        if (this.a == 0) {
            this.d = false;
        }
        int i = this.b;
        if (i == 0) {
            this.c = false;
        }
        int iMax = Math.max(i - 1, 0);
        this.b = iMax;
        if (iMax == 0) {
            this.e.postDelayed(this.g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NonNull Activity activity) {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.c = false;
            } else {
                this.e.removeCallbacks(this.g);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.Set<uc$b>, java.util.concurrent.CopyOnWriteArraySet] */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity activity) {
        int i = this.a + 1;
        this.a = i;
        if (i == 1 && this.d) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((b) it.next()).b();
            }
            this.d = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity activity) {
        this.a = Math.max(this.a - 1, 0);
        b();
    }
}
