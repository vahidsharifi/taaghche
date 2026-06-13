package defpackage;

import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;

/* JADX INFO: loaded from: classes.dex */
public final class ar3 extends IUnusedAppRestrictionsBackportCallback.Stub {
    public final /* synthetic */ br3 a;

    public ar3(br3 br3Var) {
        this.a = br3Var;
    }

    @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback
    public final void onIsPermissionRevocationEnabledForAppResult(boolean z, boolean z2) {
        if (!z) {
            this.a.b.set(0);
        } else if (z2) {
            this.a.b.set(3);
        } else {
            this.a.b.set(2);
        }
    }
}
