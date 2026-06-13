package ir.taaghche.register;

import androidx.lifecycle.ViewModelProvider;
import defpackage.aj0;
import defpackage.i51;
import defpackage.xc1;
import defpackage.z1;
import ir.taaghche.register.base.BaseRegisterActivity;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Hilt_RegisterActivity extends BaseRegisterActivity implements i51 {
    public volatile z1 r;
    public final Object s = new Object();
    public boolean y = false;

    public Hilt_RegisterActivity() {
        addOnContextAvailableListener(new xc1(this));
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return aj0.a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.r == null) {
            synchronized (this.s) {
                if (this.r == null) {
                    this.r = new z1(this);
                }
            }
        }
        return this.r.i();
    }
}
