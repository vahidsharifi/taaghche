package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lr3 implements Runnable {
    public final qr3 a;
    public final mo3 b;
    public final int c;
    public final Runnable d;

    public lr3(qr3 qr3Var, mo3 mo3Var, int i, Runnable runnable) {
        this.a = qr3Var;
        this.b = mo3Var;
        this.c = i;
        this.d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qr3 qr3Var = this.a;
        mo3 mo3Var = this.b;
        int i = this.c;
        Runnable runnable = this.d;
        try {
            try {
                ei3 ei3Var = qr3Var.f;
                cu0 cu0Var = qr3Var.c;
                cu0Var.getClass();
                ei3Var.a(new or3(cu0Var));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) qr3Var.a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    qr3Var.a(mo3Var, i);
                } else {
                    qr3Var.f.a(new pr3(qr3Var, mo3Var, i));
                }
            } catch (SynchronizationException unused) {
                qr3Var.d.a(mo3Var, i + 1);
            }
        } finally {
            runnable.run();
        }
    }
}
