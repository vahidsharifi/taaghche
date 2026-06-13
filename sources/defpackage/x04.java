package defpackage;

import android.os.Bundle;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;

/* JADX INFO: loaded from: classes2.dex */
public final class x04 implements u14 {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ DeferredLifecycleHelper b;

    public x04(DeferredLifecycleHelper deferredLifecycleHelper, Bundle bundle) {
        this.b = deferredLifecycleHelper;
        this.a = bundle;
    }

    @Override // defpackage.u14
    public final int zaa() {
        return 1;
    }

    @Override // defpackage.u14
    public final void zab() {
        this.b.a.onCreate(this.a);
    }
}
