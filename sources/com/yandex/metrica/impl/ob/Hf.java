package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0331dg;

/* JADX INFO: loaded from: classes2.dex */
public class Hf extends AbstractC0803wf<String> {
    private final Sn<String> g;

    public Hf(@NonNull String str, @NonNull String str2, @NonNull Sn<String> sn, @NonNull xo<String> xoVar, @NonNull AbstractC0728tf abstractC0728tf) {
        super(0, str, str2, xoVar, abstractC0728tf);
        this.g = sn;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0803wf
    public void a(@NonNull C0331dg.a aVar) {
        String strA = this.g.a(f());
        aVar.e.b = strA == null ? new byte[0] : strA.getBytes();
    }
}
