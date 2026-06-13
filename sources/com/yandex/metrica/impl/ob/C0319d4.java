package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0319d4 {
    private final List<E4> a = new CopyOnWriteArrayList();

    public void a(@NonNull E4 e4) {
        this.a.add(e4);
    }

    public void b(@NonNull E4 e4) {
        this.a.remove(e4);
    }

    public List<E4> a() {
        return this.a;
    }
}
