package defpackage;

import defpackage.mx0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class x32 implements mx0.a {

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            AtomicBoolean atomicBoolean = mh3.a;
            synchronized (mh3.class) {
                AtomicBoolean atomicBoolean2 = mh3.a;
                if (atomicBoolean2.get()) {
                    return;
                }
                atomicBoolean2.set(true);
                mh3.a();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentMap<java.lang.String, o32>] */
    @Override // mx0.a
    public final void a(boolean z) {
        if (z) {
            ((o32) z32.a.get("SUGGEST_EVENT")).a(new a());
        }
    }
}
