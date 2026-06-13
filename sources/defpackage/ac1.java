package defpackage;

import androidx.lifecycle.ViewModelProvider;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ac1 extends AudioPlayerActivity implements i51 {
    public volatile z1 T;
    public final Object U = new Object();
    public boolean V = false;

    public ac1() {
        addOnContextAvailableListener(new zb1(this));
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return aj0.a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.T == null) {
            synchronized (this.U) {
                if (this.T == null) {
                    this.T = new z1(this);
                }
            }
        }
        return this.T.i();
    }
}
