package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ib1 extends AppCompatActivity implements i51 {
    public volatile z1 a;
    public final Object b = new Object();
    public boolean c = false;

    public ib1() {
        addOnContextAvailableListener(new hb1(this));
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return aj0.a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new z1(this);
                }
            }
        }
        return this.a.i();
    }
}
