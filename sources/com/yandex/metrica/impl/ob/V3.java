package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.A;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
class V3 {
    private final HashMap<String, A> a = new HashMap<>();

    public synchronized A a(@NonNull C0293c4 c0293c4, @NonNull Lm lm, @NonNull J9 j9) {
        A a;
        a = this.a.get(c0293c4.toString());
        if (a == null) {
            A.a aVarF = j9.f();
            a = new A(aVarF.a, aVarF.b, lm);
            this.a.put(c0293c4.toString(), a);
        }
        return a;
    }
}
