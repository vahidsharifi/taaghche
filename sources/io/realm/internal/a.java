package io.realm.internal;

import defpackage.j72;
import io.realm.log.RealmLog;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {
    public final ReferenceQueue<j72> a;

    public a(ReferenceQueue<j72> referenceQueue) {
        this.a = referenceQueue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                ((NativeObjectReference) this.a.remove()).a();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                RealmLog.a(7, null, "The FinalizerRunnable thread has been interrupted. Native resources cannot be freed anymore", new Object[0]);
                return;
            }
        }
    }
}
