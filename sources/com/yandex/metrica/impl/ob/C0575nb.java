package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Uf;
import defpackage.qe2;
import java.math.BigDecimal;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0575nb implements InterfaceC0425ha<BigDecimal, Uf.e> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public BigDecimal a(@NonNull Uf.e eVar) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Uf.e b(@NonNull BigDecimal bigDecimal) {
        qe2 qe2VarA = C0810wm.a(bigDecimal);
        C0785vm c0785vm = new C0785vm(((Number) qe2VarA.a).longValue(), ((Number) qe2VarA.b).intValue());
        Uf.e eVar = new Uf.e();
        eVar.b = c0785vm.b();
        eVar.c = c0785vm.a();
        return eVar;
    }
}
