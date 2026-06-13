package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0249ac implements Wb, Xb {

    @NonNull
    private final C0717t4 a;
    private AtomicLong b;

    public C0249ac(@NonNull C0721t8 c0721t8, @NonNull C0717t4 c0717t4) {
        this.a = c0717t4;
        this.b = new AtomicLong(c0721t8.c());
        c0721t8.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.ob.Wb
    public boolean a() {
        return this.b.get() >= ((long) ((C0556mh) this.a.b()).J());
    }

    @Override // com.yandex.metrica.impl.ob.Xb
    public void b(@NonNull List<Integer> list) {
        this.b.addAndGet(-list.size());
    }

    @Override // com.yandex.metrica.impl.ob.Xb
    public void a(@NonNull List<Integer> list) {
        this.b.addAndGet(list.size());
    }
}
