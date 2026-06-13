package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import defpackage.zx2;
import ir.taaghche.register.login.LoginViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class sw1 implements gh3 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ LoginViewModel b;
    public final /* synthetic */ c92 c;

    public sw1(boolean z, LoginViewModel loginViewModel, c92 c92Var) {
        this.a = z;
        this.b = loginViewModel;
        this.c = c92Var;
    }

    @Override // defpackage.gh3
    public final void a(fh3 fh3Var) {
        kb.f(fh3Var, "subscriptionInfo");
        try {
            new Handler(Looper.getMainLooper()).post(new qu1(this.b, fh3Var, 3));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        kb.f(str, "msg");
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        kb.f(str, "msg");
        if (this.a) {
            MutableLiveData<ht0<zx2<String>>> mutableLiveData = this.b.p;
            String message = this.c.getMessage();
            mutableLiveData.setValue(new ht0<>(new zx2.c(message != null ? message : "")));
            this.b.h();
            return;
        }
        MutableLiveData<ht0<zx2<String>>> mutableLiveData2 = this.b.q;
        String message2 = this.c.getMessage();
        mutableLiveData2.setValue(new ht0<>(new zx2.c(message2 != null ? message2 : "")));
        LoginViewModel.f(this.b);
    }
}
