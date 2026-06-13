package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0670r7 implements InterfaceC0425ha<C0347e7, Lf> {

    @NonNull
    private D7 a;

    public C0670r7(@NonNull D7 d7) {
        this.a = d7;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0347e7 a(@NonNull Lf lf) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Lf b(@NonNull C0347e7 c0347e7) {
        Lf lf = new Lf();
        C0546m7 c0546m7 = c0347e7.a;
        if (c0546m7 != null) {
            lf.b = this.a.b(c0546m7);
        }
        lf.c = new Sf[c0347e7.b.size()];
        int i = 0;
        Iterator<C0546m7> it = c0347e7.b.iterator();
        while (it.hasNext()) {
            lf.c[i] = this.a.b(it.next());
            i++;
        }
        String str = c0347e7.c;
        if (str != null) {
            lf.d = str;
        }
        return lf;
    }
}
