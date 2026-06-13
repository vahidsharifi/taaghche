package defpackage;

import com.microsoft.appcenter.crashes.Crashes;
import com.microsoft.appcenter.crashes.a;

/* JADX INFO: loaded from: classes2.dex */
public final class kb0 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Crashes b;

    public kb0(Crashes crashes, boolean z) {
        this.b = crashes;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.d.size() > 0) {
            if (this.a) {
                Crashes crashes = this.b;
                synchronized (crashes) {
                    crashes.l(new a(crashes));
                }
            } else {
                this.b.getClass();
                this.b.k.getClass();
                Crashes crashes2 = this.b;
                synchronized (crashes2) {
                    crashes2.l(new a(crashes2));
                }
            }
        }
    }
}
