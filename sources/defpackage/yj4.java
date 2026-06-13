package defpackage;

import com.google.android.gms.common.api.internal.zabq;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yj4 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ yj4(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ig4 ig4Var = (ig4) this.b;
                synchronized (ig4Var) {
                    if (ig4Var.a == 1) {
                        ig4Var.a(1, "Timed out while binding");
                    }
                    break;
                }
                return;
            default:
                ((zabq) this.b).f();
                return;
        }
    }
}
