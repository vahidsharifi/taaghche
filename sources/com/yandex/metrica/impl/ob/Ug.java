package com.yandex.metrica.impl.ob;

import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.ob.Rg;

/* JADX INFO: loaded from: classes2.dex */
public final class Ug implements InterfaceC0254ah {
    public final /* synthetic */ Rg.d a;

    public Ug(Rg.d dVar) {
        this.a = dVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0254ah
    @WorkerThread
    public void a(Ig ig) {
        Rg rg = Rg.this;
        Rg.a(rg, ig, Rg.b(rg));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0254ah
    @WorkerThread
    public void a(Throwable th) {
        Rg rg = Rg.this;
        Rg.a(rg, null, Rg.b(rg));
    }
}
