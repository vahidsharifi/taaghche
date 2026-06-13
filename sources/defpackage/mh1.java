package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.c;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class mh1 implements Application.ActivityLifecycleCallbacks {

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            HashSet<uv1> hashSet = c.a;
            at3.d();
            Context context = c.i;
            nh1.a(context, oh1.a(oh1.d(context, nh1.g, "inapp")), false);
            nh1.a(context, oh1.a(oh1.d(context, nh1.g, "subs")), true);
        }
    }

    public class b implements Runnable {
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ca  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instruction units count: 224
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: mh1.b.run():void");
        }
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
        try {
            c.b().execute(new a());
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        try {
            if (nh1.c.booleanValue() && activity.getLocalClassName().equals("com.android.billingclient.api.ProxyBillingActivity")) {
                c.b().execute(new b());
            }
        } catch (Exception unused) {
        }
    }
}
