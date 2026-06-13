package defpackage;

import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class gy2 implements q2, nu3 {
    public final Set<fy2> a = new HashSet();

    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.HashSet, java.util.Set<fy2>] */
    public final void a() {
        if (oa0.h == null) {
            oa0.h = Looper.getMainLooper().getThread();
        }
        if (!(Thread.currentThread() == oa0.h)) {
            throw new IllegalStateException("Must be called on the Main thread.");
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((fy2) it.next()).a();
        }
    }
}
