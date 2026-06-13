package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0381fg;
import defpackage.wx3;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0691s3 implements InterfaceC0425ha<C0666r3, C0381fg> {

    @NonNull
    private final C0741u3 a;

    public C0691s3() {
        this(new C0741u3());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0666r3 a(@NonNull C0381fg c0381fg) {
        C0381fg c0381fg2 = c0381fg;
        ArrayList arrayList = new ArrayList(c0381fg2.b.length);
        for (C0381fg.a aVar : c0381fg2.b) {
            arrayList.add(this.a.a(aVar));
        }
        return new C0666r3(arrayList, c0381fg2.c);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0381fg b(@NonNull C0666r3 c0666r3) {
        C0666r3 c0666r32 = c0666r3;
        C0381fg c0381fg = new C0381fg();
        c0381fg.b = new C0381fg.a[c0666r32.a.size()];
        Iterator<wx3> it = c0666r32.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            c0381fg.b[i] = this.a.b(it.next());
            i++;
        }
        c0381fg.c = c0666r32.b;
        return c0381fg;
    }

    @VisibleForTesting
    public C0691s3(@NonNull C0741u3 c0741u3) {
        this.a = c0741u3;
    }
}
