package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0550mb implements InterfaceC0425ha<List<String>, C0799wb<Uf.d, In>> {

    @NonNull
    private final Wn a;

    public C0550mb() {
        this(new Wn(20, 100));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<String> a(@NonNull C0799wb<Uf.d, In> c0799wb) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0550mb(@NonNull Wn wn) {
        this.a = wn;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0799wb<Uf.d, In> b(@NonNull List<String> list) {
        Tn<List<String>, Kn> tnA = this.a.a((List) list);
        Uf.d dVar = new Uf.d();
        List<String> list2 = tnA.a;
        int i = O2.a;
        byte[][] bArr = new byte[0][];
        if (list2 != null) {
            bArr = new byte[list2.size()][];
            for (int i2 = 0; i2 < list2.size(); i2++) {
                bArr[i2] = O2.c(list2.get(i2));
            }
        }
        dVar.b = bArr;
        return new C0799wb<>(dVar, tnA.b);
    }
}
