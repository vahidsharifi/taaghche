package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.microsoft.appcenter.crashes.Crashes;
import com.microsoft.appcenter.crashes.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h implements ra {
    public oz a;
    public oa b;

    public class a implements Runnable {
        public final /* synthetic */ Runnable a;
        public final /* synthetic */ Runnable b;

        public a(Runnable runnable, Runnable runnable2) {
            this.a = runnable;
            this.b = runnable2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (h.this.h()) {
                this.a.run();
                return;
            }
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            } else {
                h.this.getClass();
            }
        }
    }

    @Override // defpackage.ra
    public final synchronized void a(@NonNull oa oaVar) {
        this.b = oaVar;
    }

    @Override // uc.b
    public final void b() {
    }

    @Override // defpackage.ra
    public final void e() {
    }

    @Override // defpackage.ra
    @WorkerThread
    public final synchronized void f() {
        if (!h()) {
            String.format("%s service has already been %s.", "Crashes", "disabled");
            return;
        }
        oz ozVar = this.a;
        if (ozVar != null) {
            ((xg0) ozVar).d("groupErrors");
            ((xg0) this.a).g("groupErrors");
        }
        SharedPreferences.Editor editorEdit = ma3.b.edit();
        editorEdit.putBoolean("enabled_Crashes", false);
        editorEdit.apply();
        String.format("%s service has been %s.", "Crashes", "disabled");
        if (this.a != null) {
            k(false);
        }
    }

    @Override // defpackage.ra
    @WorkerThread
    public synchronized void g(@NonNull Context context, @NonNull oz ozVar, String str, String str2, boolean z) {
        boolean zH = h();
        xg0 xg0Var = (xg0) ozVar;
        xg0Var.g("groupErrors");
        if (zH) {
            xg0Var.a("groupErrors", 1, 3, null, new b((Crashes) this));
        } else {
            xg0Var.d("groupErrors");
        }
        this.a = ozVar;
        k(zH);
    }

    @Override // defpackage.ra
    public final synchronized boolean h() {
        return ma3.a("enabled_Crashes", true);
    }

    @Override // defpackage.ra
    public final void i() {
    }

    @Override // uc.b
    public final void j() {
    }

    @WorkerThread
    public abstract void k(boolean z);

    public final synchronized void l(Runnable runnable) {
        m(runnable, null, null);
    }

    public final synchronized boolean m(Runnable runnable, Runnable runnable2, Runnable runnable3) {
        oa oaVar = this.b;
        if (oaVar == null) {
            return false;
        }
        ((ha) oaVar).a(new a(runnable, runnable3), runnable2);
        return true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
