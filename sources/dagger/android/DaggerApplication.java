package dagger.android;

import android.app.Application;
import com.google.errorprone.annotations.ForOverride;
import defpackage.r5;
import defpackage.r81;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerApplication extends Application implements r81 {
    @ForOverride
    public abstract r5<? extends DaggerApplication> a();

    @Override // defpackage.r81
    public final r5<Object> e() {
        synchronized (this) {
            a().a();
            throw new IllegalStateException("The AndroidInjector returned from applicationInjector() did not inject the DaggerApplication");
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        synchronized (this) {
            a().a();
            throw new IllegalStateException("The AndroidInjector returned from applicationInjector() did not inject the DaggerApplication");
        }
    }
}
