package com.google.android.gms.common.api.internal;

import androidx.annotation.VisibleForTesting;
import defpackage.pz3;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class zab extends ActivityLifecycleObserver {
    public final WeakReference<pz3> a;

    @VisibleForTesting(otherwise = 2)
    public zab(pz3 pz3Var) {
        this.a = new WeakReference<>(pz3Var);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.lang.Runnable>] */
    @Override // com.google.android.gms.common.api.internal.ActivityLifecycleObserver
    public final ActivityLifecycleObserver onStopCallOnce(Runnable runnable) {
        pz3 pz3Var = this.a.get();
        if (pz3Var == null) {
            throw new IllegalStateException("The target activity has already been GC'd");
        }
        synchronized (pz3Var) {
            pz3Var.b.add(runnable);
        }
        return this;
    }
}
