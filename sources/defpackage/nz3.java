package defpackage;

import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import com.google.android.gms.dynamic.LifecycleDelegate;
import com.google.android.gms.dynamic.OnDelegateCreatedListener;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
public final class nz3 implements OnDelegateCreatedListener, RemoteCall {
    public final Object a;

    public /* synthetic */ nz3(Object obj) {
        this.a = obj;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((zzaz) obj).zzt((PendingIntent) this.a);
        ((TaskCompletionSource) obj2).setResult(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.dynamic.OnDelegateCreatedListener
    public final void onDelegateCreated(LifecycleDelegate lifecycleDelegate) {
        DeferredLifecycleHelper deferredLifecycleHelper = (DeferredLifecycleHelper) this.a;
        deferredLifecycleHelper.a = lifecycleDelegate;
        for (u14 u14Var : deferredLifecycleHelper.c) {
            T t = ((DeferredLifecycleHelper) this.a).a;
            u14Var.zab();
        }
        ((DeferredLifecycleHelper) this.a).c.clear();
        ((DeferredLifecycleHelper) this.a).b = null;
    }
}
