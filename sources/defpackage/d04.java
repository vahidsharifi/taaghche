package defpackage;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.internal.zaaw;
import com.google.android.gms.common.api.internal.zabi;

/* JADX INFO: loaded from: classes.dex */
public abstract class d04 implements Runnable {
    public final /* synthetic */ zaaw a;

    public /* synthetic */ d04(zaaw zaawVar) {
        this.a = zaawVar;
    }

    @WorkerThread
    public abstract void a();

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        this.a.b.lock();
        try {
            if (Thread.interrupted()) {
                return;
            }
            a();
        } catch (RuntimeException e) {
            zabi zabiVar = this.a.a;
            zabiVar.e.sendMessage(zabiVar.e.obtainMessage(2, e));
        } finally {
            this.a.b.unlock();
        }
    }
}
