package ir.mservices.mybook.slider;

import androidx.lifecycle.ViewModelProvider;
import defpackage.aj0;
import defpackage.i51;
import defpackage.ob1;
import defpackage.z1;
import ir.mservices.presentation.theme.ThemeActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_IntroSliderActivity extends ThemeActivity implements i51 {
    public volatile z1 a;
    public final Object b = new Object();
    public boolean c = false;

    public Hilt_IntroSliderActivity() {
        addOnContextAvailableListener(new ob1(this));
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
