package defpackage;

import android.content.Intent;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.splash.SplashActivity;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.splash.SplashActivity$onSuccess$1", f = "SplashActivity.kt", l = {}, m = "invokeSuspend")
public final class pd3 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ SplashActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd3(SplashActivity splashActivity, x90<? super pd3> x90Var) {
        super(1, x90Var);
        this.a = splashActivity;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new pd3(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        pd3 pd3Var = (pd3) create(x90Var);
        jq3 jq3Var = jq3.a;
        pd3Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        SplashActivity splashActivity = this.a;
        int i = SplashActivity.f;
        splashActivity.getClass();
        splashActivity.startActivity(new Intent(splashActivity, (Class<?>) MainActivity.class));
        splashActivity.finish();
        return jq3.a;
    }
}
