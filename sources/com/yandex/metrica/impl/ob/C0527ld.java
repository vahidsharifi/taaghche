package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.E;
import com.yandex.metrica.impl.ob.M;
import defpackage.p12;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0527ld {

    @NonNull
    public final List<M.b.a> a;

    @NonNull
    public final List<E.a> b;

    public C0527ld(@NonNull List<M.b.a> list, @NonNull List<E.a> list2) {
        this.a = list;
        this.b = list2;
    }

    public String toString() {
        StringBuilder sbA = p12.a("Preconditions{possibleChargeTypes=");
        sbA.append(this.a);
        sbA.append(", appStatuses=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
