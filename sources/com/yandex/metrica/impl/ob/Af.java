package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0331dg;

/* JADX INFO: loaded from: classes2.dex */
public class Af implements InterfaceC0703sf {

    @NonNull
    private final Jn a;

    public Af(@NonNull Jn jn) {
        this.a = jn;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0703sf
    @Nullable
    public C0331dg.a a(@NonNull Jf jf, @NonNull C0331dg.a aVar) {
        if (jf.a() == this.a.a()) {
            if (jf.a(aVar.c, new String(aVar.b)) != null) {
                jf.a(aVar);
            }
        } else if (jf.a() < this.a.a()) {
            jf.a(aVar);
            jf.b();
        }
        return aVar;
    }
}
