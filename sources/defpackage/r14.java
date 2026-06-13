package defpackage;

import com.google.android.gms.dynamic.DeferredLifecycleHelper;

/* JADX INFO: loaded from: classes2.dex */
public final class r14 implements u14 {
    public final /* synthetic */ DeferredLifecycleHelper a;

    public r14(DeferredLifecycleHelper deferredLifecycleHelper) {
        this.a = deferredLifecycleHelper;
    }

    @Override // defpackage.u14
    public final int zaa() {
        return 5;
    }

    @Override // defpackage.u14
    public final void zab() {
        this.a.a.onResume();
    }
}
