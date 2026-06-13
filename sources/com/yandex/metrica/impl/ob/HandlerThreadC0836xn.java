package com.yandex.metrica.impl.ob;

import android.os.HandlerThread;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class HandlerThreadC0836xn extends HandlerThread implements InterfaceC0811wn {
    private volatile boolean a;

    public HandlerThreadC0836xn(@NonNull String str) {
        super(str);
        this.a = true;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0811wn
    public synchronized boolean c() {
        return this.a;
    }
}
