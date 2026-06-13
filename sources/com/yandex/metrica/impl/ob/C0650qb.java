package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.yandex.metrica.impl.ob.Uf;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0650qb implements InterfaceC0425ha<Map<String, String>, C0799wb<Uf.i, In>> {

    @NonNull
    private final Yn a;

    public C0650qb() {
        this(new Yn(CacheDataSink.DEFAULT_BUFFER_SIZE, 100, 1000));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Map<String, String> a(@NonNull C0799wb<Uf.i, In> c0799wb) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0650qb(@NonNull Yn yn) {
        this.a = yn;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0799wb<Uf.i, In> b(@NonNull Map<String, String> map) {
        Tn<Map<String, String>, Kn> tnA = this.a.a(map);
        Uf.i iVar = new Uf.i();
        iVar.c = ((Kn) tnA.b).b;
        Map<String, String> map2 = tnA.a;
        if (map2 != null) {
            iVar.b = new Uf.i.a[map2.size()];
            int i = 0;
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                iVar.b[i] = new Uf.i.a();
                iVar.b[i].b = O2.c(entry.getKey());
                iVar.b[i].c = O2.c(entry.getValue());
                i++;
            }
        }
        return new C0799wb<>(iVar, tnA.b);
    }
}
