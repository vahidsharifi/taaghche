package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0724tb implements InterfaceC0425ha<List<String>, C0799wb<Uf.l[], In>> {

    @NonNull
    private final Wn a;

    public C0724tb() {
        this(new Wn(20, 100));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<String> a(@NonNull C0799wb<Uf.l[], In> c0799wb) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0724tb(@NonNull Wn wn) {
        this.a = wn;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0799wb<Uf.l[], In> b(@NonNull List<String> list) {
        Tn<List<String>, Kn> tnA = this.a.a((List) list);
        List<String> list2 = tnA.a;
        Uf.l[] lVarArr = new Uf.l[0];
        if (list2 != null) {
            lVarArr = new Uf.l[list2.size()];
            for (int i = 0; i < list2.size(); i++) {
                lVarArr[i] = new Uf.l();
                lVarArr[i].b = O2.c(list2.get(i));
            }
        }
        return new C0799wb<>(lVarArr, tnA.b);
    }
}
