package com.yandex.metrica.impl.ob;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
class Fm implements Callable<String> {
    public final /* synthetic */ Gm a;

    public Fm(Gm gm) {
        this.a = gm;
    }

    @Override // java.util.concurrent.Callable
    public String call() {
        return this.a.a();
    }
}
