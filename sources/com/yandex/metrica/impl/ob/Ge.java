package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0480jg;
import com.yandex.metrica.impl.ob.Ee;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class Ge implements InterfaceC0425ha<Ee, C0480jg> {

    @NonNull
    private final Pe a;

    @NonNull
    private final Ce b;

    public Ge() {
        this(new Pe(), new Ce());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Ee a(@NonNull C0480jg c0480jg) {
        C0480jg c0480jg2 = c0480jg;
        ArrayList arrayList = new ArrayList(c0480jg2.c.length);
        for (C0480jg.b bVar : c0480jg2.c) {
            arrayList.add(this.b.a(bVar));
        }
        C0480jg.a aVar = c0480jg2.b;
        return new Ee(aVar == null ? this.a.a(new C0480jg.a()) : this.a.a(aVar), arrayList);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0480jg b(@NonNull Ee ee) {
        Ee ee2 = ee;
        C0480jg c0480jg = new C0480jg();
        c0480jg.b = this.a.b(ee2.a);
        c0480jg.c = new C0480jg.b[ee2.b.size()];
        Iterator<Ee.a> it = ee2.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            c0480jg.c[i] = this.b.b(it.next());
            i++;
        }
        return c0480jg;
    }

    @VisibleForTesting
    public Ge(@NonNull Pe pe, @NonNull Ce ce) {
        this.a = pe;
        this.b = ce;
    }
}
