package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.In;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0799wb<R, M extends In> implements In {

    @NonNull
    public final R a;

    @NonNull
    public final M b;

    public C0799wb(@NonNull R r, @NonNull M m) {
        this.a = r;
        this.b = m;
    }

    @Override // com.yandex.metrica.impl.ob.In
    public int a() {
        return this.b.a();
    }

    @NonNull
    public String toString() {
        StringBuilder sbA = p12.a("Result{result=");
        sbA.append(this.a);
        sbA.append(", metaInfo=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
