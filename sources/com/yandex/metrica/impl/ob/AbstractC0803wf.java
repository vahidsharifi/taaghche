package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0331dg;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0803wf<T> extends Bf {

    @NonNull
    private final T f;

    public AbstractC0803wf(int i, @NonNull String str, @NonNull T t, @NonNull xo<String> xoVar, @NonNull AbstractC0728tf abstractC0728tf) {
        super(i, str, xoVar, abstractC0728tf);
        this.f = t;
    }

    @Override // com.yandex.metrica.impl.ob.Kf
    public void a(@NonNull Jf jf) {
        C0331dg.a aVarA;
        if (!e() || (aVarA = b().a(jf, jf.a(d(), c()), this)) == null) {
            return;
        }
        a(aVarA);
    }

    public abstract void a(@NonNull C0331dg.a aVar);

    @NonNull
    public T f() {
        return this.f;
    }
}
