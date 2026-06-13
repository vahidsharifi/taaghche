package ir.mservices.mybook.slider;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import defpackage.fi3;
import defpackage.fp1;
import defpackage.kb;
import defpackage.oi3;
import defpackage.pk2;
import defpackage.t81;
import defpackage.w31;
import defpackage.zx2;

/* JADX INFO: loaded from: classes2.dex */
public final class IntroSliderViewModel extends AndroidViewModel {
    public final fi3 a;

    public static final class a extends fp1 implements w31<MutableLiveData<zx2<? extends String>>> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final MutableLiveData<zx2<? extends String>> invoke() {
            return new MutableLiveData<>();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntroSliderViewModel(Application application, oi3 oi3Var, pk2 pk2Var) {
        super(application);
        kb.f(oi3Var, "repository");
        kb.f(pk2Var, "prefs");
        this.a = (fi3) t81.o(a.a);
    }

    public final MutableLiveData<zx2<String>> a() {
        return (MutableLiveData) this.a.getValue();
    }
}
