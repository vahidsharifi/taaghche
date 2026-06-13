package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.pz3;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public abstract class ActivityLifecycleObserver {
    @NonNull
    @KeepForSdk
    public static final ActivityLifecycleObserver of(@NonNull Activity activity) {
        pz3 pz3Var;
        synchronized (activity) {
            LifecycleFragment fragment = LifecycleCallback.getFragment(activity);
            pz3Var = (pz3) fragment.getCallbackOrNull("LifecycleObserverOnStop", pz3.class);
            if (pz3Var == null) {
                pz3Var = new pz3(fragment);
            }
        }
        return new zab(pz3Var);
    }

    @NonNull
    @KeepForSdk
    public abstract ActivityLifecycleObserver onStopCallOnce(@NonNull Runnable runnable);
}
