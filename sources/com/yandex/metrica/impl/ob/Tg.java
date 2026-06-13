package com.yandex.metrica.impl.ob;

import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.ob.Rg;

/* JADX INFO: loaded from: classes2.dex */
public final class Tg implements Rg.a {
    public final /* synthetic */ Rg.c a;

    public Tg(Rg.c cVar) {
        this.a = cVar;
    }

    @Override // com.yandex.metrica.impl.ob.Rg.a
    @WorkerThread
    public void a() {
        Rg.this.a();
    }
}
