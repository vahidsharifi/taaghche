package com.yandex.metrica.impl.ob;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0294c5 {
    private final List<Object> a;

    public C0294c5(List<Object> list) {
        this.a = Collections.unmodifiableList(list);
    }

    public List<Object> a() {
        return this.a;
    }
}
