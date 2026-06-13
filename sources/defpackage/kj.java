package defpackage;

import android.app.Application;
import androidx.databinding.ObservableField;
import defpackage.s72;

/* JADX INFO: loaded from: classes3.dex */
public abstract class kj extends qa3 {
    public final g60 f;
    public final ObservableField<String> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(Application application, g60 g60Var) {
        super(application);
        kb.f(g60Var, "commonServiceProxy");
        this.f = g60Var;
        this.g = new ObservableField<>("");
        this.a = new m70();
    }

    public final void e(boolean z, boolean z2) {
        iw1 iw1Var = new iw1(String.valueOf(this.g.get()), z);
        iw1Var.a.put("signUp", Boolean.valueOf(z2));
        d(new s72.b(iw1Var));
    }
}
