package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class rx1 implements Runnable {
    public final /* synthetic */ sx1 a;

    public rx1(sx1 sx1Var) {
        this.a = sx1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.d == null) {
            return;
        }
        qx1<T> qx1Var = this.a.d;
        V v = qx1Var.a;
        if (v != 0) {
            sx1 sx1Var = this.a;
            synchronized (sx1Var) {
                Iterator it = new ArrayList(sx1Var.a).iterator();
                while (it.hasNext()) {
                    ((nx1) it.next()).onResult(v);
                }
            }
            return;
        }
        sx1 sx1Var2 = this.a;
        Throwable th = qx1Var.b;
        synchronized (sx1Var2) {
            ArrayList arrayList = new ArrayList(sx1Var2.b);
            if (arrayList.isEmpty()) {
                tv1.c("Lottie encountered an error but no failure listener was added:");
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((nx1) it2.next()).onResult(th);
            }
        }
    }
}
