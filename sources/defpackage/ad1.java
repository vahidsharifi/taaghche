package defpackage;

import androidx.annotation.CallSuper;
import androidx.core.app.JobIntentService;
import ir.taaghche.generics.gcm.RegistrationIntentService;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ad1 extends JobIntentService implements i51 {
    public volatile r83 a;
    public final Object b = new Object();
    public boolean c = false;

    @Override // defpackage.i51
    public final Object i() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new r83(this);
                }
            }
        }
        return this.a.i();
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    @CallSuper
    public final void onCreate() {
        if (!this.c) {
            this.c = true;
            ((yt2) i()).a((RegistrationIntentService) this);
        }
        super.onCreate();
    }
}
