package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.In;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Tn<V, M extends In> implements In {

    @Nullable
    public final V a;

    @NonNull
    public final M b;

    public Tn(@Nullable V v, @NonNull M m) {
        this.a = v;
        this.b = m;
    }

    @Override // com.yandex.metrica.impl.ob.In
    public int a() {
        return this.b.a();
    }

    @NonNull
    public String toString() {
        StringBuilder sbA = p12.a("TrimmingResult{value=");
        sbA.append(this.a);
        sbA.append(", metaInfo=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
