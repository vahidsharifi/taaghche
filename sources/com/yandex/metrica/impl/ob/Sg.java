package com.yandex.metrica.impl.ob;

import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.ob.Rg;

/* JADX INFO: loaded from: classes2.dex */
public final class Sg implements Rg.a {
    public final /* synthetic */ Rg.b a;

    public static final class a implements InterfaceC0254ah {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0254ah
        @WorkerThread
        public void a(Ig ig) {
            Rg rg = Rg.this;
            Rg.a(rg, ig, Rg.c(rg));
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0254ah
        @WorkerThread
        public void a(Throwable th) {
            Rg rg = Rg.this;
            Rg.a(rg, null, Rg.c(rg));
        }
    }

    public Sg(Rg.b bVar) {
        this.a = bVar;
    }

    @Override // com.yandex.metrica.impl.ob.Rg.a
    @WorkerThread
    public void a() {
        Rg.this.g.a(new a());
    }
}
