package defpackage;

import com.google.android.gms.tasks.OnCanceledListener;

/* JADX INFO: loaded from: classes2.dex */
public final class ji4 implements Runnable {
    public final /* synthetic */ ek4 a;

    public ji4(ek4 ek4Var) {
        this.a = ek4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.b) {
            OnCanceledListener onCanceledListener = this.a.c;
            if (onCanceledListener != null) {
                onCanceledListener.onCanceled();
            }
        }
    }
}
