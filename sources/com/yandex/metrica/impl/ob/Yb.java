package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class Yb {

    @NonNull
    private final List<Wb> a;

    @NonNull
    private final Zb b;
    private final AtomicBoolean c = new AtomicBoolean(true);

    public Yb(@NonNull List<Wb> list, @NonNull Zb zb) {
        this.a = list;
        this.b = zb;
    }

    public void a() {
        this.c.set(false);
    }

    public void b() {
        this.c.set(true);
    }

    public void c() {
        if (this.c.get()) {
            if (this.a.isEmpty()) {
                ((C0369f4) this.b).c();
                return;
            }
            boolean zA = false;
            Iterator<Wb> it = this.a.iterator();
            while (it.hasNext()) {
                zA |= it.next().a();
            }
            if (zA) {
                ((C0369f4) this.b).c();
            }
        }
    }
}
