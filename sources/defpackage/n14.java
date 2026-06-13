package defpackage;

import com.google.android.gms.dynamic.DeferredLifecycleHelper;

/* JADX INFO: loaded from: classes2.dex */
public final class n14 implements u14 {
    public final /* synthetic */ DeferredLifecycleHelper a;

    public n14(DeferredLifecycleHelper deferredLifecycleHelper) {
        this.a = deferredLifecycleHelper;
    }

    @Override // defpackage.u14
    public final int zaa() {
        return 4;
    }

    @Override // defpackage.u14
    public final void zab() {
        this.a.a.onStart();
    }
}
