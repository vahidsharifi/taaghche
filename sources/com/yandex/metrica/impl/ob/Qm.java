package com.yandex.metrica.impl.ob;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class Qm implements Rm {
    @Override // com.yandex.metrica.impl.ob.Rm
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // com.yandex.metrica.impl.ob.Rm
    public long b() {
        return System.currentTimeMillis() / 1000;
    }

    @Override // com.yandex.metrica.impl.ob.Rm
    public long c() {
        return SystemClock.elapsedRealtime();
    }
}
