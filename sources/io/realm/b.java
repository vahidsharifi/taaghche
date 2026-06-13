package io.realm;

import io.realm.internal.SharedRealm;
import io.realm.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements SharedRealm.InitializationCallback {
    public final /* synthetic */ l.a a;
    public final /* synthetic */ a b;

    public b(a aVar, l.a aVar2) {
        this.b = aVar;
        this.a = aVar2;
    }

    @Override // io.realm.internal.SharedRealm.InitializationCallback
    public final void onInit(SharedRealm sharedRealm) {
        this.a.e(new l(sharedRealm));
    }
}
