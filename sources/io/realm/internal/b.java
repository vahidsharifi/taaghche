package io.realm.internal;

import defpackage.j72;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static final ReferenceQueue<j72> a;
    public static final b b;

    static {
        ReferenceQueue<j72> referenceQueue = new ReferenceQueue<>();
        a = referenceQueue;
        Thread thread = new Thread(new a(referenceQueue));
        b = new b();
        thread.setName("RealmFinalizingDaemon");
        thread.start();
    }

    public final void a(j72 j72Var) {
        new NativeObjectReference(this, j72Var, a);
    }
}
