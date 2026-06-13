package defpackage;

import android.content.Context;
import androidx.activity.contextaware.OnContextAvailableListener;
import ir.mservices.mybook.splash.Hilt_SplashActivity;
import ir.mservices.mybook.splash.SplashActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class nd1 implements OnContextAvailableListener {
    public final /* synthetic */ Hilt_SplashActivity a;

    public nd1(Hilt_SplashActivity hilt_SplashActivity) {
        this.a = hilt_SplashActivity;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public final void onContextAvailable(Context context) {
        Hilt_SplashActivity hilt_SplashActivity = this.a;
        if (hilt_SplashActivity.c) {
            return;
        }
        hilt_SplashActivity.c = true;
        ((qd3) hilt_SplashActivity.i()).f((SplashActivity) hilt_SplashActivity);
    }
}
