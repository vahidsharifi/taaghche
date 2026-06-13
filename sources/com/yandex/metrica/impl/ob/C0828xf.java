package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0331dg;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0828xf extends AbstractC0803wf<Double> {
    public C0828xf(@NonNull String str, double d) {
        super(2, str, Double.valueOf(d), new C0883zf(), new C0778vf(new Af(new Jn(100))));
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0803wf
    public void a(@NonNull C0331dg.a aVar) {
        C0331dg.c cVar = aVar.e;
        cVar.d = f().doubleValue() + cVar.d;
    }
}
