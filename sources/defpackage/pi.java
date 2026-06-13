package defpackage;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class pi extends AndroidViewModel {
    public final pk2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi(Application application, w8 w8Var, oi3 oi3Var, g60 g60Var, pk2 pk2Var) {
        super(application);
        kb.f(oi3Var, "repository");
        kb.f(g60Var, "commonServiceProxy");
        kb.f(pk2Var, "prefs");
        this.a = pk2Var;
    }

    public final void a(String str, int i) {
        kb.f(str, "name");
        this.a.k(str, i);
    }
}
