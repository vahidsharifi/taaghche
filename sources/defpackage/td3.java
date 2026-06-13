package defpackage;

import defpackage.zx2;
import ir.mservices.mybook.splash.SplashViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final class td3 extends b72<sd3> {
    public final /* synthetic */ SplashViewModel a;

    public td3(SplashViewModel splashViewModel) {
        this.a = splashViewModel;
    }

    @Override // defpackage.b72
    public final void a(String str) {
        if (str != null) {
            this.a.a().setValue(new zx2.b(str));
        }
    }

    @Override // defpackage.b72
    public final void b(sd3 sd3Var) {
        sd3 sd3Var2 = sd3Var;
        if (sd3Var2 != null) {
            this.a.a().setValue(new zx2.c(sd3Var2));
        }
    }
}
