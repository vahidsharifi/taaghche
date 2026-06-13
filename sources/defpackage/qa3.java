package defpackage;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qa3 extends AndroidViewModel {
    public m70 a;
    public MutableLiveData<ht0<s72>> b;
    public MutableLiveData<ht0<Boolean>> c;
    public MutableLiveData<ht0<Boolean>> d;
    public MutableLiveData<ht0<String>> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa3(Application application) {
        super(application);
        kb.f(application, SettingsJsonConstants.APP_KEY);
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
    }

    public static void b(qa3 qa3Var, String str, int i, Object obj) {
        qa3Var.e.setValue(new ht0<>(""));
    }

    public final void a() {
        this.c.setValue(new ht0<>(Boolean.FALSE));
    }

    public final void c() {
        this.d.setValue(new ht0<>(Boolean.TRUE));
    }

    public final void d(s72 s72Var) {
        this.b.setValue(new ht0<>(s72Var));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        m70 m70Var = this.a;
        if (m70Var != null) {
            m70Var.d();
            this.a = null;
        }
    }
}
