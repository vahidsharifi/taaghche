package defpackage;

import android.app.Application;
import defpackage.i2;

/* JADX INFO: loaded from: classes.dex */
public final class g2 implements Runnable {
    public final /* synthetic */ Application a;
    public final /* synthetic */ i2.a b;

    public g2(Application application, i2.a aVar) {
        this.a = application;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.unregisterActivityLifecycleCallbacks(this.b);
    }
}
