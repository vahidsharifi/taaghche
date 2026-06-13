package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class T7 implements N7<String> {

    @NonNull
    private final C0593o4 a;

    public T7(@NonNull C0593o4 c0593o4) {
        this.a = c0593o4;
    }

    @Override // com.yandex.metrica.impl.ob.N7
    public void a(@NonNull String str) {
        this.a.a(J0.b(str, Lm.g()));
    }

    @Override // com.yandex.metrica.impl.ob.N7
    public void b(@NonNull String str) {
        this.a.a(J0.a(str, Lm.g()));
    }
}
