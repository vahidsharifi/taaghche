package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0331dg;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0778vf extends AbstractC0728tf {
    public C0778vf(@NonNull InterfaceC0703sf interfaceC0703sf) {
        super(interfaceC0703sf);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0728tf
    public C0331dg.a a(@NonNull Jf jf, @Nullable C0331dg.a aVar, @NonNull InterfaceC0678rf interfaceC0678rf) {
        if (aVar == null || aVar.d.c) {
            return a().a(jf, ((Bf) interfaceC0678rf).a());
        }
        aVar.d = new C0331dg.b();
        return aVar;
    }
}
