package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class Vb implements Wb, Xb {
    private final Set<Integer> a;
    private AtomicLong b;

    public Vb(@NonNull C0721t8 c0721t8) {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        hashSet.add(Integer.valueOf(EnumC0490k1.EVENT_TYPE_FIRST_ACTIVATION.b()));
        hashSet.add(Integer.valueOf(EnumC0490k1.EVENT_TYPE_APP_UPDATE.b()));
        hashSet.add(Integer.valueOf(EnumC0490k1.EVENT_TYPE_INIT.b()));
        hashSet.add(Integer.valueOf(EnumC0490k1.EVENT_TYPE_IDENTITY.b()));
        hashSet.add(Integer.valueOf(EnumC0490k1.EVENT_TYPE_SEND_REFERRER.b()));
        c0721t8.a(this);
        this.b = new AtomicLong(c0721t8.a(hashSet));
    }

    @Override // com.yandex.metrica.impl.ob.Wb
    public boolean a() {
        return this.b.get() > 0;
    }

    @Override // com.yandex.metrica.impl.ob.Xb
    public void b(@NonNull List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.a.contains(Integer.valueOf(it.next().intValue()))) {
                i++;
            }
        }
        this.b.addAndGet(-i);
    }

    @Override // com.yandex.metrica.impl.ob.Xb
    public void a(@NonNull List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.a.contains(Integer.valueOf(it.next().intValue()))) {
                i++;
            }
        }
        this.b.addAndGet(i);
    }
}
