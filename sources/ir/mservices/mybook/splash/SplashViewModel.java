package ir.mservices.mybook.splash;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import defpackage.fi3;
import defpackage.fp1;
import defpackage.kb;
import defpackage.oi3;
import defpackage.pk2;
import defpackage.rt0;
import defpackage.sd3;
import defpackage.t81;
import defpackage.w31;
import defpackage.zx2;

/* JADX INFO: loaded from: classes2.dex */
public final class SplashViewModel extends AndroidViewModel {
    public final oi3 a;
    public final pk2 b;
    public final fi3 c;

    public static final class a extends fp1 implements w31<MutableLiveData<zx2<? extends sd3>>> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final MutableLiveData<zx2<? extends sd3>> invoke() {
            return new MutableLiveData<>();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashViewModel(Application application, oi3 oi3Var, pk2 pk2Var, rt0 rt0Var) {
        super(application);
        kb.f(oi3Var, "repository");
        kb.f(pk2Var, "prefs");
        kb.f(rt0Var, "eventFlowBus");
        this.a = oi3Var;
        this.b = pk2Var;
        this.c = (fi3) t81.o(a.a);
    }

    public final MutableLiveData<zx2<sd3>> a() {
        return (MutableLiveData) this.c.getValue();
    }
}
