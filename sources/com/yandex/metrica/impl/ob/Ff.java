package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0331dg;

/* JADX INFO: loaded from: classes2.dex */
public class Ff extends AbstractC0728tf {
    public Ff(@NonNull InterfaceC0703sf interfaceC0703sf) {
        super(interfaceC0703sf);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0728tf
    public C0331dg.a a(@NonNull Jf jf, @Nullable C0331dg.a aVar, @NonNull InterfaceC0678rf interfaceC0678rf) {
        if (!(aVar == null || aVar.d.c)) {
            return null;
        }
        C0331dg.a aVarA = ((Bf) interfaceC0678rf).a();
        aVarA.d.b = true;
        return a().a(jf, aVarA);
    }
}
