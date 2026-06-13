package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import com.yandex.metrica.impl.ob.ResultReceiverC0564n0;

/* JADX INFO: loaded from: classes2.dex */
class Mi implements ResultReceiverC0564n0.a {
    public final /* synthetic */ Bi a;
    public final /* synthetic */ Li b;

    public Mi(Li li, Bi bi) {
        this.b = li;
        this.a = bi;
    }

    @Override // com.yandex.metrica.impl.ob.ResultReceiverC0564n0.a
    public void a(int i, Bundle bundle) {
        this.b.a(bundle, this.a);
    }
}
