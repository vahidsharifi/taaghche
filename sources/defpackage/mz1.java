package defpackage;

import android.os.Looper;
import defpackage.kk3;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mz1 implements sl0 {
    public final AtomicBoolean a = new AtomicBoolean();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            kk3.a aVar = (kk3.a) mz1.this;
            aVar.b.removeTextChangedListener(aVar);
        }
    }

    public final boolean a() {
        return this.a.get();
    }

    @Override // defpackage.sl0
    public final void dispose() {
        if (this.a.compareAndSet(false, true)) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                v5.a().scheduleDirect(new a());
            } else {
                kk3.a aVar = (kk3.a) this;
                aVar.b.removeTextChangedListener(aVar);
            }
        }
    }
}
